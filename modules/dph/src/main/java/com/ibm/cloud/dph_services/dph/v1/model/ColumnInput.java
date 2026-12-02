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
 * Column input for custom delivery methods.
 */
public class ColumnInput extends GenericModel {

  protected String name;
  protected String type;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private String type;

    /**
     * Instantiates a new Builder from an existing ColumnInput instance.
     *
     * @param columnInput the instance to initialize the Builder with
     */
    private Builder(ColumnInput columnInput) {
      this.name = columnInput.name;
      this.type = columnInput.type;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a ColumnInput.
     *
     * @return the new ColumnInput instance
     */
    public ColumnInput build() {
      return new ColumnInput(this);
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the ColumnInput builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the type.
     *
     * @param type the type
     * @return the ColumnInput builder
     */
    public Builder type(String type) {
      this.type = type;
      return this;
    }
  }

  protected ColumnInput() { }

  protected ColumnInput(Builder builder) {
    name = builder.name;
    type = builder.type;
  }

  /**
   * New builder.
   *
   * @return a ColumnInput builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * Column name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the type.
   *
   * Column type.
   *
   * @return the type
   */
  public String type() {
    return type;
  }
}

