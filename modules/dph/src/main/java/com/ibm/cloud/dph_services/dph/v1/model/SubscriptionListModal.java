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
 * List of all subscriptions, sorted by their state.
 */
public class SubscriptionListModal extends GenericModel {

  @SerializedName("asset_lists")
  protected List<SubscriptionListModalItem> assetLists;
  @SerializedName("total_count")
  protected Float totalCount;
  protected String state;

  protected SubscriptionListModal() { }

  /**
   * Gets the assetLists.
   *
   * List of subscriptions of state.
   *
   * @return the assetLists
   */
  public List<SubscriptionListModalItem> getAssetLists() {
    return assetLists;
  }

  /**
   * Gets the totalCount.
   *
   * Total count of subscriptions in this state.
   *
   * @return the totalCount
   */
  public Float getTotalCount() {
    return totalCount;
  }

  /**
   * Gets the state.
   *
   * State of the subscriptions.
   *
   * @return the state
   */
  public String getState() {
    return state;
  }
}

