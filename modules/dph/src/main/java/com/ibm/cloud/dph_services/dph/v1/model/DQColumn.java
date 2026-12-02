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
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Column-level validation and quality check results.
 */
public class DQColumn extends GenericModel {

  /**
   * Overall validation status for this column.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
    /** error. */
    String ERROR = "error";
  }

  protected String name;
  @SerializedName("physical_name")
  protected String physicalName;
  protected String status;
  @SerializedName("schema_validation")
  protected DQColumnSchemaValidation schemaValidation;
  @SerializedName("data_quality_checks")
  protected List<DQQualityCheck> dataQualityChecks;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private String physicalName;
    private String status;
    private DQColumnSchemaValidation schemaValidation;
    private List<DQQualityCheck> dataQualityChecks;

    /**
     * Instantiates a new Builder from an existing DQColumn instance.
     *
     * @param dqColumn the instance to initialize the Builder with
     */
    private Builder(DQColumn dqColumn) {
      this.name = dqColumn.name;
      this.physicalName = dqColumn.physicalName;
      this.status = dqColumn.status;
      this.schemaValidation = dqColumn.schemaValidation;
      this.dataQualityChecks = dqColumn.dataQualityChecks;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param name the name
     * @param status the status
     */
    public Builder(String name, String status) {
      this.name = name;
      this.status = status;
    }

    /**
     * Builds a DQColumn.
     *
     * @return the new DQColumn instance
     */
    public DQColumn build() {
      return new DQColumn(this);
    }

    /**
     * Adds a new element to dataQualityChecks.
     *
     * @param dataQualityChecks the new element to be added
     * @return the DQColumn builder
     */
    public Builder addDataQualityChecks(DQQualityCheck dataQualityChecks) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(dataQualityChecks,
        "dataQualityChecks cannot be null");
      if (this.dataQualityChecks == null) {
        this.dataQualityChecks = new ArrayList<DQQualityCheck>();
      }
      this.dataQualityChecks.add(dataQualityChecks);
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the DQColumn builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the physicalName.
     *
     * @param physicalName the physicalName
     * @return the DQColumn builder
     */
    public Builder physicalName(String physicalName) {
      this.physicalName = physicalName;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQColumn builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the schemaValidation.
     *
     * @param schemaValidation the schemaValidation
     * @return the DQColumn builder
     */
    public Builder schemaValidation(DQColumnSchemaValidation schemaValidation) {
      this.schemaValidation = schemaValidation;
      return this;
    }

    /**
     * Set the dataQualityChecks.
     * Existing dataQualityChecks will be replaced.
     *
     * @param dataQualityChecks the dataQualityChecks
     * @return the DQColumn builder
     */
    public Builder dataQualityChecks(List<DQQualityCheck> dataQualityChecks) {
      this.dataQualityChecks = dataQualityChecks;
      return this;
    }
  }

  protected DQColumn() { }

  protected DQColumn(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    name = builder.name;
    physicalName = builder.physicalName;
    status = builder.status;
    schemaValidation = builder.schemaValidation;
    dataQualityChecks = builder.dataQualityChecks;
  }

  /**
   * New builder.
   *
   * @return a DQColumn builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * Logical column name as defined in the contract.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the physicalName.
   *
   * Physical column name in the data source.
   *
   * @return the physicalName
   */
  public String physicalName() {
    return physicalName;
  }

  /**
   * Gets the status.
   *
   * Overall validation status for this column.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the schemaValidation.
   *
   * Column-level schema validation result.
   *
   * @return the schemaValidation
   */
  public DQColumnSchemaValidation schemaValidation() {
    return schemaValidation;
  }

  /**
   * Gets the dataQualityChecks.
   *
   * Data quality checks defined at the column level.
   *
   * @return the dataQualityChecks
   */
  public List<DQQualityCheck> dataQualityChecks() {
    return dataQualityChecks;
  }
}

