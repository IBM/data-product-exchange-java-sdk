/*
 * (C) Copyright IBM Corp. 2026.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */

package com.ibm.cloud.dph_services.dph.v1.model;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Schema validation error/result detail for a dataset asset.
 */
public class DQSchemaValidationResult extends GenericModel {

  protected String level;
  protected String message;
  protected Boolean blocking;
  @SerializedName("column_name")
  protected String columnName;
  @SerializedName("actual_value")
  protected String actualValue;
  @SerializedName("failure_type")
  protected String failureType;
  @SerializedName("expected_value")
  protected String expectedValue;

  /**
   * Builder.
   */
  public static class Builder {
    private String level;
    private String message;
    private Boolean blocking;
    private String columnName;
    private String actualValue;
    private String failureType;
    private String expectedValue;

    /**
     * Instantiates a new Builder from an existing DQSchemaValidationResult instance.
     *
     * @param dqSchemaValidationResult the instance to initialize the Builder with
     */
    private Builder(DQSchemaValidationResult dqSchemaValidationResult) {
      this.level = dqSchemaValidationResult.level;
      this.message = dqSchemaValidationResult.message;
      this.blocking = dqSchemaValidationResult.blocking;
      this.columnName = dqSchemaValidationResult.columnName;
      this.actualValue = dqSchemaValidationResult.actualValue;
      this.failureType = dqSchemaValidationResult.failureType;
      this.expectedValue = dqSchemaValidationResult.expectedValue;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DQSchemaValidationResult.
     *
     * @return the new DQSchemaValidationResult instance
     */
    public DQSchemaValidationResult build() {
      return new DQSchemaValidationResult(this);
    }

    /**
     * Set the level.
     *
     * @param level the level
     * @return the DQSchemaValidationResult builder
     */
    public Builder level(String level) {
      this.level = level;
      return this;
    }

    /**
     * Set the message.
     *
     * @param message the message
     * @return the DQSchemaValidationResult builder
     */
    public Builder message(String message) {
      this.message = message;
      return this;
    }

    /**
     * Set the blocking.
     *
     * @param blocking the blocking
     * @return the DQSchemaValidationResult builder
     */
    public Builder blocking(Boolean blocking) {
      this.blocking = blocking;
      return this;
    }

    /**
     * Set the columnName.
     *
     * @param columnName the columnName
     * @return the DQSchemaValidationResult builder
     */
    public Builder columnName(String columnName) {
      this.columnName = columnName;
      return this;
    }

    /**
     * Set the actualValue.
     *
     * @param actualValue the actualValue
     * @return the DQSchemaValidationResult builder
     */
    public Builder actualValue(String actualValue) {
      this.actualValue = actualValue;
      return this;
    }

    /**
     * Set the failureType.
     *
     * @param failureType the failureType
     * @return the DQSchemaValidationResult builder
     */
    public Builder failureType(String failureType) {
      this.failureType = failureType;
      return this;
    }

    /**
     * Set the expectedValue.
     *
     * @param expectedValue the expectedValue
     * @return the DQSchemaValidationResult builder
     */
    public Builder expectedValue(String expectedValue) {
      this.expectedValue = expectedValue;
      return this;
    }
  }

  protected DQSchemaValidationResult() { }

  protected DQSchemaValidationResult(Builder builder) {
    level = builder.level;
    message = builder.message;
    blocking = builder.blocking;
    columnName = builder.columnName;
    actualValue = builder.actualValue;
    failureType = builder.failureType;
    expectedValue = builder.expectedValue;
  }

  /**
   * New builder.
   *
   * @return a DQSchemaValidationResult builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the level.
   *
   * Validation level indicating column or asset-level check.
   *
   * @return the level
   */
  public String level() {
    return level;
  }

  /**
   * Gets the message.
   *
   * Descriptive schema validation failure message.
   *
   * @return the message
   */
  public String message() {
    return message;
  }

  /**
   * Gets the blocking.
   *
   * Indicates whether the validation failure is blocking.
   *
   * @return the blocking
   */
  public Boolean blocking() {
    return blocking;
  }

  /**
   * Gets the columnName.
   *
   * The column name associated with the mismatch.
   *
   * @return the columnName
   */
  public String columnName() {
    return columnName;
  }

  /**
   * Gets the actualValue.
   *
   * The actual value or type present in the asset.
   *
   * @return the actualValue
   */
  public String actualValue() {
    return actualValue;
  }

  /**
   * Gets the failureType.
   *
   * The type of the validation failure.
   *
   * @return the failureType
   */
  public String failureType() {
    return failureType;
  }

  /**
   * Gets the expectedValue.
   *
   * The expected value or type specified in the contract.
   *
   * @return the expectedValue
   */
  public String expectedValue() {
    return expectedValue;
  }
}

