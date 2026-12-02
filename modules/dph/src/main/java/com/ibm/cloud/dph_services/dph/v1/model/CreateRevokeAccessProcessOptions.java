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
 * The createRevokeAccessProcess options.
 */
public class CreateRevokeAccessProcessOptions extends GenericModel {

  protected String dataProductId;
  protected String releaseId;
  protected List<String> ownerIds;
  protected Boolean expandAccessGroups;
  protected String reason;

  /**
   * Builder.
   */
  public static class Builder {
    private String dataProductId;
    private String releaseId;
    private List<String> ownerIds;
    private Boolean expandAccessGroups;
    private String reason;

    /**
     * Instantiates a new Builder from an existing CreateRevokeAccessProcessOptions instance.
     *
     * @param createRevokeAccessProcessOptions the instance to initialize the Builder with
     */
    private Builder(CreateRevokeAccessProcessOptions createRevokeAccessProcessOptions) {
      this.dataProductId = createRevokeAccessProcessOptions.dataProductId;
      this.releaseId = createRevokeAccessProcessOptions.releaseId;
      this.ownerIds = createRevokeAccessProcessOptions.ownerIds;
      this.expandAccessGroups = createRevokeAccessProcessOptions.expandAccessGroups;
      this.reason = createRevokeAccessProcessOptions.reason;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param dataProductId the dataProductId
     * @param releaseId the releaseId
     */
    public Builder(String dataProductId, String releaseId) {
      this.dataProductId = dataProductId;
      this.releaseId = releaseId;
    }

    /**
     * Builds a CreateRevokeAccessProcessOptions.
     *
     * @return the new CreateRevokeAccessProcessOptions instance
     */
    public CreateRevokeAccessProcessOptions build() {
      return new CreateRevokeAccessProcessOptions(this);
    }

    /**
     * Adds a new element to ownerIds.
     *
     * @param ownerIds the new element to be added
     * @return the CreateRevokeAccessProcessOptions builder
     */
    public Builder addOwnerIds(String ownerIds) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(ownerIds,
        "ownerIds cannot be null");
      if (this.ownerIds == null) {
        this.ownerIds = new ArrayList<String>();
      }
      this.ownerIds.add(ownerIds);
      return this;
    }

    /**
     * Set the dataProductId.
     *
     * @param dataProductId the dataProductId
     * @return the CreateRevokeAccessProcessOptions builder
     */
    public Builder dataProductId(String dataProductId) {
      this.dataProductId = dataProductId;
      return this;
    }

    /**
     * Set the releaseId.
     *
     * @param releaseId the releaseId
     * @return the CreateRevokeAccessProcessOptions builder
     */
    public Builder releaseId(String releaseId) {
      this.releaseId = releaseId;
      return this;
    }

    /**
     * Set the ownerIds.
     * Existing ownerIds will be replaced.
     *
     * @param ownerIds the ownerIds
     * @return the CreateRevokeAccessProcessOptions builder
     */
    public Builder ownerIds(List<String> ownerIds) {
      this.ownerIds = ownerIds;
      return this;
    }

    /**
     * Set the expandAccessGroups.
     *
     * @param expandAccessGroups the expandAccessGroups
     * @return the CreateRevokeAccessProcessOptions builder
     */
    public Builder expandAccessGroups(Boolean expandAccessGroups) {
      this.expandAccessGroups = expandAccessGroups;
      return this;
    }

    /**
     * Set the reason.
     *
     * @param reason the reason
     * @return the CreateRevokeAccessProcessOptions builder
     */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }
  }

  protected CreateRevokeAccessProcessOptions() { }

  protected CreateRevokeAccessProcessOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.dataProductId,
      "dataProductId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.releaseId,
      "releaseId cannot be empty");
    dataProductId = builder.dataProductId;
    releaseId = builder.releaseId;
    ownerIds = builder.ownerIds;
    expandAccessGroups = builder.expandAccessGroups;
    reason = builder.reason;
  }

  /**
   * New builder.
   *
   * @return a CreateRevokeAccessProcessOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the dataProductId.
   *
   * Data product ID. Use '-' to skip specifying the data product ID explicitly.
   *
   * @return the dataProductId
   */
  public String dataProductId() {
    return dataProductId;
  }

  /**
   * Gets the releaseId.
   *
   * The unique identifier of the data product release.
   *
   * @return the releaseId
   */
  public String releaseId() {
    return releaseId;
  }

  /**
   * Gets the ownerIds.
   *
   * Collection of Owner Ids (users or access groups) of subscriptions.
   *
   * @return the ownerIds
   */
  public List<String> ownerIds() {
    return ownerIds;
  }

  /**
   * Gets the expandAccessGroups.
   *
   * Whether to expand access groups to individual members. When true, access group IDs in owner_ids will be expanded to
   * include all group members.
   *
   * @return the expandAccessGroups
   */
  public Boolean expandAccessGroups() {
    return expandAccessGroups;
  }

  /**
   * Gets the reason.
   *
   * The reason why access is being revoked by the producer.
   *
   * @return the reason
   */
  public String reason() {
    return reason;
  }
}

