package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

/**
 * This class contains the pagination properties.
 * @author ROHAN
 */
@Getter
@Setter
public class PaginationDTO extends ResponseDTO implements Serializable {

    private static final long serialVersionUID = 563913917911850285L;

    // The current page number
    private Integer currentPage;

    // The page size
    private Integer pageSize;

    // The total number of elements
    private Long totalElements;

    // The total number of pages
    private Integer totalNumberOfPages;
}
