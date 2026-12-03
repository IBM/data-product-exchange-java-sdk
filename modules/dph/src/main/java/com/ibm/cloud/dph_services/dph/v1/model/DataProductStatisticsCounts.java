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
 * Aggregated data product counts grouped by state.
 */
public class DataProductStatisticsCounts extends GenericModel {

  @SerializedName("total_count_draft")
  protected Long totalCountDraft;
  @SerializedName("total_count_available")
  protected Long totalCountAvailable;
  @SerializedName("total_count_retired")
  protected Long totalCountRetired;

  protected DataProductStatisticsCounts() { }

  /**
   * Gets the totalCountDraft.
   *
   * Total number of data products in draft state.
   *
   * @return the totalCountDraft
   */
  public Long getTotalCountDraft() {
    return totalCountDraft;
  }

  /**
   * Gets the totalCountAvailable.
   *
   * Total number of data products in available state.
   *
   * @return the totalCountAvailable
   */
  public Long getTotalCountAvailable() {
    return totalCountAvailable;
  }

  /**
   * Gets the totalCountRetired.
   *
   * Total number of data products in retired state.
   *
   * @return the totalCountRetired
   */
  public Long getTotalCountRetired() {
    return totalCountRetired;
  }
}

