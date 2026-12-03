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
 * Asset-level schema validation result.
 */
public class DQAssetSchemaValidation extends GenericModel {

  /**
   * Overall schema validation status for this asset.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  protected String status;
  protected Boolean exists;
  @SerializedName("physical_type")
  protected DQPhysicalType physicalType;
  @SerializedName("columns_summary")
  protected DQColumnsSummary columnsSummary;
  @SerializedName("missing_columns")
  protected List<String> missingColumns;
  @SerializedName("unexpected_columns")
  protected List<String> unexpectedColumns;

  /**
   * Builder.
   */
  public static class Builder {
    private String status;
    private Boolean exists;
    private DQPhysicalType physicalType;
    private DQColumnsSummary columnsSummary;
    private List<String> missingColumns;
    private List<String> unexpectedColumns;

    /**
     * Instantiates a new Builder from an existing DQAssetSchemaValidation instance.
     *
     * @param dqAssetSchemaValidation the instance to initialize the Builder with
     */
    private Builder(DQAssetSchemaValidation dqAssetSchemaValidation) {
      this.status = dqAssetSchemaValidation.status;
      this.exists = dqAssetSchemaValidation.exists;
      this.physicalType = dqAssetSchemaValidation.physicalType;
      this.columnsSummary = dqAssetSchemaValidation.columnsSummary;
      this.missingColumns = dqAssetSchemaValidation.missingColumns;
      this.unexpectedColumns = dqAssetSchemaValidation.unexpectedColumns;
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
     * Builds a DQAssetSchemaValidation.
     *
     * @return the new DQAssetSchemaValidation instance
     */
    public DQAssetSchemaValidation build() {
      return new DQAssetSchemaValidation(this);
    }

    /**
     * Adds a new element to missingColumns.
     *
     * @param missingColumns the new element to be added
     * @return the DQAssetSchemaValidation builder
     */
    public Builder addMissingColumns(String missingColumns) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(missingColumns,
        "missingColumns cannot be null");
      if (this.missingColumns == null) {
        this.missingColumns = new ArrayList<String>();
      }
      this.missingColumns.add(missingColumns);
      return this;
    }

    /**
     * Adds a new element to unexpectedColumns.
     *
     * @param unexpectedColumns the new element to be added
     * @return the DQAssetSchemaValidation builder
     */
    public Builder addUnexpectedColumns(String unexpectedColumns) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(unexpectedColumns,
        "unexpectedColumns cannot be null");
      if (this.unexpectedColumns == null) {
        this.unexpectedColumns = new ArrayList<String>();
      }
      this.unexpectedColumns.add(unexpectedColumns);
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQAssetSchemaValidation builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the exists.
     *
     * @param exists the exists
     * @return the DQAssetSchemaValidation builder
     */
    public Builder exists(Boolean exists) {
      this.exists = exists;
      return this;
    }

    /**
     * Set the physicalType.
     *
     * @param physicalType the physicalType
     * @return the DQAssetSchemaValidation builder
     */
    public Builder physicalType(DQPhysicalType physicalType) {
      this.physicalType = physicalType;
      return this;
    }

    /**
     * Set the columnsSummary.
     *
     * @param columnsSummary the columnsSummary
     * @return the DQAssetSchemaValidation builder
     */
    public Builder columnsSummary(DQColumnsSummary columnsSummary) {
      this.columnsSummary = columnsSummary;
      return this;
    }

    /**
     * Set the missingColumns.
     * Existing missingColumns will be replaced.
     *
     * @param missingColumns the missingColumns
     * @return the DQAssetSchemaValidation builder
     */
    public Builder missingColumns(List<String> missingColumns) {
      this.missingColumns = missingColumns;
      return this;
    }

    /**
     * Set the unexpectedColumns.
     * Existing unexpectedColumns will be replaced.
     *
     * @param unexpectedColumns the unexpectedColumns
     * @return the DQAssetSchemaValidation builder
     */
    public Builder unexpectedColumns(List<String> unexpectedColumns) {
      this.unexpectedColumns = unexpectedColumns;
      return this;
    }
  }

  protected DQAssetSchemaValidation() { }

  protected DQAssetSchemaValidation(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    status = builder.status;
    exists = builder.exists;
    physicalType = builder.physicalType;
    columnsSummary = builder.columnsSummary;
    missingColumns = builder.missingColumns;
    unexpectedColumns = builder.unexpectedColumns;
  }

  /**
   * New builder.
   *
   * @return a DQAssetSchemaValidation builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the status.
   *
   * Overall schema validation status for this asset.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the exists.
   *
   * Whether the asset was found in the data source.
   *
   * @return the exists
   */
  public Boolean exists() {
    return exists;
  }

  /**
   * Gets the physicalType.
   *
   * Physical container type validation result for an asset.
   *
   * @return the physicalType
   */
  public DQPhysicalType physicalType() {
    return physicalType;
  }

  /**
   * Gets the columnsSummary.
   *
   * Aggregated column counts for an asset-level schema validation.
   *
   * @return the columnsSummary
   */
  public DQColumnsSummary columnsSummary() {
    return columnsSummary;
  }

  /**
   * Gets the missingColumns.
   *
   * Columns defined in the contract but not found in the data source.
   *
   * @return the missingColumns
   */
  public List<String> missingColumns() {
    return missingColumns;
  }

  /**
   * Gets the unexpectedColumns.
   *
   * Columns present in the data source but not declared in the contract.
   *
   * @return the unexpectedColumns
   */
  public List<String> unexpectedColumns() {
    return unexpectedColumns;
  }
}

