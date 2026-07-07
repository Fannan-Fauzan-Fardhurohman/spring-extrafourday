package com.dibimbing.extradayfour.exception;

import com.dibimbing.extradayfour.dto.response.ApiResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
  private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  // nanganin 404
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ApiResponseDto<Void>> handleResourceNotFound(ResourceNotFoundException ex){
    logger.warn("[404 NOT FOUND] Resource tidak ditemukan → resource='{}', id='{}'",
            ex.getResourceName(), ex.getResourceId());
    logger.debug("[404 NOT FOUND] Detail pesan: {}", ex.getMessage());

    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ApiResponseDto.error(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
  }

  @ExceptionHandler(DuplicateResourceException.class)
  public ResponseEntity<ApiResponseDto<Void>> handleDuplicateResource(DuplicateResourceException ex){
    logger.warn("[409 CONFLICT] Duplikat data terdeteksi → resource='{}', field='{}', value='{}'",
            ex.getResourceName(), ex.getConflictField(), ex.getConflictValue());
    logger.debug("[409 CONFLICT] Detail pesan: {}", ex.getMessage());

    return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(ApiResponseDto.error(HttpStatus.CONFLICT.value(),ex.getMessage()));
  }

  @ExceptionHandler(InvalidRequestException.class)
  public ResponseEntity<ApiResponseDto<Void>> handleInvalidRequest(InvalidRequestException ex){
    logger.warn("400 BAD REQUEST validasi bisnis fgagal -> field='{}', pesan='{}' ",ex.getField(), ex.getMessage());

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ApiResponseDto.error(HttpStatus.BAD_REQUEST.value(),ex.getMessage()));
  }
}
