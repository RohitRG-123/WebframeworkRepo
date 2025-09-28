package com.myfiles.ms.common.controller;

import com.myfiles.ms.common.dto.RequestDTO;

/**
 * This is a base controller for the main REST controllers.
 * Provides common functionality for controllers handling requests with RequestDto.
 * 
 * @param <T> type of request DTO extending RequestDto
 * 
 * @author ROHAN
 */
public abstract class BaseController<T extends RequestDTO> {

    // You can define shared methods or properties for controllers here
    // Example:
    // protected ResponseEntity<ApiResponse> buildSuccessResponse(ApiResponse response) {
    //     return ResponseEntity.ok(response);
    // }

}
