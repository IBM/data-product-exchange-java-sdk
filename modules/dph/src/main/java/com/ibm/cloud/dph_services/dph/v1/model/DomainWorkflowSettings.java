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
 * The workflow settings of the data product domain.
 */
public class DomainWorkflowSettings extends GenericModel {

  @SerializedName("request_new_product")
  protected DomainRequestNewProductSettings requestNewProduct;

  /**
   * Builder.
   */
  public static class Builder {

    /**
     * Instantiates a new Builder from an existing DomainWorkflowSettings instance.
     *
     * @param domainWorkflowSettings the instance to initialize the Builder with
     */
    private Builder(DomainWorkflowSettings domainWorkflowSettings) {
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DomainWorkflowSettings.
     *
     * @return the new DomainWorkflowSettings instance
     */
    public DomainWorkflowSettings build() {
      return new DomainWorkflowSettings(this);
    }
  }

  protected DomainWorkflowSettings() { }

  protected DomainWorkflowSettings(Builder builder) {
  }

  /**
   * New builder.
   *
   * @return a DomainWorkflowSettings builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the requestNewProduct.
   *
   * The request new product settings of the data product domain.
   *
   * @return the requestNewProduct
   */
  public DomainRequestNewProductSettings requestNewProduct() {
    return requestNewProduct;
  }
}

