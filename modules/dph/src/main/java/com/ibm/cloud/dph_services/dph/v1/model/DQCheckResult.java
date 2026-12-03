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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Data quality check result for a specific dataset and rule.
 */
public class DQCheckResult extends GenericModel {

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

  protected DQDataset dataset;
  @SerializedName("data_quality_rule")
  protected DQRule dataQualityRule;
  protected String status;
  @SerializedName("failed_record_count")
  protected Long failedRecordCount;
  @SerializedName("tested_record_count")
  protected Long testedRecordCount;
  @SerializedName("passed_record_count")
  protected Long passedRecordCount;
  @SerializedName("run_by")
  protected String runBy;
  protected List<DQLogEntry> logs;
  protected Date start;
  protected Date end;

  /**
   * Builder.
   */
  public static class Builder {
    private DQDataset dataset;
    private DQRule dataQualityRule;
    private String status;
    private Long failedRecordCount;
    private Long testedRecordCount;
    private Long passedRecordCount;
    private String runBy;
    private List<DQLogEntry> logs;
    private Date start;
    private Date end;

    /**
     * Instantiates a new Builder from an existing DQCheckResult instance.
     *
     * @param dqCheckResult the instance to initialize the Builder with
     */
    private Builder(DQCheckResult dqCheckResult) {
      this.dataset = dqCheckResult.dataset;
      this.dataQualityRule = dqCheckResult.dataQualityRule;
      this.status = dqCheckResult.status;
      this.failedRecordCount = dqCheckResult.failedRecordCount;
      this.testedRecordCount = dqCheckResult.testedRecordCount;
      this.passedRecordCount = dqCheckResult.passedRecordCount;
      this.runBy = dqCheckResult.runBy;
      this.logs = dqCheckResult.logs;
      this.start = dqCheckResult.start;
      this.end = dqCheckResult.end;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param dataset the dataset
     * @param dataQualityRule the dataQualityRule
     * @param status the status
     * @param start the start
     * @param end the end
     */
    public Builder(DQDataset dataset, DQRule dataQualityRule, String status, Date start, Date end) {
      this.dataset = dataset;
      this.dataQualityRule = dataQualityRule;
      this.status = status;
      this.start = start;
      this.end = end;
    }

    /**
     * Builds a DQCheckResult.
     *
     * @return the new DQCheckResult instance
     */
    public DQCheckResult build() {
      return new DQCheckResult(this);
    }

    /**
     * Adds a new element to logs.
     *
     * @param logs the new element to be added
     * @return the DQCheckResult builder
     */
    public Builder addLogs(DQLogEntry logs) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(logs,
        "logs cannot be null");
      if (this.logs == null) {
        this.logs = new ArrayList<DQLogEntry>();
      }
      this.logs.add(logs);
      return this;
    }

    /**
     * Set the dataset.
     *
     * @param dataset the dataset
     * @return the DQCheckResult builder
     */
    public Builder dataset(DQDataset dataset) {
      this.dataset = dataset;
      return this;
    }

    /**
     * Set the dataQualityRule.
     *
     * @param dataQualityRule the dataQualityRule
     * @return the DQCheckResult builder
     */
    public Builder dataQualityRule(DQRule dataQualityRule) {
      this.dataQualityRule = dataQualityRule;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQCheckResult builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the failedRecordCount.
     *
     * @param failedRecordCount the failedRecordCount
     * @return the DQCheckResult builder
     */
    public Builder failedRecordCount(long failedRecordCount) {
      this.failedRecordCount = failedRecordCount;
      return this;
    }

    /**
     * Set the testedRecordCount.
     *
     * @param testedRecordCount the testedRecordCount
     * @return the DQCheckResult builder
     */
    public Builder testedRecordCount(long testedRecordCount) {
      this.testedRecordCount = testedRecordCount;
      return this;
    }

    /**
     * Set the passedRecordCount.
     *
     * @param passedRecordCount the passedRecordCount
     * @return the DQCheckResult builder
     */
    public Builder passedRecordCount(long passedRecordCount) {
      this.passedRecordCount = passedRecordCount;
      return this;
    }

    /**
     * Set the runBy.
     *
     * @param runBy the runBy
     * @return the DQCheckResult builder
     */
    public Builder runBy(String runBy) {
      this.runBy = runBy;
      return this;
    }

    /**
     * Set the logs.
     * Existing logs will be replaced.
     *
     * @param logs the logs
     * @return the DQCheckResult builder
     */
    public Builder logs(List<DQLogEntry> logs) {
      this.logs = logs;
      return this;
    }

    /**
     * Set the start.
     *
     * @param start the start
     * @return the DQCheckResult builder
     */
    public Builder start(Date start) {
      this.start = start;
      return this;
    }

    /**
     * Set the end.
     *
     * @param end the end
     * @return the DQCheckResult builder
     */
    public Builder end(Date end) {
      this.end = end;
      return this;
    }
  }

  protected DQCheckResult() { }

  protected DQCheckResult(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.dataset,
      "dataset cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.dataQualityRule,
      "dataQualityRule cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.start,
      "start cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.end,
      "end cannot be null");
    dataset = builder.dataset;
    dataQualityRule = builder.dataQualityRule;
    status = builder.status;
    failedRecordCount = builder.failedRecordCount;
    testedRecordCount = builder.testedRecordCount;
    passedRecordCount = builder.passedRecordCount;
    runBy = builder.runBy;
    logs = builder.logs;
    start = builder.start;
    end = builder.end;
  }

  /**
   * New builder.
   *
   * @return a DQCheckResult builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the dataset.
   *
   * Dataset information for data quality check.
   *
   * @return the dataset
   */
  public DQDataset dataset() {
    return dataset;
  }

  /**
   * Gets the dataQualityRule.
   *
   * Data quality rule information.
   *
   * @return the dataQualityRule
   */
  public DQRule dataQualityRule() {
    return dataQualityRule;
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

  /**
   * Gets the failedRecordCount.
   *
   * Number of records that failed the data quality check.
   *
   * @return the failedRecordCount
   */
  public Long failedRecordCount() {
    return failedRecordCount;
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
   * Number of records that passed the data quality check.
   *
   * @return the passedRecordCount
   */
  public Long passedRecordCount() {
    return passedRecordCount;
  }

  /**
   * Gets the runBy.
   *
   * User or service ID who initiated the test.
   *
   * @return the runBy
   */
  public String runBy() {
    return runBy;
  }

  /**
   * Gets the logs.
   *
   * Log entries for this check.
   *
   * @return the logs
   */
  public List<DQLogEntry> logs() {
    return logs;
  }

  /**
   * Gets the start.
   *
   * Start time of the check in ISO 8601 format.
   *
   * @return the start
   */
  public Date start() {
    return start;
  }

  /**
   * Gets the end.
   *
   * End time of the check in ISO 8601 format.
   *
   * @return the end
   */
  public Date end() {
    return end;
  }
}

