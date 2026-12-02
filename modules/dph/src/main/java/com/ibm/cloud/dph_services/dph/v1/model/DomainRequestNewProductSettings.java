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
 * The request new product settings of the data product domain.
 */
public class DomainRequestNewProductSettings extends GenericModel {

  @SerializedName("is_customized")
  protected Boolean isCustomized;
  @SerializedName("form_input")
  protected DataProductRequestForm formInput;

  /**
   * Builder.
   */
  public static class Builder {

    /**
     * Instantiates a new Builder from an existing DomainRequestNewProductSettings instance.
     *
     * @param domainRequestNewProductSettings the instance to initialize the Builder with
     */
    private Builder(DomainRequestNewProductSettings domainRequestNewProductSettings) {
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DomainRequestNewProductSettings.
     *
     * @return the new DomainRequestNewProductSettings instance
     */
    public DomainRequestNewProductSettings build() {
      return new DomainRequestNewProductSettings(this);
    }
  }

  protected DomainRequestNewProductSettings() { }

  protected DomainRequestNewProductSettings(Builder builder) {
  }

  /**
   * New builder.
   *
   * @return a DomainRequestNewProductSettings builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the isCustomized.
   *
   * Whether the request new product form of the data product domain is customized.
   *
   * @return the isCustomized
   */
  public Boolean isCustomized() {
    return isCustomized;
  }

  /**
   * Gets the formInput.
   *
   * Data product request form configuration.
   *
   * @return the formInput
   */
  public DataProductRequestForm formInput() {
    return formInput;
  }
}

