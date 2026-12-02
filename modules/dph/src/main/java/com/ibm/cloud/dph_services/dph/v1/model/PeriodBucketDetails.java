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

import java.util.Date;
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The model for time instance in the aggregation range.
 */
public class PeriodBucketDetails extends GenericModel {

  @SerializedName("start_date")
  protected Date startDate;
  @SerializedName("end_date")
  protected Date endDate;
  @SerializedName("total_count")
  protected Long totalCount;
  protected List<Subscription> subscriptions;

  protected PeriodBucketDetails() { }

  /**
   * Gets the startDate.
   *
   * RFC 3339 timestamp for the start date of the aggregation range.
   *
   * @return the startDate
   */
  public Date getStartDate() {
    return startDate;
  }

  /**
   * Gets the endDate.
   *
   * RFC 3339 timestamp for the end date of the aggregation range.
   *
   * @return the endDate
   */
  public Date getEndDate() {
    return endDate;
  }

  /**
   * Gets the totalCount.
   *
   * The total count of the aggregation object.
   *
   * @return the totalCount
   */
  public Long getTotalCount() {
    return totalCount;
  }

  /**
   * Gets the subscriptions.
   *
   * List of subscriptions within this time period.
   *
   * @return the subscriptions
   */
  public List<Subscription> getSubscriptions() {
    return subscriptions;
  }
}

