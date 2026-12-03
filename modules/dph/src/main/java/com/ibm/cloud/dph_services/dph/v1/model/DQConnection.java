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
 * Connection information for data quality test.
 */
public class DQConnection extends GenericModel {

  protected String id;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;

    /**
     * Instantiates a new Builder from an existing DQConnection instance.
     *
     * @param dqConnection the instance to initialize the Builder with
     */
    private Builder(DQConnection dqConnection) {
      this.id = dqConnection.id;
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
     */
    public Builder(String id) {
      this.id = id;
    }

    /**
     * Builds a DQConnection.
     *
     * @return the new DQConnection instance
     */
    public DQConnection build() {
      return new DQConnection(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DQConnection builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }
  }

  protected DQConnection() { }

  protected DQConnection(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.id,
      "id cannot be null");
    id = builder.id;
  }

  /**
   * New builder.
   *
   * @return a DQConnection builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier of the connection.
   *
   * @return the id
   */
  public String id() {
    return id;
  }
}

