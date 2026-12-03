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
 * Reference to a delivery method. Provide either id or resource_key to identify the delivery method.
 */
public class DeliveryMethodReference extends GenericModel {

  protected String id;
  @SerializedName("resource_key")
  protected String resourceKey;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String resourceKey;

    /**
     * Instantiates a new Builder from an existing DeliveryMethodReference instance.
     *
     * @param deliveryMethodReference the instance to initialize the Builder with
     */
    private Builder(DeliveryMethodReference deliveryMethodReference) {
      this.id = deliveryMethodReference.id;
      this.resourceKey = deliveryMethodReference.resourceKey;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DeliveryMethodReference.
     *
     * @return the new DeliveryMethodReference instance
     */
    public DeliveryMethodReference build() {
      return new DeliveryMethodReference(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DeliveryMethodReference builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the resourceKey.
     *
     * @param resourceKey the resourceKey
     * @return the DeliveryMethodReference builder
     */
    public Builder resourceKey(String resourceKey) {
      this.resourceKey = resourceKey;
      return this;
    }
  }

  protected DeliveryMethodReference() { }

  protected DeliveryMethodReference(Builder builder) {
    id = builder.id;
    resourceKey = builder.resourceKey;
  }

  /**
   * New builder.
   *
   * @return a DeliveryMethodReference builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * The ID of the delivery method asset.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the resourceKey.
   *
   * The resource key of the delivery method.
   *
   * @return the resourceKey
   */
  public String resourceKey() {
    return resourceKey;
  }
}

