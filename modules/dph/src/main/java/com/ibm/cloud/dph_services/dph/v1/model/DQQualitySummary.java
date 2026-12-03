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
 * Aggregated data quality check counts for a data contract test run.
 */
public class DQQualitySummary extends GenericModel {

  /**
   * Overall data quality check status.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  protected String status;
  @SerializedName("total_checks")
  protected Long totalChecks;
  @SerializedName("passed_checks")
  protected Long passedChecks;
  @SerializedName("failed_checks")
  protected Long failedChecks;
  @SerializedName("error_checks")
  protected Long errorChecks;

  /**
   * Builder.
   */
  public static class Builder {
    private String status;
    private Long totalChecks;
    private Long passedChecks;
    private Long failedChecks;
    private Long errorChecks;

    /**
     * Instantiates a new Builder from an existing DQQualitySummary instance.
     *
     * @param dqQualitySummary the instance to initialize the Builder with
     */
    private Builder(DQQualitySummary dqQualitySummary) {
      this.status = dqQualitySummary.status;
      this.totalChecks = dqQualitySummary.totalChecks;
      this.passedChecks = dqQualitySummary.passedChecks;
      this.failedChecks = dqQualitySummary.failedChecks;
      this.errorChecks = dqQualitySummary.errorChecks;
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
     * Builds a DQQualitySummary.
     *
     * @return the new DQQualitySummary instance
     */
    public DQQualitySummary build() {
      return new DQQualitySummary(this);
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQQualitySummary builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the totalChecks.
     *
     * @param totalChecks the totalChecks
     * @return the DQQualitySummary builder
     */
    public Builder totalChecks(long totalChecks) {
      this.totalChecks = totalChecks;
      return this;
    }

    /**
     * Set the passedChecks.
     *
     * @param passedChecks the passedChecks
     * @return the DQQualitySummary builder
     */
    public Builder passedChecks(long passedChecks) {
      this.passedChecks = passedChecks;
      return this;
    }

    /**
     * Set the failedChecks.
     *
     * @param failedChecks the failedChecks
     * @return the DQQualitySummary builder
     */
    public Builder failedChecks(long failedChecks) {
      this.failedChecks = failedChecks;
      return this;
    }

    /**
     * Set the errorChecks.
     *
     * @param errorChecks the errorChecks
     * @return the DQQualitySummary builder
     */
    public Builder errorChecks(long errorChecks) {
      this.errorChecks = errorChecks;
      return this;
    }
  }

  protected DQQualitySummary() { }

  protected DQQualitySummary(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    status = builder.status;
    totalChecks = builder.totalChecks;
    passedChecks = builder.passedChecks;
    failedChecks = builder.failedChecks;
    errorChecks = builder.errorChecks;
  }

  /**
   * New builder.
   *
   * @return a DQQualitySummary builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the status.
   *
   * Overall data quality check status.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the totalChecks.
   *
   * Total number of data quality checks executed.
   *
   * @return the totalChecks
   */
  public Long totalChecks() {
    return totalChecks;
  }

  /**
   * Gets the passedChecks.
   *
   * Number of data quality checks that passed.
   *
   * @return the passedChecks
   */
  public Long passedChecks() {
    return passedChecks;
  }

  /**
   * Gets the failedChecks.
   *
   * Number of data quality checks that failed.
   *
   * @return the failedChecks
   */
  public Long failedChecks() {
    return failedChecks;
  }

  /**
   * Gets the errorChecks.
   *
   * Number of data quality checks that resulted in an error.
   *
   * @return the errorChecks
   */
  public Long errorChecks() {
    return errorChecks;
  }
}

