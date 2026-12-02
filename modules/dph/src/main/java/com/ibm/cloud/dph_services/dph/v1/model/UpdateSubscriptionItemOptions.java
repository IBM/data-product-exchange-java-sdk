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

import java.util.ArrayList;
import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateSubscriptionItem options.
 */
public class UpdateSubscriptionItemOptions extends GenericModel {

  protected String subscriptionId;
  protected String itemId;
  protected List<JsonPatchOperation> jsonPatchOperation;

  /**
   * Builder.
   */
  public static class Builder {
    private String subscriptionId;
    private String itemId;
    private List<JsonPatchOperation> jsonPatchOperation;

    /**
     * Instantiates a new Builder from an existing UpdateSubscriptionItemOptions instance.
     *
     * @param updateSubscriptionItemOptions the instance to initialize the Builder with
     */
    private Builder(UpdateSubscriptionItemOptions updateSubscriptionItemOptions) {
      this.subscriptionId = updateSubscriptionItemOptions.subscriptionId;
      this.itemId = updateSubscriptionItemOptions.itemId;
      this.jsonPatchOperation = updateSubscriptionItemOptions.jsonPatchOperation;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param subscriptionId the subscriptionId
     * @param itemId the itemId
     * @param jsonPatchOperation the jsonPatchOperation
     */
    public Builder(String subscriptionId, String itemId, List<JsonPatchOperation> jsonPatchOperation) {
      this.subscriptionId = subscriptionId;
      this.itemId = itemId;
      this.jsonPatchOperation = jsonPatchOperation;
    }

    /**
     * Builds a UpdateSubscriptionItemOptions.
     *
     * @return the new UpdateSubscriptionItemOptions instance
     */
    public UpdateSubscriptionItemOptions build() {
      return new UpdateSubscriptionItemOptions(this);
    }

    /**
     * Adds a new element to jsonPatchOperation.
     *
     * @param jsonPatchOperation the new element to be added
     * @return the UpdateSubscriptionItemOptions builder
     */
    public Builder addJsonPatchOperation(JsonPatchOperation jsonPatchOperation) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(jsonPatchOperation,
        "jsonPatchOperation cannot be null");
      if (this.jsonPatchOperation == null) {
        this.jsonPatchOperation = new ArrayList<JsonPatchOperation>();
      }
      this.jsonPatchOperation.add(jsonPatchOperation);
      return this;
    }

    /**
     * Set the subscriptionId.
     *
     * @param subscriptionId the subscriptionId
     * @return the UpdateSubscriptionItemOptions builder
     */
    public Builder subscriptionId(String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Set the itemId.
     *
     * @param itemId the itemId
     * @return the UpdateSubscriptionItemOptions builder
     */
    public Builder itemId(String itemId) {
      this.itemId = itemId;
      return this;
    }

    /**
     * Set the jsonPatchOperation.
     * Existing jsonPatchOperation will be replaced.
     *
     * @param jsonPatchOperation the jsonPatchOperation
     * @return the UpdateSubscriptionItemOptions builder
     */
    public Builder jsonPatchOperation(List<JsonPatchOperation> jsonPatchOperation) {
      this.jsonPatchOperation = jsonPatchOperation;
      return this;
    }
  }

  protected UpdateSubscriptionItemOptions() { }

  protected UpdateSubscriptionItemOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.subscriptionId,
      "subscriptionId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.itemId,
      "itemId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.jsonPatchOperation,
      "jsonPatchOperation cannot be null");
    subscriptionId = builder.subscriptionId;
    itemId = builder.itemId;
    jsonPatchOperation = builder.jsonPatchOperation;
  }

  /**
   * New builder.
   *
   * @return a UpdateSubscriptionItemOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the subscriptionId.
   *
   * Subscription Id.
   *
   * @return the subscriptionId
   */
  public String subscriptionId() {
    return subscriptionId;
  }

  /**
   * Gets the itemId.
   *
   * Item Id.
   *
   * @return the itemId
   */
  public String itemId() {
    return itemId;
  }

  /**
   * Gets the jsonPatchOperation.
   *
   * Update subscription item request.
   *
   * @return the jsonPatchOperation
   */
  public List<JsonPatchOperation> jsonPatchOperation() {
    return jsonPatchOperation;
  }
}

