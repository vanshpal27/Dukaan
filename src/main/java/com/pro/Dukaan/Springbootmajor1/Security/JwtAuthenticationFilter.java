package com.pro.Dukaan.Springbootmajor1.Security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.persistence.Access;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {



    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. We will take out the header from the request and fetch the token and user from it
        //  In Authentication the header will be which will like :Bearer dfbhdfbsbfshbg"




        String requestHeader = request.getHeader("Authorization");

        String token = null;
        String email = null;

        if(requestHeader!=null && requestHeader.startsWith("Bearer"))
        {
            token = requestHeader.substring(7);
           try {

               email = jwtHelper.getUsernameFromToken(token);
               System.out.println("Token username :{}" + email);

           }
           catch (IllegalArgumentException argumentException)
           {
               logger.info("illegalArgument while fetching the user !! ");
               argumentException.printStackTrace();
           }
           catch (ExpiredJwtException e)
           {
               logger.info("Given Jwt is expired !! ");
               e.printStackTrace();
           }
           catch (MalformedJwtException e)
           {
               logger.info("Some changes done in the token !! ");
               e.printStackTrace();
           }
           catch (Exception exception)
           {
               exception.printStackTrace();
           }
        }
        else {
            logger.info("Invalid Header !! Header is not starting from the Bearer");
        }


        if(email!=null&& SecurityContextHolder.getContext().getAuthentication()==null)
        {
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);
            if(email.equals(userDetails.getUsername()) && !jwtHelper.isTokenExpired(token))
            {
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                authentication.setDetails( new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);

            }
        }

        filterChain.doFilter(request, response);
    }
}
