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
 * Aggregated column counts for an asset-level schema validation.
 */
public class DQColumnsSummary extends GenericModel {

  @SerializedName("expected_count")
  protected Long expectedCount;
  @SerializedName("actual_count")
  protected Long actualCount;
  @SerializedName("matched_count")
  protected Long matchedCount;
  @SerializedName("missing_count")
  protected Long missingCount;
  @SerializedName("unexpected_count")
  protected Long unexpectedCount;

  /**
   * Builder.
   */
  public static class Builder {
    private Long expectedCount;
    private Long actualCount;
    private Long matchedCount;
    private Long missingCount;
    private Long unexpectedCount;

    /**
     * Instantiates a new Builder from an existing DQColumnsSummary instance.
     *
     * @param dqColumnsSummary the instance to initialize the Builder with
     */
    private Builder(DQColumnsSummary dqColumnsSummary) {
      this.expectedCount = dqColumnsSummary.expectedCount;
      this.actualCount = dqColumnsSummary.actualCount;
      this.matchedCount = dqColumnsSummary.matchedCount;
      this.missingCount = dqColumnsSummary.missingCount;
      this.unexpectedCount = dqColumnsSummary.unexpectedCount;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DQColumnsSummary.
     *
     * @return the new DQColumnsSummary instance
     */
    public DQColumnsSummary build() {
      return new DQColumnsSummary(this);
    }

    /**
     * Set the expectedCount.
     *
     * @param expectedCount the expectedCount
     * @return the DQColumnsSummary builder
     */
    public Builder expectedCount(long expectedCount) {
      this.expectedCount = expectedCount;
      return this;
    }

    /**
     * Set the actualCount.
     *
     * @param actualCount the actualCount
     * @return the DQColumnsSummary builder
     */
    public Builder actualCount(long actualCount) {
      this.actualCount = actualCount;
      return this;
    }

    /**
     * Set the matchedCount.
     *
     * @param matchedCount the matchedCount
     * @return the DQColumnsSummary builder
     */
    public Builder matchedCount(long matchedCount) {
      this.matchedCount = matchedCount;
      return this;
    }

    /**
     * Set the missingCount.
     *
     * @param missingCount the missingCount
     * @return the DQColumnsSummary builder
     */
    public Builder missingCount(long missingCount) {
      this.missingCount = missingCount;
      return this;
    }

    /**
     * Set the unexpectedCount.
     *
     * @param unexpectedCount the unexpectedCount
     * @return the DQColumnsSummary builder
     */
    public Builder unexpectedCount(long unexpectedCount) {
      this.unexpectedCount = unexpectedCount;
      return this;
    }
  }

  protected DQColumnsSummary() { }

  protected DQColumnsSummary(Builder builder) {
    expectedCount = builder.expectedCount;
    actualCount = builder.actualCount;
    matchedCount = builder.matchedCount;
    missingCount = builder.missingCount;
    unexpectedCount = builder.unexpectedCount;
  }

  /**
   * New builder.
   *
   * @return a DQColumnsSummary builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the expectedCount.
   *
   * Number of columns expected per the contract.
   *
   * @return the expectedCount
   */
  public Long expectedCount() {
    return expectedCount;
  }

  /**
   * Gets the actualCount.
   *
   * Actual number of columns found in the data source.
   *
   * @return the actualCount
   */
  public Long actualCount() {
    return actualCount;
  }

  /**
   * Gets the matchedCount.
   *
   * Number of columns that matched contract expectations.
   *
   * @return the matchedCount
   */
  public Long matchedCount() {
    return matchedCount;
  }

  /**
   * Gets the missingCount.
   *
   * Number of columns defined in the contract but absent in the source.
   *
   * @return the missingCount
   */
  public Long missingCount() {
    return missingCount;
  }

  /**
   * Gets the unexpectedCount.
   *
   * Number of columns present in the source but not in the contract.
   *
   * @return the unexpectedCount
   */
  public Long unexpectedCount() {
    return unexpectedCount;
  }
}

