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
 * Column-level schema validation result.
 */
public class DQColumnSchemaValidation extends GenericModel {

  /**
   * Overall schema validation status for this column.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  protected String status;
  protected Boolean exists;
  protected DQColumnType type;
  protected DQColumnRequired required;
  @SerializedName("primary_key")
  protected DQColumnPrimaryKey primaryKey;
  protected DQColumnUnique unique;

  /**
   * Builder.
   */
  public static class Builder {
    private String status;
    private Boolean exists;
    private DQColumnType type;
    private DQColumnRequired required;
    private DQColumnPrimaryKey primaryKey;
    private DQColumnUnique unique;

    /**
     * Instantiates a new Builder from an existing DQColumnSchemaValidation instance.
     *
     * @param dqColumnSchemaValidation the instance to initialize the Builder with
     */
    private Builder(DQColumnSchemaValidation dqColumnSchemaValidation) {
      this.status = dqColumnSchemaValidation.status;
      this.exists = dqColumnSchemaValidation.exists;
      this.type = dqColumnSchemaValidation.type;
      this.required = dqColumnSchemaValidation.required;
      this.primaryKey = dqColumnSchemaValidation.primaryKey;
      this.unique = dqColumnSchemaValidation.unique;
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
     * Builds a DQColumnSchemaValidation.
     *
     * @return the new DQColumnSchemaValidation instance
     */
    public DQColumnSchemaValidation build() {
      return new DQColumnSchemaValidation(this);
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQColumnSchemaValidation builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the exists.
     *
     * @param exists the exists
     * @return the DQColumnSchemaValidation builder
     */
    public Builder exists(Boolean exists) {
      this.exists = exists;
      return this;
    }

    /**
     * Set the type.
     *
     * @param type the type
     * @return the DQColumnSchemaValidation builder
     */
    public Builder type(DQColumnType type) {
      this.type = type;
      return this;
    }

    /**
     * Set the required.
     *
     * @param required the required
     * @return the DQColumnSchemaValidation builder
     */
    public Builder required(DQColumnRequired required) {
      this.required = required;
      return this;
    }

    /**
     * Set the primaryKey.
     *
     * @param primaryKey the primaryKey
     * @return the DQColumnSchemaValidation builder
     */
    public Builder primaryKey(DQColumnPrimaryKey primaryKey) {
      this.primaryKey = primaryKey;
      return this;
    }

    /**
     * Set the unique.
     *
     * @param unique the unique
     * @return the DQColumnSchemaValidation builder
     */
    public Builder unique(DQColumnUnique unique) {
      this.unique = unique;
      return this;
    }
  }

  protected DQColumnSchemaValidation() { }

  protected DQColumnSchemaValidation(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    status = builder.status;
    exists = builder.exists;
    type = builder.type;
    required = builder.required;
    primaryKey = builder.primaryKey;
    unique = builder.unique;
  }

  /**
   * New builder.
   *
   * @return a DQColumnSchemaValidation builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the status.
   *
   * Overall schema validation status for this column.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the exists.
   *
   * Whether the column was found in the data source.
   *
   * @return the exists
   */
  public Boolean exists() {
    return exists;
  }

  /**
   * Gets the type.
   *
   * Data type validation result for a column.
   *
   * @return the type
   */
  public DQColumnType type() {
    return type;
  }

  /**
   * Gets the required.
   *
   * Nullability constraint validation result for a column.
   *
   * @return the required
   */
  public DQColumnRequired required() {
    return required;
  }

  /**
   * Gets the primaryKey.
   *
   * Primary key constraint validation result for a column.
   *
   * @return the primaryKey
   */
  public DQColumnPrimaryKey primaryKey() {
    return primaryKey;
  }

  /**
   * Gets the unique.
   *
   * Uniqueness constraint validation result for a column.
   *
   * @return the unique
   */
  public DQColumnUnique unique() {
    return unique;
  }
}

