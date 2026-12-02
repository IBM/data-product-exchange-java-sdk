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
 * Uniqueness constraint validation result for a column.
 */
public class DQColumnUnique extends GenericModel {

  /**
   * Validation status of the uniqueness check.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  @SerializedName("expected_unique")
  protected Boolean expectedUnique;
  @SerializedName("duplicate_count")
  protected Long duplicateCount;
  protected String status;

  /**
   * Builder.
   */
  public static class Builder {
    private Boolean expectedUnique;
    private Long duplicateCount;
    private String status;

    /**
     * Instantiates a new Builder from an existing DQColumnUnique instance.
     *
     * @param dqColumnUnique the instance to initialize the Builder with
     */
    private Builder(DQColumnUnique dqColumnUnique) {
      this.expectedUnique = dqColumnUnique.expectedUnique;
      this.duplicateCount = dqColumnUnique.duplicateCount;
      this.status = dqColumnUnique.status;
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
     * Builds a DQColumnUnique.
     *
     * @return the new DQColumnUnique instance
     */
    public DQColumnUnique build() {
      return new DQColumnUnique(this);
    }

    /**
     * Set the expectedUnique.
     *
     * @param expectedUnique the expectedUnique
     * @return the DQColumnUnique builder
     */
    public Builder expectedUnique(Boolean expectedUnique) {
      this.expectedUnique = expectedUnique;
      return this;
    }

    /**
     * Set the duplicateCount.
     *
     * @param duplicateCount the duplicateCount
     * @return the DQColumnUnique builder
     */
    public Builder duplicateCount(long duplicateCount) {
      this.duplicateCount = duplicateCount;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQColumnUnique builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }
  }

  protected DQColumnUnique() { }

  protected DQColumnUnique(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    expectedUnique = builder.expectedUnique;
    duplicateCount = builder.duplicateCount;
    status = builder.status;
  }

  /**
   * New builder.
   *
   * @return a DQColumnUnique builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the expectedUnique.
   *
   * Whether the contract declares this column as unique.
   *
   * @return the expectedUnique
   */
  public Boolean expectedUnique() {
    return expectedUnique;
  }

  /**
   * Gets the duplicateCount.
   *
   * Number of duplicate values found in the column.
   *
   * @return the duplicateCount
   */
  public Long duplicateCount() {
    return duplicateCount;
  }

  /**
   * Gets the status.
   *
   * Validation status of the uniqueness check.
   *
   * @return the status
   */
  public String status() {
    return status;
  }
}

