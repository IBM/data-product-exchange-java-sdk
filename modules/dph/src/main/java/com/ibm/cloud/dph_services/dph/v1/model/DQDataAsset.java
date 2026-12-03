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
 * Data asset with schema validation and quality check results.
 */
public class DQDataAsset extends GenericModel {

  /**
   * Overall evaluation status for this asset.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
    /** error. */
    String ERROR = "error";
  }

  protected String id;
  protected String name;
  @SerializedName("physical_name")
  protected String physicalName;
  protected String status;
  @SerializedName("schema_validation")
  protected DQAssetSchemaValidation schemaValidation;
  protected List<DQColumn> columns;
  @SerializedName("data_quality_checks")
  protected List<DQQualityCheck> dataQualityChecks;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String name;
    private String physicalName;
    private String status;
    private DQAssetSchemaValidation schemaValidation;
    private List<DQColumn> columns;
    private List<DQQualityCheck> dataQualityChecks;

    /**
     * Instantiates a new Builder from an existing DQDataAsset instance.
     *
     * @param dqDataAsset the instance to initialize the Builder with
     */
    private Builder(DQDataAsset dqDataAsset) {
      this.id = dqDataAsset.id;
      this.name = dqDataAsset.name;
      this.physicalName = dqDataAsset.physicalName;
      this.status = dqDataAsset.status;
      this.schemaValidation = dqDataAsset.schemaValidation;
      this.columns = dqDataAsset.columns;
      this.dataQualityChecks = dqDataAsset.dataQualityChecks;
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
     * Builds a DQDataAsset.
     *
     * @return the new DQDataAsset instance
     */
    public DQDataAsset build() {
      return new DQDataAsset(this);
    }

    /**
     * Adds a new element to columns.
     *
     * @param columns the new element to be added
     * @return the DQDataAsset builder
     */
    public Builder addColumns(DQColumn columns) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(columns,
        "columns cannot be null");
      if (this.columns == null) {
        this.columns = new ArrayList<DQColumn>();
      }
      this.columns.add(columns);
      return this;
    }

    /**
     * Adds a new element to dataQualityChecks.
     *
     * @param dataQualityChecks the new element to be added
     * @return the DQDataAsset builder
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
     * Set the id.
     *
     * @param id the id
     * @return the DQDataAsset builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the DQDataAsset builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the physicalName.
     *
     * @param physicalName the physicalName
     * @return the DQDataAsset builder
     */
    public Builder physicalName(String physicalName) {
      this.physicalName = physicalName;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQDataAsset builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the schemaValidation.
     *
     * @param schemaValidation the schemaValidation
     * @return the DQDataAsset builder
     */
    public Builder schemaValidation(DQAssetSchemaValidation schemaValidation) {
      this.schemaValidation = schemaValidation;
      return this;
    }

    /**
     * Set the columns.
     * Existing columns will be replaced.
     *
     * @param columns the columns
     * @return the DQDataAsset builder
     */
    public Builder columns(List<DQColumn> columns) {
      this.columns = columns;
      return this;
    }

    /**
     * Set the dataQualityChecks.
     * Existing dataQualityChecks will be replaced.
     *
     * @param dataQualityChecks the dataQualityChecks
     * @return the DQDataAsset builder
     */
    public Builder dataQualityChecks(List<DQQualityCheck> dataQualityChecks) {
      this.dataQualityChecks = dataQualityChecks;
      return this;
    }
  }

  protected DQDataAsset() { }

  protected DQDataAsset(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    id = builder.id;
    name = builder.name;
    physicalName = builder.physicalName;
    status = builder.status;
    schemaValidation = builder.schemaValidation;
    columns = builder.columns;
    dataQualityChecks = builder.dataQualityChecks;
  }

  /**
   * New builder.
   *
   * @return a DQDataAsset builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * CAMs data asset identifier.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the name.
   *
   * Logical name of the asset as defined in the contract.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the physicalName.
   *
   * Physical table/view/topic name in the data source.
   *
   * @return the physicalName
   */
  public String physicalName() {
    return physicalName;
  }

  /**
   * Gets the status.
   *
   * Overall evaluation status for this asset.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the schemaValidation.
   *
   * Asset-level schema validation result.
   *
   * @return the schemaValidation
   */
  public DQAssetSchemaValidation schemaValidation() {
    return schemaValidation;
  }

  /**
   * Gets the columns.
   *
   * Column-level validation and quality check results.
   *
   * @return the columns
   */
  public List<DQColumn> columns() {
    return columns;
  }

  /**
   * Gets the dataQualityChecks.
   *
   * Data quality checks defined at the asset/table level.
   *
   * @return the dataQualityChecks
   */
  public List<DQQualityCheck> dataQualityChecks() {
    return dataQualityChecks;
  }
}

