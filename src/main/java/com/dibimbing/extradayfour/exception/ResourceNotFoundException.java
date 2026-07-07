package com.dibimbing.extradayfour.exception;

public class ResourceNotFoundException extends RuntimeException {
  private final String resourceName;
  private final Object resourceId;

  public ResourceNotFoundException(String resourceName, Object resourceId) {
    super(resourceName + " dengan id '" + resourceId + "' tidak ditemukan.");
    this.resourceName = resourceName;
    this.resourceId = resourceId;
  }

  public String getResourceName(){
    return resourceName;
  }

  public Object getResourceId(){
    return resourceId;
  }
}
