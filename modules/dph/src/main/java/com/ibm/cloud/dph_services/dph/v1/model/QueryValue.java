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
 * Query value for subscription.
 */
public class QueryValue extends GenericModel {

  protected String name;
  protected String type;
  protected String value;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private String type;
    private String value;

    /**
     * Instantiates a new Builder from an existing QueryValue instance.
     *
     * @param queryValue the instance to initialize the Builder with
     */
    private Builder(QueryValue queryValue) {
      this.name = queryValue.name;
      this.type = queryValue.type;
      this.value = queryValue.value;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a QueryValue.
     *
     * @return the new QueryValue instance
     */
    public QueryValue build() {
      return new QueryValue(this);
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the QueryValue builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the type.
     *
     * @param type the type
     * @return the QueryValue builder
     */
    public Builder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * Set the value.
     *
     * @param value the value
     * @return the QueryValue builder
     */
    public Builder value(String value) {
      this.value = value;
      return this;
    }
  }

  protected QueryValue() { }

  protected QueryValue(Builder builder) {
    name = builder.name;
    type = builder.type;
    value = builder.value;
  }

  /**
   * New builder.
   *
   * @return a QueryValue builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * Query parameter name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the type.
   *
   * Query parameter type.
   *
   * @return the type
   */
  public String type() {
    return type;
  }

  /**
   * Gets the value.
   *
   * Query parameter value.
   *
   * @return the value
   */
  public String value() {
    return value;
  }
}

