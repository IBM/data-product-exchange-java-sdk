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
 * Nullability constraint validation result for a column.
 */
public class DQColumnRequired extends GenericModel {

  /**
   * Validation status of the nullability check.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  @SerializedName("expected_required")
  protected Boolean expectedRequired;
  @SerializedName("actual_nullable")
  protected Boolean actualNullable;
  @SerializedName("null_count")
  protected Long nullCount;
  protected String status;

  /**
   * Builder.
   */
  public static class Builder {
    private Boolean expectedRequired;
    private Boolean actualNullable;
    private Long nullCount;
    private String status;

    /**
     * Instantiates a new Builder from an existing DQColumnRequired instance.
     *
     * @param dqColumnRequired the instance to initialize the Builder with
     */
    private Builder(DQColumnRequired dqColumnRequired) {
      this.expectedRequired = dqColumnRequired.expectedRequired;
      this.actualNullable = dqColumnRequired.actualNullable;
      this.nullCount = dqColumnRequired.nullCount;
      this.status = dqColumnRequired.status;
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
     * Builds a DQColumnRequired.
     *
     * @return the new DQColumnRequired instance
     */
    public DQColumnRequired build() {
      return new DQColumnRequired(this);
    }

    /**
     * Set the expectedRequired.
     *
     * @param expectedRequired the expectedRequired
     * @return the DQColumnRequired builder
     */
    public Builder expectedRequired(Boolean expectedRequired) {
      this.expectedRequired = expectedRequired;
      return this;
    }

    /**
     * Set the actualNullable.
     *
     * @param actualNullable the actualNullable
     * @return the DQColumnRequired builder
     */
    public Builder actualNullable(Boolean actualNullable) {
      this.actualNullable = actualNullable;
      return this;
    }

    /**
     * Set the nullCount.
     *
     * @param nullCount the nullCount
     * @return the DQColumnRequired builder
     */
    public Builder nullCount(long nullCount) {
      this.nullCount = nullCount;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQColumnRequired builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }
  }

  protected DQColumnRequired() { }

  protected DQColumnRequired(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    expectedRequired = builder.expectedRequired;
    actualNullable = builder.actualNullable;
    nullCount = builder.nullCount;
    status = builder.status;
  }

  /**
   * New builder.
   *
   * @return a DQColumnRequired builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the expectedRequired.
   *
   * Whether the contract declares the column as required (no nulls).
   *
   * @return the expectedRequired
   */
  public Boolean expectedRequired() {
    return expectedRequired;
  }

  /**
   * Gets the actualNullable.
   *
   * Whether the column actually allows nulls in the data source.
   *
   * @return the actualNullable
   */
  public Boolean actualNullable() {
    return actualNullable;
  }

  /**
   * Gets the nullCount.
   *
   * Number of null values found in the column.
   *
   * @return the nullCount
   */
  public Long nullCount() {
    return nullCount;
  }

  /**
   * Gets the status.
   *
   * Validation status of the nullability check.
   *
   * @return the status
   */
  public String status() {
    return status;
  }
}

