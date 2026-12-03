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
 * SubscriptionItemProperties.
 */
public class SubscriptionItemProperties extends GenericModel {

  @SerializedName("data_product_part_id")
  protected String dataProductPartId;
  @SerializedName("delivery_method")
  protected DeliveryMethodReference deliveryMethod;
  @SerializedName("consumer_input")
  protected SubscriptionItemPropertiesConsumerInput consumerInput;
  @SerializedName("auto_mark_delivered")
  protected String autoMarkDelivered;

  /**
   * Builder.
   */
  public static class Builder {
    private String dataProductPartId;
    private DeliveryMethodReference deliveryMethod;
    private SubscriptionItemPropertiesConsumerInput consumerInput;
    private String autoMarkDelivered;

    /**
     * Instantiates a new Builder from an existing SubscriptionItemProperties instance.
     *
     * @param subscriptionItemProperties the instance to initialize the Builder with
     */
    private Builder(SubscriptionItemProperties subscriptionItemProperties) {
      this.dataProductPartId = subscriptionItemProperties.dataProductPartId;
      this.deliveryMethod = subscriptionItemProperties.deliveryMethod;
      this.consumerInput = subscriptionItemProperties.consumerInput;
      this.autoMarkDelivered = subscriptionItemProperties.autoMarkDelivered;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param dataProductPartId the dataProductPartId
     * @param deliveryMethod the deliveryMethod
     */
    public Builder(String dataProductPartId, DeliveryMethodReference deliveryMethod) {
      this.dataProductPartId = dataProductPartId;
      this.deliveryMethod = deliveryMethod;
    }

    /**
     * Builds a SubscriptionItemProperties.
     *
     * @return the new SubscriptionItemProperties instance
     */
    public SubscriptionItemProperties build() {
      return new SubscriptionItemProperties(this);
    }

    /**
     * Set the dataProductPartId.
     *
     * @param dataProductPartId the dataProductPartId
     * @return the SubscriptionItemProperties builder
     */
    public Builder dataProductPartId(String dataProductPartId) {
      this.dataProductPartId = dataProductPartId;
      return this;
    }

    /**
     * Set the deliveryMethod.
     *
     * @param deliveryMethod the deliveryMethod
     * @return the SubscriptionItemProperties builder
     */
    public Builder deliveryMethod(DeliveryMethodReference deliveryMethod) {
      this.deliveryMethod = deliveryMethod;
      return this;
    }

    /**
     * Set the consumerInput.
     *
     * @param consumerInput the consumerInput
     * @return the SubscriptionItemProperties builder
     */
    public Builder consumerInput(SubscriptionItemPropertiesConsumerInput consumerInput) {
      this.consumerInput = consumerInput;
      return this;
    }

    /**
     * Set the autoMarkDelivered.
     *
     * @param autoMarkDelivered the autoMarkDelivered
     * @return the SubscriptionItemProperties builder
     */
    public Builder autoMarkDelivered(String autoMarkDelivered) {
      this.autoMarkDelivered = autoMarkDelivered;
      return this;
    }
  }

  protected SubscriptionItemProperties() { }

  protected SubscriptionItemProperties(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.dataProductPartId,
      "dataProductPartId cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.deliveryMethod,
      "deliveryMethod cannot be null");
    dataProductPartId = builder.dataProductPartId;
    deliveryMethod = builder.deliveryMethod;
    consumerInput = builder.consumerInput;
    autoMarkDelivered = builder.autoMarkDelivered;
  }

  /**
   * New builder.
   *
   * @return a SubscriptionItemProperties builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the dataProductPartId.
   *
   * The data product part for which this set of properties applies.
   *
   * @return the dataProductPartId
   */
  public String dataProductPartId() {
    return dataProductPartId;
  }

  /**
   * Gets the deliveryMethod.
   *
   * Reference to a delivery method. Provide either id or resource_key to identify the delivery method.
   *
   * @return the deliveryMethod
   */
  public DeliveryMethodReference deliveryMethod() {
    return deliveryMethod;
  }

  /**
   * Gets the consumerInput.
   *
   * Consumer input properties for subscription.
   *
   * @return the consumerInput
   */
  public SubscriptionItemPropertiesConsumerInput consumerInput() {
    return consumerInput;
  }

  /**
   * Gets the autoMarkDelivered.
   *
   * Indicate a delivery is a real no-op delivery. Only supported for external delivery methods.
   *
   * @return the autoMarkDelivered
   */
  public String autoMarkDelivered() {
    return autoMarkDelivered;
  }
}

