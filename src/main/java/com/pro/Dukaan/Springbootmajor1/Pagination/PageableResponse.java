package com.pro.Dukaan.Springbootmajor1.Pagination;

import lombok.*;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageableResponse<T>{

    List<T> content;
    int pageNumber;
    int pageSize;
    long totalElement;
    int totalPages;


}
