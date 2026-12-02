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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Contract information for data quality test.
 */
public class DQContract extends GenericModel {

  protected String id;
  protected String name;
  protected String version;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String name;
    private String version;

    /**
     * Instantiates a new Builder from an existing DQContract instance.
     *
     * @param dqContract the instance to initialize the Builder with
     */
    private Builder(DQContract dqContract) {
      this.id = dqContract.id;
      this.name = dqContract.name;
      this.version = dqContract.version;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param id the id
     * @param name the name
     * @param version the version
     */
    public Builder(String id, String name, String version) {
      this.id = id;
      this.name = name;
      this.version = version;
    }

    /**
     * Builds a DQContract.
     *
     * @return the new DQContract instance
     */
    public DQContract build() {
      return new DQContract(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DQContract builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the DQContract builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the version.
     *
     * @param version the version
     * @return the DQContract builder
     */
    public Builder version(String version) {
      this.version = version;
      return this;
    }
  }

  protected DQContract() { }

  protected DQContract(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.id,
      "id cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.version,
      "version cannot be null");
    id = builder.id;
    name = builder.name;
    version = builder.version;
  }

  /**
   * New builder.
   *
   * @return a DQContract builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier of the contract.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the name.
   *
   * Name of the contract.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the version.
   *
   * Version of the contract.
   *
   * @return the version
   */
  public String version() {
    return version;
  }
}

