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
import java.util.Map;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Data contract quality test execution results and run information.
 */
public class DataContractDQTestResult extends GenericModel {

  protected String id;
  protected String status;
  @SerializedName("data_contract_id")
  protected String dataContractId;
  @SerializedName("data_contract_name")
  protected String dataContractName;
  @SerializedName("data_contract_version")
  protected String dataContractVersion;
  @SerializedName("start_time")
  protected Date startTime;
  @SerializedName("run_by")
  protected String runBy;
  protected String message;
  @SerializedName("error_messages")
  protected List<ErrorMessage> errorMessages;
  protected DQContract contract;
  @SerializedName("server_mappings")
  protected List<DQServerMapping> serverMappings;
  @SerializedName("data_product")
  protected String dataProduct;
  protected Date start;
  protected Date end;
  protected List<DQLogEntry> logs;
  @SerializedName("check_results")
  protected List<DQCheckResult> checkResults;
  @SerializedName("project_id")
  protected String projectId;
  @SerializedName("schema_validation_results")
  protected Map<String, List<DQSchemaValidationResult>> schemaValidationResults;
  @SerializedName("data_assets")
  protected List<DQDataAsset> dataAssets;
  protected DQJob job;
  protected DQSummary summary;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String status;
    private String dataContractId;
    private String dataContractName;
    private String dataContractVersion;
    private Date startTime;
    private String runBy;
    private String message;
    private List<ErrorMessage> errorMessages;
    private DQContract contract;
    private List<DQServerMapping> serverMappings;
    private String dataProduct;
    private Date start;
    private Date end;
    private List<DQLogEntry> logs;
    private List<DQCheckResult> checkResults;
    private String projectId;
    private Map<String, List<DQSchemaValidationResult>> schemaValidationResults;
    private List<DQDataAsset> dataAssets;
    private DQJob job;
    private DQSummary summary;

    /**
     * Instantiates a new Builder from an existing DataContractDQTestResult instance.
     *
     * @param dataContractDqTestResult the instance to initialize the Builder with
     */
    private Builder(DataContractDQTestResult dataContractDqTestResult) {
      this.id = dataContractDqTestResult.id;
      this.status = dataContractDqTestResult.status;
      this.dataContractId = dataContractDqTestResult.dataContractId;
      this.dataContractName = dataContractDqTestResult.dataContractName;
      this.dataContractVersion = dataContractDqTestResult.dataContractVersion;
      this.startTime = dataContractDqTestResult.startTime;
      this.runBy = dataContractDqTestResult.runBy;
      this.message = dataContractDqTestResult.message;
      this.errorMessages = dataContractDqTestResult.errorMessages;
      this.contract = dataContractDqTestResult.contract;
      this.serverMappings = dataContractDqTestResult.serverMappings;
      this.dataProduct = dataContractDqTestResult.dataProduct;
      this.start = dataContractDqTestResult.start;
      this.end = dataContractDqTestResult.end;
      this.logs = dataContractDqTestResult.logs;
      this.checkResults = dataContractDqTestResult.checkResults;
      this.projectId = dataContractDqTestResult.projectId;
      this.schemaValidationResults = dataContractDqTestResult.schemaValidationResults;
      this.dataAssets = dataContractDqTestResult.dataAssets;
      this.job = dataContractDqTestResult.job;
      this.summary = dataContractDqTestResult.summary;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param contract the contract
     * @param start the start
     * @param end the end
     */
    public Builder(DQContract contract, Date start, Date end) {
      this.contract = contract;
      this.start = start;
      this.end = end;
    }

    /**
     * Builds a DataContractDQTestResult.
     *
     * @return the new DataContractDQTestResult instance
     */
    public DataContractDQTestResult build() {
      return new DataContractDQTestResult(this);
    }

    /**
     * Adds a new element to errorMessages.
     *
     * @param errorMessages the new element to be added
     * @return the DataContractDQTestResult builder
     */
    public Builder addErrorMessages(ErrorMessage errorMessages) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(errorMessages,
        "errorMessages cannot be null");
      if (this.errorMessages == null) {
        this.errorMessages = new ArrayList<ErrorMessage>();
      }
      this.errorMessages.add(errorMessages);
      return this;
    }

