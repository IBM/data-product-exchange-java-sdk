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
 * Aggregated schema validation counts for a data contract test run.
 */
public class DQSchemaSummary extends GenericModel {

  /**
   * Overall schema validation status.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  protected String status;
  @SerializedName("total_assets")
  protected Long totalAssets;
  @SerializedName("passed_assets")
  protected Long passedAssets;
  @SerializedName("failed_assets")
  protected Long failedAssets;
  @SerializedName("missing_assets_count")
  protected Long missingAssetsCount;
  @SerializedName("total_columns")
  protected Long totalColumns;
  @SerializedName("passed_columns")
  protected Long passedColumns;
  @SerializedName("failed_columns")
  protected Long failedColumns;
  @SerializedName("missing_columns_count")
  protected Long missingColumnsCount;
  @SerializedName("type_mismatch_count")
  protected Long typeMismatchCount;
  @SerializedName("unexpected_columns_count")
  protected Long unexpectedColumnsCount;

  /**
   * Builder.
   */
  public static class Builder {
    private String status;
    private Long totalAssets;
    private Long passedAssets;
    private Long failedAssets;
    private Long missingAssetsCount;
    private Long totalColumns;
    private Long passedColumns;
    private Long failedColumns;
    private Long missingColumnsCount;
    private Long typeMismatchCount;
    private Long unexpectedColumnsCount;

