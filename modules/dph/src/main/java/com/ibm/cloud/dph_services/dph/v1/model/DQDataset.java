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
 * Dataset information for data quality check.
 */
public class DQDataset extends GenericModel {

  protected String name;
  @SerializedName("asset_id")
  protected String assetId;
  protected String field;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private String assetId;
    private String field;

    /**
     * Instantiates a new Builder from an existing DQDataset instance.
     *
     * @param dqDataset the instance to initialize the Builder with
     */
    private Builder(DQDataset dqDataset) {
      this.name = dqDataset.name;
      this.assetId = dqDataset.assetId;
      this.field = dqDataset.field;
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
     */
    public Builder(String name) {
      this.name = name;
    }

    /**
     * Builds a DQDataset.
     *
     * @return the new DQDataset instance
     */
    public DQDataset build() {
      return new DQDataset(this);
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the DQDataset builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the assetId.
     *
     * @param assetId the assetId
     * @return the DQDataset builder
     */
    public Builder assetId(String assetId) {
      this.assetId = assetId;
      return this;
    }

    /**
     * Set the field.
     *
     * @param field the field
     * @return the DQDataset builder
     */
    public Builder field(String field) {
      this.field = field;
      return this;
    }
  }

  protected DQDataset() { }

  protected DQDataset(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    name = builder.name;
    assetId = builder.assetId;
    field = builder.field;
  }

  /**
   * New builder.
   *
   * @return a DQDataset builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * Name of the dataset.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the assetId.
   *
   * Unique identifier of the asset.
   *
   * @return the assetId
   */
  public String assetId() {
    return assetId;
  }

  /**
   * Gets the field.
   *
   * Field name being checked.
   *
   * @return the field
   */
  public String field() {
    return field;
  }
}

