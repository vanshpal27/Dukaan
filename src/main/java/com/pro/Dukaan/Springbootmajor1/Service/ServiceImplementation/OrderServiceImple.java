package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Dto.OrderDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.*;
import com.pro.Dukaan.Springbootmajor1.Exception.BadRequestException;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Extra.CreateOrderRequest;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CartRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.OrderRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.OrderService;
import org.antlr.v4.runtime.atn.SemanticContext;
import org.aspectj.weaver.ast.Or;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static org.apache.tomcat.jni.Buffer.address;

@Service
public  class OrderServiceImple implements OrderService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ModelMapper modelMapper;


    @Override
//    public OrderDto createOrder(CreateOrderRequest createOrderRequest) {
//        User user =  userRepo.findById(createOrderRequest.getUserId()).orElseThrow(()->new ResourceNotFound());
//        Cart cart = cartRepo.findById(createOrderRequest.getCartId()).orElseThrow(()-> new ResourceNotFound());
//        Order order  = Order.builder().Id(UUID.randomUUID().toString()).user(user).address(createOrderRequest.getAddress()).name(createOrderRequest.getName()).orderStatus(createOrderRequest.getOrderStatus()).deliveredDate(createOrderRequest.getDeliveredDate()).number(createOrderRequest.getNumber()).build();
//        List<CartProduct> cartProductList = cart.getCartProductList();
//        if(cartProductList.size()
//                <=0)
//        {
//            throw  new BadRequestException();
//        }
//
//        AtomicReference<Integer> sum = new AtomicReference<>(0);
//        List<OrderProduct> orderProductList =  cartProductList.stream().map(cartProduct -> {
//            OrderProduct orderProduct = OrderProduct.builder()
//                    .product(cartProduct.getProduct())
//                    .totalPrice(cartProduct.getQuantity()*cartProduct.getProduct().getSP())
//                    .order(order)
//                    .quantity(cartProduct.getQuantity())
//                    .build();
//             sum.set(orderProduct.getTotalPrice()+sum.get());
//             return  orderProduct;
//        }).collect(Collectors.toList());
//
//        cart.getCartProductList().clear();
//        cartRepo.save(cart);
//        order.setOrderProductList(orderProductList);
//        order.setTotalAmount(sum.get());
//        return modelMapper.map(orderRepo.save(order),OrderDto.class);
//    }
    public OrderDto createOrder(CreateOrderRequest orderDto) {

        String userId = orderDto.getUserId();
        String cartId = orderDto.getCartId();
        //fetch user
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFound("User not found with given id !!"));

        //fetch cart
        Cart cart = cartRepo.findById(cartId).orElseThrow(() -> new ResourceNotFound("Cart with given id not found on server !!"));

        List<CartProduct> cartItems = cart.getCartProductList();

        if (cartItems.size() <= 0) {
            throw new BadRequestException("Invalid number of items in cart !!");

        }

        //other checks

        Order order = Order.builder()
                .name(orderDto.getName())
                .number(orderDto.getNumber())
                .address(orderDto.getAddress())
                .addedDate(new Date())
                .deliveredDate(null)
                .paymentStatus(orderDto.isPaymentStatus())
                .orderStatus(orderDto.getOrderStatus())
                .Id(UUID.randomUUID().toString())
                .user(user)
                .build();

//        orderItems,amount

        AtomicReference<Integer> orderAmount = new AtomicReference<>(0);
        List<OrderProduct> orderItems = cartItems.stream().map(cartItem -> {
//            CartItem->OrderItem
            OrderProduct orderItem = OrderProduct.builder()
                    .quantity(cartItem.getQuantity())
                    .product(cartItem.getProduct())
                    .totalPrice(cartItem.getQuantity() * cartItem.getProduct().getSP())
                    .order(order)
                    .build();

            orderAmount.set(orderAmount.get() + orderItem.getTotalPrice());
            return orderItem;
        }).collect(Collectors.toList());


        order.setOrderProductList(orderItems);
        order.setTotalAmount(orderAmount.get());

        System.out.println(order.getOrderProductList().size());

        //
        cart.setCartProductList(new ArrayList<>());
        cartRepo.save(cart);
        Order savedOrder = orderRepo.save(order);
        return modelMapper.map(savedOrder, OrderDto.class);
    }
    @Override
    public void removeOrder(String orderId) {
        Order order = orderRepo.findById(orderId).orElseThrow(()->new ResourceNotFound());
        orderRepo.delete(order);
    }

    @Override
    public List<OrderDto> getAllOrderOfUser(String userId) {
         User user =  userRepo.findById(userId).orElseThrow(()-> new ResourceNotFound());
         List<Order> list = orderRepo.findByUser(user);
          List<OrderDto> flist = list.stream().map(order -> modelMapper.map(order,OrderDto.class)).collect(Collectors.toList());
          return flist;
    }

    @Override
    public PageableResponse<OrderDto> getAllOrder(int pageNumber, int pageSize, String sortBy, String dir) {
        Sort sort = (dir.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<Order> page = orderRepo.findAll(pageable);
         List<Order> list = page.getContent();
          List<OrderDto> orderDtoList = list.stream().map(order -> modelMapper.map(order,OrderDto.class)).collect(Collectors.toList());
          PageableResponse<OrderDto> pageableResponse = new PageableResponse<>();
          pageableResponse.setPageNumber(page.getNumber());
          pageableResponse.setPageSize(page.getSize());
          pageableResponse.setContent(orderDtoList);
          pageableResponse.setTotalPages(page.getTotalPages());
          pageableResponse.setTotalElement(page.getTotalElements());
          return  pageableResponse;
    }
}
