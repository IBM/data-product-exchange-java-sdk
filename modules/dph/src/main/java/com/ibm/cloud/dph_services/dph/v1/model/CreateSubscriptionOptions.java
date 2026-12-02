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
 * The createSubscription options.
 */
public class CreateSubscriptionOptions extends GenericModel {

  /**
   * Subscription state: 'draft' allows incremental item addition, 'submitted' requires all items upfront.
   */
  public interface State {
    /** draft. */
    String DRAFT = "draft";
    /** submitted. */
    String SUBMITTED = "submitted";
  }

  protected String name;
  protected String description;
  protected String dataProductVersionId;
  protected String businessJustification;
  protected List<SubscriptionItemProperties> itemProperties;
  protected String state;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private String description;
    private String dataProductVersionId;
    private String businessJustification;
    private List<SubscriptionItemProperties> itemProperties;
    private String state;

    /**
     * Instantiates a new Builder from an existing CreateSubscriptionOptions instance.
     *
     * @param createSubscriptionOptions the instance to initialize the Builder with
     */
    private Builder(CreateSubscriptionOptions createSubscriptionOptions) {
      this.name = createSubscriptionOptions.name;
      this.description = createSubscriptionOptions.description;
      this.dataProductVersionId = createSubscriptionOptions.dataProductVersionId;
      this.businessJustification = createSubscriptionOptions.businessJustification;
      this.itemProperties = createSubscriptionOptions.itemProperties;
      this.state = createSubscriptionOptions.state;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a CreateSubscriptionOptions.
     *
     * @return the new CreateSubscriptionOptions instance
     */
    public CreateSubscriptionOptions build() {
      return new CreateSubscriptionOptions(this);
    }

    /**
     * Adds a new element to itemProperties.
     *
     * @param itemProperties the new element to be added
     * @return the CreateSubscriptionOptions builder
     */
    public Builder addItemProperties(SubscriptionItemProperties itemProperties) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(itemProperties,
        "itemProperties cannot be null");
      if (this.itemProperties == null) {
        this.itemProperties = new ArrayList<SubscriptionItemProperties>();
      }
      this.itemProperties.add(itemProperties);
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the CreateSubscriptionOptions builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the CreateSubscriptionOptions builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Set the dataProductVersionId.
     *
     * @param dataProductVersionId the dataProductVersionId
     * @return the CreateSubscriptionOptions builder
     */
    public Builder dataProductVersionId(String dataProductVersionId) {
      this.dataProductVersionId = dataProductVersionId;
      return this;
    }

    /**
     * Set the businessJustification.
     *
     * @param businessJustification the businessJustification
     * @return the CreateSubscriptionOptions builder
     */
    public Builder businessJustification(String businessJustification) {
      this.businessJustification = businessJustification;
      return this;
    }

    /**
     * Set the itemProperties.
     * Existing itemProperties will be replaced.
     *
     * @param itemProperties the itemProperties
     * @return the CreateSubscriptionOptions builder
     */
    public Builder itemProperties(List<SubscriptionItemProperties> itemProperties) {
      this.itemProperties = itemProperties;
      return this;
    }

    /**
     * Set the state.
     *
     * @param state the state
     * @return the CreateSubscriptionOptions builder
     */
    public Builder state(String state) {
      this.state = state;
      return this;
    }
  }

  protected CreateSubscriptionOptions() { }

  protected CreateSubscriptionOptions(Builder builder) {
    name = builder.name;
    description = builder.description;
    dataProductVersionId = builder.dataProductVersionId;
    businessJustification = builder.businessJustification;
    itemProperties = builder.itemProperties;
    state = builder.state;
  }

  /**
   * New builder.
   *
   * @return a CreateSubscriptionOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * Subscription name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the description.
   *
   * Subscription description.
   *
   * @return the description
   */
  public String description() {
    return description;
  }

  /**
   * Gets the dataProductVersionId.
   *
   * Data product version ID.
   *
   * @return the dataProductVersionId
   */
  public String dataProductVersionId() {
    return dataProductVersionId;
  }

  /**
   * Gets the businessJustification.
   *
   * Business justification for the subscription.
   *
   * @return the businessJustification
   */
  public String businessJustification() {
    return businessJustification;
  }

  /**
   * Gets the itemProperties.
   *
   * Item properties for the subscription.
   *
   * @return the itemProperties
   */
  public List<SubscriptionItemProperties> itemProperties() {
    return itemProperties;
  }

  /**
   * Gets the state.
   *
   * Subscription state: 'draft' allows incremental item addition, 'submitted' requires all items upfront.
   *
   * @return the state
   */
  public String state() {
    return state;
  }
}