    /**
     * Adds a new element to serverMappings.
     *
     * @param serverMappings the new element to be added
     * @return the DataContractDQTestResult builder
     */
    public Builder addServerMappings(DQServerMapping serverMappings) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(serverMappings,
        "serverMappings cannot be null");
      if (this.serverMappings == null) {
        this.serverMappings = new ArrayList<DQServerMapping>();
      }
      this.serverMappings.add(serverMappings);
      return this;
    }

    /**
     * Adds a new element to logs.
     *
     * @param logs the new element to be added
     * @return the DataContractDQTestResult builder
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
     * Adds a new element to checkResults.
     *
     * @param checkResults the new element to be added
     * @return the DataContractDQTestResult builder
     */
    public Builder addCheckResults(DQCheckResult checkResults) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(checkResults,
        "checkResults cannot be null");
      if (this.checkResults == null) {
        this.checkResults = new ArrayList<DQCheckResult>();
      }
      this.checkResults.add(checkResults);
      return this;
    }

    /**
     * Adds a new element to dataAssets.
     *
     * @param dataAssets the new element to be added
     * @return the DataContractDQTestResult builder
     */
    public Builder addDataAssets(DQDataAsset dataAssets) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(dataAssets,
        "dataAssets cannot be null");
      if (this.dataAssets == null) {
        this.dataAssets = new ArrayList<DQDataAsset>();
      }
      this.dataAssets.add(dataAssets);
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DataContractDQTestResult builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DataContractDQTestResult builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the dataContractId.
     *
     * @param dataContractId the dataContractId
     * @return the DataContractDQTestResult builder
     */
    public Builder dataContractId(String dataContractId) {
      this.dataContractId = dataContractId;
      return this;
    }

    /**
     * Set the dataContractName.
     *
     * @param dataContractName the dataContractName
     * @return the DataContractDQTestResult builder
     */
    public Builder dataContractName(String dataContractName) {
      this.dataContractName = dataContractName;
      return this;
    }

    /**
     * Set the dataContractVersion.
     *
     * @param dataContractVersion the dataContractVersion
     * @return the DataContractDQTestResult builder
     */
    public Builder dataContractVersion(String dataContractVersion) {
      this.dataContractVersion = dataContractVersion;
      return this;
    }

    /**
     * Set the startTime.
     *
     * @param startTime the startTime
     * @return the DataContractDQTestResult builder
     */
    public Builder startTime(Date startTime) {
      this.startTime = startTime;
      return this;
    }

    /**
     * Set the runBy.
     *
     * @param runBy the runBy
     * @return the DataContractDQTestResult builder
     */
    public Builder runBy(String runBy) {
      this.runBy = runBy;
      return this;
    }

    /**
     * Set the message.
     *
     * @param message the message
     * @return the DataContractDQTestResult builder
     */
    public Builder message(String message) {
      this.message = message;
      return this;
    }

    /**
     * Set the errorMessages.
     * Existing errorMessages will be replaced.
     *
     * @param errorMessages the errorMessages
     * @return the DataContractDQTestResult builder
     */
    public Builder errorMessages(List<ErrorMessage> errorMessages) {
      this.errorMessages = errorMessages;
      return this;
    }

    /**
     * Set the contract.
     *
     * @param contract the contract
     * @return the DataContractDQTestResult builder
     */
    public Builder contract(DQContract contract) {
      this.contract = contract;
      return this;
    }

    /**
     * Set the serverMappings.
     * Existing serverMappings will be replaced.
     *
     * @param serverMappings the serverMappings
     * @return the DataContractDQTestResult builder
     */
    public Builder serverMappings(List<DQServerMapping> serverMappings) {
      this.serverMappings = serverMappings;
      return this;
    }

    /**
     * Set the dataProduct.
     *
     * @param dataProduct the dataProduct
     * @return the DataContractDQTestResult builder
     */
    public Builder dataProduct(String dataProduct) {
      this.dataProduct = dataProduct;
      return this;
    }

    /**
     * Set the start.
     *
     * @param start the start
     * @return the DataContractDQTestResult builder
     */
    public Builder start(Date start) {
      this.start = start;
      return this;
    }

    /**
     * Set the end.
     *
     * @param end the end
     * @return the DataContractDQTestResult builder
     */
    public Builder end(Date end) {
      this.end = end;
      return this;
    }

    /**
     * Set the logs.
     * Existing logs will be replaced.
     *
     * @param logs the logs
     * @return the DataContractDQTestResult builder
     */
    public Builder logs(List<DQLogEntry> logs) {
      this.logs = logs;
      return this;
    }

    /**
     * Set the checkResults.
     * Existing checkResults will be replaced.
     *
     * @param checkResults the checkResults
     * @return the DataContractDQTestResult builder
     */
    public Builder checkResults(List<DQCheckResult> checkResults) {
      this.checkResults = checkResults;
      return this;
    }

    /**
     * Set the projectId.
     *
     * @param projectId the projectId
     * @return the DataContractDQTestResult builder
     */
    public Builder projectId(String projectId) {
      this.projectId = projectId;
      return this;
    }

    /**
     * Set the schemaValidationResults.
     *
     * @param schemaValidationResults the schemaValidationResults
     * @return the DataContractDQTestResult builder
     */
    public Builder schemaValidationResults(Map<String, List<DQSchemaValidationResult>> schemaValidationResults) {
      this.schemaValidationResults = schemaValidationResults;
      return this;
    }

    /**
     * Set the dataAssets.
     * Existing dataAssets will be replaced.
     *
     * @param dataAssets the dataAssets
     * @return the DataContractDQTestResult builder
     */
    public Builder dataAssets(List<DQDataAsset> dataAssets) {
      this.dataAssets = dataAssets;
      return this;
    }

    /**
     * Set the job.
     *
     * @param job the job
     * @return the DataContractDQTestResult builder
     */
    public Builder job(DQJob job) {
      this.job = job;
      return this;
    }

    /**
     * Set the summary.
     *
     * @param summary the summary
     * @return the DataContractDQTestResult builder
     */
    public Builder summary(DQSummary summary) {
      this.summary = summary;
      return this;
    }
  }

  protected DataContractDQTestResult() { }

  protected DataContractDQTestResult(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.contract,
      "contract cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.start,
      "start cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.end,
      "end cannot be null");
    id = builder.id;
    status = builder.status;
    dataContractId = builder.dataContractId;
    dataContractName = builder.dataContractName;
    dataContractVersion = builder.dataContractVersion;
    startTime = builder.startTime;
    runBy = builder.runBy;
    message = builder.message;
    errorMessages = builder.errorMessages;
    contract = builder.contract;
    serverMappings = builder.serverMappings;
    dataProduct = builder.dataProduct;
    start = builder.start;
    end = builder.end;
    logs = builder.logs;
    checkResults = builder.checkResults;
    projectId = builder.projectId;
    schemaValidationResults = builder.schemaValidationResults;
    dataAssets = builder.dataAssets;
    job = builder.job;
    summary = builder.summary;
  }

  /**
   * New builder.
   *
   * @return a DataContractDQTestResult builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier for the test run.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the status.
   *
   * Current status of the test run.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the dataContractId.
   *
   * ID of the data contract being tested.
   *
   * @return the dataContractId
   */
  public String dataContractId() {
    return dataContractId;
  }

  /**
   * Gets the dataContractName.
   *
   * Name of the data contract.
   *
   * @return the dataContractName
   */
  public String dataContractName() {
    return dataContractName;
  }

  /**
   * Gets the dataContractVersion.
   *
   * Version of the data contract.
   *
   * @return the dataContractVersion
   */
  public String dataContractVersion() {
    return dataContractVersion;
  }

  /**
   * Gets the startTime.
   *
   * Start time of the test run (legacy field).
   *
   * @return the startTime
   */
  public Date startTime() {
    return startTime;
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
   * Gets the message.
   *
   * Descriptive message about the test result.
   *
   * @return the message
   */
  public String message() {
    return message;
  }

  /**
   * Gets the errorMessages.
   *
   * Error messages during the execution phase.
   *
   * @return the errorMessages
   */
  public List<ErrorMessage> errorMessages() {
    return errorMessages;
  }

  /**
   * Gets the contract.
   *
   * Contract information for data quality test.
   *
   * @return the contract
   */
  public DQContract contract() {
    return contract;
  }

  /**
   * Gets the serverMappings.
   *
   * Server mappings for the test execution.
   *
   * @return the serverMappings
   */
  public List<DQServerMapping> serverMappings() {
    return serverMappings;
  }

  /**
   * Gets the dataProduct.
   *
   * Data product name associated with the test.
   *
   * @return the dataProduct
   */
  public String dataProduct() {
    return dataProduct;
  }

  /**
   * Gets the start.
   *
   * Start time of the test in ISO 8601 format.
   *
   * @return the start
   */
  public Date start() {
    return start;
  }

  /**
   * Gets the end.
   *
   * End time of the test in ISO 8601 format.
   *
   * @return the end
   */
  public Date end() {
    return end;
  }

  /**
   * Gets the logs.
   *
   * Log entries for the test execution.
   *
   * @return the logs
   */
  public List<DQLogEntry> logs() {
    return logs;
  }

  /**
   * Gets the checkResults.
   *
   * Check results for each dataset and rule combination.
   *
   * @return the checkResults
   */
  public List<DQCheckResult> checkResults() {
    return checkResults;
  }

  /**
   * Gets the projectId.
   *
   * Unique identifier of the project associated with the test run.
   *
   * @return the projectId
   */
  public String projectId() {
    return projectId;
  }

  /**
   * Gets the schemaValidationResults.
   *
   * Schema validation results by physical name of dataset.
   *
   * @return the schemaValidationResults
   */
  public Map<String, List<DQSchemaValidationResult>> schemaValidationResults() {
    return schemaValidationResults;
  }

  /**
   * Gets the dataAssets.
   *
   * Data assets with schema validation and quality check results.
   *
   * @return the dataAssets
   */
  public List<DQDataAsset> dataAssets() {
    return dataAssets;
  }

  /**
   * Gets the job.
   *
   * Job details for a data quality test run.
   *
   * @return the job
   */
  public DQJob job() {
    return job;
  }

  /**
   * Gets the summary.
   *
   * Aggregated summary of schema validation and data quality results for a data contract test run.
   *
   * @return the summary
   */
  public DQSummary summary() {
    return summary;
  }
}

