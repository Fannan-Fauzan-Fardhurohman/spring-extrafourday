package com.dibimbing.extradayfour.exception;

public class DuplicateResourceException extends RuntimeException {
  private final String resourceName;
  private final String conflictField;
  private final Object conflictValue;

  public DuplicateResourceException(String resourceName, String conflictField, Object conflictValue) {
    super(resourceName + " dengan '" + conflictField + "' '" + conflictValue + "' sudah ada.");
    this.resourceName = resourceName;
    this.conflictField = conflictField;
    this.conflictValue = conflictValue;
  }

  public String getResourceName() {
    return resourceName;
  }

  public String getConflictField() {
    return conflictField;
  }

  public Object getConflictValue() {
    return conflictValue;
  }
}
