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
 * Represents a subscription associated with an asset list (subscriberId, deliveryMethodAssetIds, subscriptionId).
 */
public class Subscription extends GenericModel {

  @SerializedName("subscriber_id")
  protected String subscriberId;
  @SerializedName("delivery_methods")
  protected List<String> deliveryMethods;
  @SerializedName("subscription_id")
  protected String subscriptionId;
  @SerializedName("creation_time")
  protected Date creationTime;
  protected String state;

  protected Subscription() { }

  /**
   * Gets the subscriberId.
   *
   * The ID of the subscriber.
   *
   * @return the subscriberId
   */
  public String getSubscriberId() {
    return subscriberId;
  }

  /**
   * Gets the deliveryMethods.
   *
   * List of delivery method asset IDs associated with this subscription.
   *
   * @return the deliveryMethods
   */
  public List<String> getDeliveryMethods() {
    return deliveryMethods;
  }

  /**
   * Gets the subscriptionId.
   *
   * The unique identifier of the subscription.
   *
   * @return the subscriptionId
   */
  public String getSubscriptionId() {
    return subscriptionId;
  }

  /**
   * Gets the creationTime.
   *
   * The date and time when the subscription was created.
   *
   * @return the creationTime
   */
  public Date getCreationTime() {
    return creationTime;
  }

  /**
   * Gets the state.
   *
   * The current state of the subscription.
   *
   * @return the state
   */
  public String getState() {
    return state;
  }
}

