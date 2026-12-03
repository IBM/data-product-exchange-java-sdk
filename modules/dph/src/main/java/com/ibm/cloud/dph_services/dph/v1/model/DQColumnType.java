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
 * Data type validation result for a column.
 */
public class DQColumnType extends GenericModel {

  /**
   * Validation status of the type check.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  @SerializedName("expected_logical_type")
  protected String expectedLogicalType;
  @SerializedName("actual_logical_type")
  protected String actualLogicalType;
  @SerializedName("expected_physical_type")
  protected String expectedPhysicalType;
  @SerializedName("actual_physical_type")
  protected String actualPhysicalType;
  protected String status;

  /**
   * Builder.
   */
  public static class Builder {
    private String expectedLogicalType;
    private String actualLogicalType;
    private String expectedPhysicalType;
    private String actualPhysicalType;
    private String status;

    /**
     * Instantiates a new Builder from an existing DQColumnType instance.
     *
     * @param dqColumnType the instance to initialize the Builder with
     */
    private Builder(DQColumnType dqColumnType) {
      this.expectedLogicalType = dqColumnType.expectedLogicalType;
      this.actualLogicalType = dqColumnType.actualLogicalType;
      this.expectedPhysicalType = dqColumnType.expectedPhysicalType;
      this.actualPhysicalType = dqColumnType.actualPhysicalType;
      this.status = dqColumnType.status;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param status the status
     */
    public Builder(String status) {
      this.status = status;
    }

    /**
     * Builds a DQColumnType.
     *
     * @return the new DQColumnType instance
     */
    public DQColumnType build() {
      return new DQColumnType(this);
    }

    /**
     * Set the expectedLogicalType.
     *
     * @param expectedLogicalType the expectedLogicalType
     * @return the DQColumnType builder
     */
    public Builder expectedLogicalType(String expectedLogicalType) {
      this.expectedLogicalType = expectedLogicalType;
      return this;
    }

    /**
     * Set the actualLogicalType.
     *
     * @param actualLogicalType the actualLogicalType
     * @return the DQColumnType builder
     */
    public Builder actualLogicalType(String actualLogicalType) {
      this.actualLogicalType = actualLogicalType;
      return this;
    }

    /**
     * Set the expectedPhysicalType.
     *
     * @param expectedPhysicalType the expectedPhysicalType
     * @return the DQColumnType builder
     */
    public Builder expectedPhysicalType(String expectedPhysicalType) {
      this.expectedPhysicalType = expectedPhysicalType;
      return this;
    }

    /**
     * Set the actualPhysicalType.
     *
     * @param actualPhysicalType the actualPhysicalType
     * @return the DQColumnType builder
     */
    public Builder actualPhysicalType(String actualPhysicalType) {
      this.actualPhysicalType = actualPhysicalType;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQColumnType builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }
  }

  protected DQColumnType() { }

  protected DQColumnType(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    expectedLogicalType = builder.expectedLogicalType;
    actualLogicalType = builder.actualLogicalType;
    expectedPhysicalType = builder.expectedPhysicalType;
    actualPhysicalType = builder.actualPhysicalType;
    status = builder.status;
  }

  /**
   * New builder.
   *
   * @return a DQColumnType builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the expectedLogicalType.
   *
   * Logical type expected per the contract.
   *
   * @return the expectedLogicalType
   */
  public String expectedLogicalType() {
    return expectedLogicalType;
  }

  /**
   * Gets the actualLogicalType.
   *
   * Actual logical type found in the data source.
   *
   * @return the actualLogicalType
   */
  public String actualLogicalType() {
    return actualLogicalType;
  }

  /**
   * Gets the expectedPhysicalType.
   *
   * Physical type expected per the contract.
   *
   * @return the expectedPhysicalType
   */
  public String expectedPhysicalType() {
    return expectedPhysicalType;
  }

  /**
   * Gets the actualPhysicalType.
   *
   * Actual physical type found in the data source.
   *
   * @return the actualPhysicalType
   */
  public String actualPhysicalType() {
    return actualPhysicalType;
  }

  /**
   * Gets the status.
   *
   * Validation status of the type check.
   *
   * @return the status
   */
  public String status() {
    return status;
  }
}

