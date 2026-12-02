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
 * Aggregated summary of schema validation and data quality results for a data contract test run.
 */
public class DQSummary extends GenericModel {

  /**
   * Overall test run status.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  protected String status;
  @SerializedName("schema_validation")
  protected DQSchemaSummary schemaValidation;
  @SerializedName("data_quality")
  protected DQQualitySummary dataQuality;

  /**
   * Builder.
   */
  public static class Builder {
    private String status;
    private DQSchemaSummary schemaValidation;
    private DQQualitySummary dataQuality;

    /**
     * Instantiates a new Builder from an existing DQSummary instance.
     *
     * @param dqSummary the instance to initialize the Builder with
     */
    private Builder(DQSummary dqSummary) {
      this.status = dqSummary.status;
      this.schemaValidation = dqSummary.schemaValidation;
      this.dataQuality = dqSummary.dataQuality;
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
     * Builds a DQSummary.
     *
     * @return the new DQSummary instance
     */
    public DQSummary build() {
      return new DQSummary(this);
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQSummary builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the schemaValidation.
     *
     * @param schemaValidation the schemaValidation
     * @return the DQSummary builder
     */
    public Builder schemaValidation(DQSchemaSummary schemaValidation) {
      this.schemaValidation = schemaValidation;
      return this;
    }

    /**
     * Set the dataQuality.
     *
     * @param dataQuality the dataQuality
     * @return the DQSummary builder
     */
    public Builder dataQuality(DQQualitySummary dataQuality) {
      this.dataQuality = dataQuality;
      return this;
    }
  }

  protected DQSummary() { }

  protected DQSummary(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    status = builder.status;
    schemaValidation = builder.schemaValidation;
    dataQuality = builder.dataQuality;
  }

  /**
   * New builder.
   *
   * @return a DQSummary builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the status.
   *
   * Overall test run status.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the schemaValidation.
   *
   * Aggregated schema validation counts for a data contract test run.
   *
   * @return the schemaValidation
   */
  public DQSchemaSummary schemaValidation() {
    return schemaValidation;
  }

  /**
   * Gets the dataQuality.
   *
   * Aggregated data quality check counts for a data contract test run.
   *
   * @return the dataQuality
   */
  public DQQualitySummary dataQuality() {
    return dataQuality;
  }
}

