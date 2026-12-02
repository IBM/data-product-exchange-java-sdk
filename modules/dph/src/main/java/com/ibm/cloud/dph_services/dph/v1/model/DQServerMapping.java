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
 * Server mapping with connection information for data quality test.
 */
public class DQServerMapping extends GenericModel {

  protected String server;
  protected DQConnection connection;

  /**
   * Builder.
   */
  public static class Builder {
    private String server;
    private DQConnection connection;

    /**
     * Instantiates a new Builder from an existing DQServerMapping instance.
     *
     * @param dqServerMapping the instance to initialize the Builder with
     */
    private Builder(DQServerMapping dqServerMapping) {
      this.server = dqServerMapping.server;
      this.connection = dqServerMapping.connection;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param server the server
     * @param connection the connection
     */
    public Builder(String server, DQConnection connection) {
      this.server = server;
      this.connection = connection;
    }

    /**
     * Builds a DQServerMapping.
     *
     * @return the new DQServerMapping instance
     */
    public DQServerMapping build() {
      return new DQServerMapping(this);
    }

    /**
     * Set the server.
     *
     * @param server the server
     * @return the DQServerMapping builder
     */
    public Builder server(String server) {
      this.server = server;
      return this;
    }

    /**
     * Set the connection.
     *
     * @param connection the connection
     * @return the DQServerMapping builder
     */
    public Builder connection(DQConnection connection) {
      this.connection = connection;
      return this;
    }
  }

  protected DQServerMapping() { }

  protected DQServerMapping(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.server,
      "server cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.connection,
      "connection cannot be null");
    server = builder.server;
    connection = builder.connection;
  }

  /**
   * New builder.
   *
   * @return a DQServerMapping builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the server.
   *
   * Server name as defined in the contract.
   *
   * @return the server
   */
  public String server() {
    return server;
  }

  /**
   * Gets the connection.
   *
   * Connection information for data quality test.
   *
   * @return the connection
   */
  public DQConnection connection() {
    return connection;
  }
}

