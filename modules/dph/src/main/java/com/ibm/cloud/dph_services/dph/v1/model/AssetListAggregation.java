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

import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The Asset list aggregation API response model for retrieval.
 */
public class AssetListAggregation extends GenericModel {

  @SerializedName("group_by")
  protected AssetListAggregationGroup groupBy;
  protected String resolution;
  protected String from;
  protected String to;
  protected List<PeriodBucketDetails> periods;

  protected AssetListAggregation() { }

  /**
   * Gets the groupBy.
   *
   * The model for Asset list aggregation object details.
   *
   * @return the groupBy
   */
  public AssetListAggregationGroup getGroupBy() {
    return groupBy;
  }

  /**
   * Gets the resolution.
   *
   * The aggregation 'bucket' size.
   *
   * @return the resolution
   */
  public String getResolution() {
    return resolution;
  }

  /**
   * Gets the from.
   *
   * The time instance when the aggregation period starts.
   *
   * @return the from
   */
  public String getFrom() {
    return from;
  }

  /**
   * Gets the to.
   *
   * The time instance when the aggregation period ends.
   *
   * @return the to
   */
  public String getTo() {
    return to;
  }

  /**
   * Gets the periods.
   *
   * List of objects with the time instance in the range and also the total_count of this aggregation.
   *
   * @return the periods
   */
  public List<PeriodBucketDetails> getPeriods() {
    return periods;
  }
}

