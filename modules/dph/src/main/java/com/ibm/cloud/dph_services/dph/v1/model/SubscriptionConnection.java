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

import java.util.Map;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Optional for WXD/Databricks direct access delivery methods.
 */
public class SubscriptionConnection extends GenericModel {

  protected String id;
  protected String name;
  protected ContainerReference container;
  @SerializedName("connection_properties")
  protected Map<String, Object> connectionProperties;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String name;
    private ContainerReference container;
    private Map<String, Object> connectionProperties;

    /**
     * Instantiates a new Builder from an existing SubscriptionConnection instance.
     *
     * @param subscriptionConnection the instance to initialize the Builder with
     */
    private Builder(SubscriptionConnection subscriptionConnection) {
      this.id = subscriptionConnection.id;
      this.name = subscriptionConnection.name;
      this.container = subscriptionConnection.container;
      this.connectionProperties = subscriptionConnection.connectionProperties;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param container the container
     */
    public Builder(ContainerReference container) {
      this.container = container;
    }

    /**
     * Builds a SubscriptionConnection.
     *
     * @return the new SubscriptionConnection instance
     */
    public SubscriptionConnection build() {
      return new SubscriptionConnection(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the SubscriptionConnection builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the SubscriptionConnection builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the container.
     *
     * @param container the container
     * @return the SubscriptionConnection builder
     */
    public Builder container(ContainerReference container) {
      this.container = container;
      return this;
    }

    /**
     * Set the connectionProperties.
     *
     * @param connectionProperties the connectionProperties
     * @return the SubscriptionConnection builder
     */
    public Builder connectionProperties(Map<String, Object> connectionProperties) {
      this.connectionProperties = connectionProperties;
      return this;
    }
  }

  protected SubscriptionConnection() { }

  protected SubscriptionConnection(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.container,
      "container cannot be null");
    id = builder.id;
    name = builder.name;
    container = builder.container;
    connectionProperties = builder.connectionProperties;
  }

  /**
   * New builder.
   *
   * @return a SubscriptionConnection builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * The unique identifier of the asset.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the name.
   *
   * Asset name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the container.
   *
   * Container reference.
   *
   * @return the container
   */
  public ContainerReference container() {
    return container;
  }

  /**
   * Gets the connectionProperties.
   *
   * Connection properties. Map of string key-value pairs where values are non-empty strings (1-1000 characters).
   *
   * @return the connectionProperties
   */
  public Map<String, Object> connectionProperties() {
    return connectionProperties;
  }
}

