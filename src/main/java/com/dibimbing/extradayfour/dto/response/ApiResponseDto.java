package com.dibimbing.extradayfour.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ApiResponseDto<T> {
  private String status;
  private int statusCode;
  private String message;
  private T data;
  private LocalDateTime timestamp;


  public ApiResponseDto(){
    this.timestamp = LocalDateTime.now();
  }

  public static<T> ApiResponseDto<T> success(int statusCode, String message, T data){
    ApiResponseDto<T> resp = new ApiResponseDto<>();
    resp.status = "SUCCESS";
    resp.statusCode = statusCode;
    resp.message = message;
    resp.data = data;
    return resp;
  }

  public static<T> ApiResponseDto<T> error(int statusCode, String message){
    ApiResponseDto<T> resp = new ApiResponseDto<>();
    resp.status = "ERROR";
    resp.statusCode = statusCode;
    resp.message = message;
    resp.data = null;
    return resp;
  }
}
