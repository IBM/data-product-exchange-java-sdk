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
 * Primary key constraint validation result for a column.
 */
public class DQColumnPrimaryKey extends GenericModel {

  /**
   * Validation status of the primary key check.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  @SerializedName("expected_primary_key")
  protected Boolean expectedPrimaryKey;
  @SerializedName("actual_primary_key")
  protected Boolean actualPrimaryKey;
  @SerializedName("expected_position")
  protected Long expectedPosition;
  @SerializedName("actual_position")
  protected Long actualPosition;
  protected String status;

  /**
   * Builder.
   */
  public static class Builder {
    private Boolean expectedPrimaryKey;
    private Boolean actualPrimaryKey;
    private Long expectedPosition;
    private Long actualPosition;
    private String status;

    /**
     * Instantiates a new Builder from an existing DQColumnPrimaryKey instance.
     *
     * @param dqColumnPrimaryKey the instance to initialize the Builder with
     */
    private Builder(DQColumnPrimaryKey dqColumnPrimaryKey) {
      this.expectedPrimaryKey = dqColumnPrimaryKey.expectedPrimaryKey;
      this.actualPrimaryKey = dqColumnPrimaryKey.actualPrimaryKey;
      this.expectedPosition = dqColumnPrimaryKey.expectedPosition;
      this.actualPosition = dqColumnPrimaryKey.actualPosition;
      this.status = dqColumnPrimaryKey.status;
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
     * Builds a DQColumnPrimaryKey.
     *
     * @return the new DQColumnPrimaryKey instance
     */
    public DQColumnPrimaryKey build() {
      return new DQColumnPrimaryKey(this);
    }

    /**
     * Set the expectedPrimaryKey.
     *
     * @param expectedPrimaryKey the expectedPrimaryKey
     * @return the DQColumnPrimaryKey builder
     */
    public Builder expectedPrimaryKey(Boolean expectedPrimaryKey) {
      this.expectedPrimaryKey = expectedPrimaryKey;
      return this;
    }

    /**
     * Set the actualPrimaryKey.
     *
     * @param actualPrimaryKey the actualPrimaryKey
     * @return the DQColumnPrimaryKey builder
     */
    public Builder actualPrimaryKey(Boolean actualPrimaryKey) {
      this.actualPrimaryKey = actualPrimaryKey;
      return this;
    }

    /**
     * Set the expectedPosition.
     *
     * @param expectedPosition the expectedPosition
     * @return the DQColumnPrimaryKey builder
     */
    public Builder expectedPosition(long expectedPosition) {
      this.expectedPosition = expectedPosition;
      return this;
    }

    /**
     * Set the actualPosition.
     *
     * @param actualPosition the actualPosition
     * @return the DQColumnPrimaryKey builder
     */
    public Builder actualPosition(long actualPosition) {
      this.actualPosition = actualPosition;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQColumnPrimaryKey builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }
  }

  protected DQColumnPrimaryKey() { }

  protected DQColumnPrimaryKey(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    expectedPrimaryKey = builder.expectedPrimaryKey;
    actualPrimaryKey = builder.actualPrimaryKey;
    expectedPosition = builder.expectedPosition;
    actualPosition = builder.actualPosition;
    status = builder.status;
  }

  /**
   * New builder.
   *
   * @return a DQColumnPrimaryKey builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the expectedPrimaryKey.
   *
   * Whether the contract declares this column as a primary key.
   *
   * @return the expectedPrimaryKey
   */
  public Boolean expectedPrimaryKey() {
    return expectedPrimaryKey;
  }

  /**
   * Gets the actualPrimaryKey.
   *
   * Whether the column is actually a primary key in the data source.
   *
   * @return the actualPrimaryKey
   */
  public Boolean actualPrimaryKey() {
    return actualPrimaryKey;
  }

  /**
   * Gets the expectedPosition.
   *
   * Expected ordinal position of this column in the primary key.
   *
   * @return the expectedPosition
   */
  public Long expectedPosition() {
    return expectedPosition;
  }

  /**
   * Gets the actualPosition.
   *
   * Actual ordinal position of this column in the primary key.
   *
   * @return the actualPosition
   */
  public Long actualPosition() {
    return actualPosition;
  }

  /**
   * Gets the status.
   *
   * Validation status of the primary key check.
   *
   * @return the status
   */
  public String status() {
    return status;
  }
}

