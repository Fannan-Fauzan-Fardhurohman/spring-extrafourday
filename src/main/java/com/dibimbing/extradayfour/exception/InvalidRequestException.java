package com.dibimbing.extradayfour.exception;

public class InvalidRequestException extends RuntimeException {
  private final String field;

  public InvalidRequestException(String field, String message) {
    super("Validasi gagal pada field '"+field+"': "+message);
    this.field = field;
  }
  public String getField() {
    return field;
  }
}
