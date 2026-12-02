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
 * Execution result details for a single data quality check.
 */
public class DQCheckResultDetails extends GenericModel {

  /**
   * Status of the data quality check.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
    /** error. */
    String ERROR = "error";
    /** warning. */
    String WARNING = "warning";
  }

  @SerializedName("tested_record_count")
  protected Long testedRecordCount;
  @SerializedName("passed_record_count")
  protected Long passedRecordCount;
  @SerializedName("failed_record_count")
  protected Long failedRecordCount;
  @SerializedName("failure_percentage")
  protected Double failurePercentage;
  protected String status;

  /**
   * Builder.
   */
  public static class Builder {
    private Long testedRecordCount;
    private Long passedRecordCount;
    private Long failedRecordCount;
    private Double failurePercentage;
    private String status;

    /**
     * Instantiates a new Builder from an existing DQCheckResultDetails instance.
     *
     * @param dqCheckResultDetails the instance to initialize the Builder with
     */
    private Builder(DQCheckResultDetails dqCheckResultDetails) {
      this.testedRecordCount = dqCheckResultDetails.testedRecordCount;
      this.passedRecordCount = dqCheckResultDetails.passedRecordCount;
      this.failedRecordCount = dqCheckResultDetails.failedRecordCount;
      this.failurePercentage = dqCheckResultDetails.failurePercentage;
      this.status = dqCheckResultDetails.status;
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
     * Builds a DQCheckResultDetails.
     *
     * @return the new DQCheckResultDetails instance
     */
    public DQCheckResultDetails build() {
      return new DQCheckResultDetails(this);
    }

    /**
     * Set the testedRecordCount.
     *
     * @param testedRecordCount the testedRecordCount
     * @return the DQCheckResultDetails builder
     */
    public Builder testedRecordCount(long testedRecordCount) {
      this.testedRecordCount = testedRecordCount;
      return this;
    }

    /**
     * Set the passedRecordCount.
     *
     * @param passedRecordCount the passedRecordCount
     * @return the DQCheckResultDetails builder
     */
    public Builder passedRecordCount(long passedRecordCount) {
      this.passedRecordCount = passedRecordCount;
      return this;
    }

    /**
     * Set the failedRecordCount.
     *
     * @param failedRecordCount the failedRecordCount
     * @return the DQCheckResultDetails builder
     */
    public Builder failedRecordCount(long failedRecordCount) {
      this.failedRecordCount = failedRecordCount;
      return this;
    }

    /**
     * Set the failurePercentage.
     *
     * @param failurePercentage the failurePercentage
     * @return the DQCheckResultDetails builder
     */
    public Builder failurePercentage(Double failurePercentage) {
      this.failurePercentage = failurePercentage;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQCheckResultDetails builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }
  }

  protected DQCheckResultDetails() { }

  protected DQCheckResultDetails(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    testedRecordCount = builder.testedRecordCount;
    passedRecordCount = builder.passedRecordCount;
    failedRecordCount = builder.failedRecordCount;
    failurePercentage = builder.failurePercentage;
    status = builder.status;
  }

  /**
   * New builder.
   *
   * @return a DQCheckResultDetails builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the testedRecordCount.
   *
   * Number of records that were tested.
   *
   * @return the testedRecordCount
   */
  public Long testedRecordCount() {
    return testedRecordCount;
  }

  /**
   * Gets the passedRecordCount.
   *
   * Number of records that passed the check.
   *
   * @return the passedRecordCount
   */
  public Long passedRecordCount() {
    return passedRecordCount;
  }

  /**
   * Gets the failedRecordCount.
   *
   * Number of records that failed the check.
   *
   * @return the failedRecordCount
   */
  public Long failedRecordCount() {
    return failedRecordCount;
  }

  /**
   * Gets the failurePercentage.
   *
   * Percentage of records that failed the check.
   *
   * @return the failurePercentage
   */
  public Double failurePercentage() {
    return failurePercentage;
  }

  /**
   * Gets the status.
   *
   * Status of the data quality check.
   *
   * @return the status
   */
  public String status() {
    return status;
  }
}