    /**
     * Instantiates a new Builder from an existing DQSchemaSummary instance.
     *
     * @param dqSchemaSummary the instance to initialize the Builder with
     */
    private Builder(DQSchemaSummary dqSchemaSummary) {
      this.status = dqSchemaSummary.status;
      this.totalAssets = dqSchemaSummary.totalAssets;
      this.passedAssets = dqSchemaSummary.passedAssets;
      this.failedAssets = dqSchemaSummary.failedAssets;
      this.missingAssetsCount = dqSchemaSummary.missingAssetsCount;
      this.totalColumns = dqSchemaSummary.totalColumns;
      this.passedColumns = dqSchemaSummary.passedColumns;
      this.failedColumns = dqSchemaSummary.failedColumns;
      this.missingColumnsCount = dqSchemaSummary.missingColumnsCount;
      this.typeMismatchCount = dqSchemaSummary.typeMismatchCount;
      this.unexpectedColumnsCount = dqSchemaSummary.unexpectedColumnsCount;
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
     * Builds a DQSchemaSummary.
     *
     * @return the new DQSchemaSummary instance
     */
    public DQSchemaSummary build() {
      return new DQSchemaSummary(this);
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQSchemaSummary builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the totalAssets.
     *
     * @param totalAssets the totalAssets
     * @return the DQSchemaSummary builder
     */
    public Builder totalAssets(long totalAssets) {
      this.totalAssets = totalAssets;
      return this;
    }

    /**
     * Set the passedAssets.
     *
     * @param passedAssets the passedAssets
     * @return the DQSchemaSummary builder
     */
    public Builder passedAssets(long passedAssets) {
      this.passedAssets = passedAssets;
      return this;
    }

    /**
     * Set the failedAssets.
     *
     * @param failedAssets the failedAssets
     * @return the DQSchemaSummary builder
     */
    public Builder failedAssets(long failedAssets) {
      this.failedAssets = failedAssets;
      return this;
    }

    /**
     * Set the missingAssetsCount.
     *
     * @param missingAssetsCount the missingAssetsCount
     * @return the DQSchemaSummary builder
     */
    public Builder missingAssetsCount(long missingAssetsCount) {
      this.missingAssetsCount = missingAssetsCount;
      return this;
    }

    /**
     * Set the totalColumns.
     *
     * @param totalColumns the totalColumns
     * @return the DQSchemaSummary builder
     */
    public Builder totalColumns(long totalColumns) {
      this.totalColumns = totalColumns;
      return this;
    }

    /**
     * Set the passedColumns.
     *
     * @param passedColumns the passedColumns
     * @return the DQSchemaSummary builder
     */
    public Builder passedColumns(long passedColumns) {
      this.passedColumns = passedColumns;
      return this;
    }

    /**
     * Set the failedColumns.
     *
     * @param failedColumns the failedColumns
     * @return the DQSchemaSummary builder
     */
    public Builder failedColumns(long failedColumns) {
      this.failedColumns = failedColumns;
      return this;
    }

    /**
     * Set the missingColumnsCount.
     *
     * @param missingColumnsCount the missingColumnsCount
     * @return the DQSchemaSummary builder
     */
    public Builder missingColumnsCount(long missingColumnsCount) {
      this.missingColumnsCount = missingColumnsCount;
      return this;
    }

    /**
     * Set the typeMismatchCount.
     *
     * @param typeMismatchCount the typeMismatchCount
     * @return the DQSchemaSummary builder
     */
    public Builder typeMismatchCount(long typeMismatchCount) {
      this.typeMismatchCount = typeMismatchCount;
      return this;
    }

    /**
     * Set the unexpectedColumnsCount.
     *
     * @param unexpectedColumnsCount the unexpectedColumnsCount
     * @return the DQSchemaSummary builder
     */
    public Builder unexpectedColumnsCount(long unexpectedColumnsCount) {
      this.unexpectedColumnsCount = unexpectedColumnsCount;
      return this;
    }
  }

  protected DQSchemaSummary() { }

  protected DQSchemaSummary(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    status = builder.status;
    totalAssets = builder.totalAssets;
    passedAssets = builder.passedAssets;
    failedAssets = builder.failedAssets;
    missingAssetsCount = builder.missingAssetsCount;
    totalColumns = builder.totalColumns;
    passedColumns = builder.passedColumns;
    failedColumns = builder.failedColumns;
    missingColumnsCount = builder.missingColumnsCount;
    typeMismatchCount = builder.typeMismatchCount;
    unexpectedColumnsCount = builder.unexpectedColumnsCount;
  }

  /**
   * New builder.
   *
   * @return a DQSchemaSummary builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the status.
   *
   * Overall schema validation status.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the totalAssets.
   *
   * Total number of assets evaluated.
   *
   * @return the totalAssets
   */
  public Long totalAssets() {
    return totalAssets;
  }

  /**
   * Gets the passedAssets.
   *
   * Number of assets that passed schema validation.
   *
   * @return the passedAssets
   */
  public Long passedAssets() {
    return passedAssets;
  }

  /**
   * Gets the failedAssets.
   *
   * Number of assets that failed schema validation.
   *
   * @return the failedAssets
   */
  public Long failedAssets() {
    return failedAssets;
  }

  /**
   * Gets the missingAssetsCount.
   *
   * Number of assets defined in the contract but not found in the data source.
   *
   * @return the missingAssetsCount
   */
  public Long missingAssetsCount() {
    return missingAssetsCount;
  }

  /**
   * Gets the totalColumns.
   *
   * Total number of columns evaluated across all assets.
   *
   * @return the totalColumns
   */
  public Long totalColumns() {
    return totalColumns;
  }

  /**
   * Gets the passedColumns.
   *
   * Number of columns that passed schema validation.
   *
   * @return the passedColumns
   */
  public Long passedColumns() {
    return passedColumns;
  }

  /**
   * Gets the failedColumns.
   *
   * Number of columns that failed schema validation.
   *
   * @return the failedColumns
   */
  public Long failedColumns() {
    return failedColumns;
  }

  /**
   * Gets the missingColumnsCount.
   *
   * Number of columns defined in the contract but not found in the data source.
   *
   * @return the missingColumnsCount
   */
  public Long missingColumnsCount() {
    return missingColumnsCount;
  }

  /**
   * Gets the typeMismatchCount.
   *
   * Number of columns with a data type mismatch.
   *
   * @return the typeMismatchCount
   */
  public Long typeMismatchCount() {
    return typeMismatchCount;
  }

  /**
   * Gets the unexpectedColumnsCount.
   *
   * Number of columns found in the data source but not declared in the contract.
   *
   * @return the unexpectedColumnsCount
   */
  public Long unexpectedColumnsCount() {
    return unexpectedColumnsCount;
  }
}

