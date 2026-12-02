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
 * Subscription response.
 */
public class SubscriptionResponse extends GenericModel {

  protected String name;
  protected String description;
  @SerializedName("data_product_version_id")
  protected String dataProductVersionId;
  @SerializedName("business_justification")
  protected String businessJustification;
  @SerializedName("item_properties")
  protected List<SubscriptionItemProperties> itemProperties;
  protected String id;
  protected String state;

  protected SubscriptionResponse() { }

  /**
   * Gets the name.
   *
   * Subscription name.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the description.
   *
   * Subscription description.
   *
   * @return the description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Gets the dataProductVersionId.
   *
   * Data product version ID.
   *
   * @return the dataProductVersionId
   */
  public String getDataProductVersionId() {
    return dataProductVersionId;
  }

  /**
   * Gets the businessJustification.
   *
   * Business justification for the subscription.
   *
   * @return the businessJustification
   */
  public String getBusinessJustification() {
    return businessJustification;
  }

  /**
   * Gets the itemProperties.
   *
   * Item properties for the subscription.
   *
   * @return the itemProperties
   */
  public List<SubscriptionItemProperties> getItemProperties() {
    return itemProperties;
  }

  /**
   * Gets the id.
   *
   * Subscription ID.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the state.
   *
   * Current state of the subscription from CAMS (e.g., draft, received, submitted, approved, rejected).
   *
   * @return the state
   */
  public String getState() {
    return state;
  }
}

