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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Parameters for delivery that are set by a data product producer.
 */
public class ProducerInputModel extends GenericModel {

  @SerializedName("engine_details")
  protected EngineDetailsModel engineDetails;
  protected List<EngineDetailsModel> engines;
  @SerializedName("access_token_ids")
  protected List<String> accessTokenIds;

  /**
   * Builder.
   */
  public static class Builder {
    private EngineDetailsModel engineDetails;
    private List<EngineDetailsModel> engines;
    private List<String> accessTokenIds;

    /**
     * Instantiates a new Builder from an existing ProducerInputModel instance.
     *
     * @param producerInputModel the instance to initialize the Builder with
     */
    private Builder(ProducerInputModel producerInputModel) {
      this.engineDetails = producerInputModel.engineDetails;
      this.engines = producerInputModel.engines;
      this.accessTokenIds = producerInputModel.accessTokenIds;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a ProducerInputModel.
     *
     * @return the new ProducerInputModel instance
     */
    public ProducerInputModel build() {
      return new ProducerInputModel(this);
    }

    /**
     * Adds a new element to engines.
     *
     * @param engines the new element to be added
     * @return the ProducerInputModel builder
     */
    public Builder addEngines(EngineDetailsModel engines) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(engines,
        "engines cannot be null");
      if (this.engines == null) {
        this.engines = new ArrayList<EngineDetailsModel>();
      }
      this.engines.add(engines);
      return this;
    }

    /**
     * Adds a new element to accessTokenIds.
     *
     * @param accessTokenIds the new element to be added
     * @return the ProducerInputModel builder
     */
    public Builder addAccessTokenIds(String accessTokenIds) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(accessTokenIds,
        "accessTokenIds cannot be null");
      if (this.accessTokenIds == null) {
        this.accessTokenIds = new ArrayList<String>();
      }
      this.accessTokenIds.add(accessTokenIds);
      return this;
    }

    /**
     * Set the engineDetails.
     *
     * @param engineDetails the engineDetails
     * @return the ProducerInputModel builder
     */
    public Builder engineDetails(EngineDetailsModel engineDetails) {
      this.engineDetails = engineDetails;
      return this;
    }

    /**
     * Set the engines.
     * Existing engines will be replaced.
     *
     * @param engines the engines
     * @return the ProducerInputModel builder
     */
    public Builder engines(List<EngineDetailsModel> engines) {
      this.engines = engines;
      return this;
    }

    /**
     * Set the accessTokenIds.
     * Existing accessTokenIds will be replaced.
     *
     * @param accessTokenIds the accessTokenIds
     * @return the ProducerInputModel builder
     */
    public Builder accessTokenIds(List<String> accessTokenIds) {
      this.accessTokenIds = accessTokenIds;
      return this;
    }
  }

  protected ProducerInputModel() { }

  protected ProducerInputModel(Builder builder) {
    engineDetails = builder.engineDetails;
    engines = builder.engines;
    accessTokenIds = builder.accessTokenIds;
  }

  /**
   * New builder.
   *
   * @return a ProducerInputModel builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the engineDetails.
   *
   * Engine details as defined by the data product producer.
   *
   * @return the engineDetails
   */
  public EngineDetailsModel engineDetails() {
    return engineDetails;
  }

  /**
   * Gets the engines.
   *
   * List of engines defined by the data product producer.
   *
   * @return the engines
   */
  public List<EngineDetailsModel> engines() {
    return engines;
  }

  /**
   * Gets the accessTokenIds.
   *
   * List of MDM access token IDs to associate with the delivery role.
   *
   * @return the accessTokenIds
   */
  public List<String> accessTokenIds() {
    return accessTokenIds;
  }
}

