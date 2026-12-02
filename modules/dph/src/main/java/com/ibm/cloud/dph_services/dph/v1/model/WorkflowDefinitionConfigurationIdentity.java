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
 * The identifier of workflow configuration of this workflow definition.
 */
public class WorkflowDefinitionConfigurationIdentity extends GenericModel {

  protected String id;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;

    /**
     * Instantiates a new Builder from an existing WorkflowDefinitionConfigurationIdentity instance.
     *
     * @param workflowDefinitionConfigurationIdentity the instance to initialize the Builder with
     */
    private Builder(WorkflowDefinitionConfigurationIdentity workflowDefinitionConfigurationIdentity) {
      this.id = workflowDefinitionConfigurationIdentity.id;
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
     * Builds a WorkflowDefinitionConfigurationIdentity.
     *
     * @return the new WorkflowDefinitionConfigurationIdentity instance
     */
    public WorkflowDefinitionConfigurationIdentity build() {
      return new WorkflowDefinitionConfigurationIdentity(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the WorkflowDefinitionConfigurationIdentity builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }
  }

  protected WorkflowDefinitionConfigurationIdentity() { }

  protected WorkflowDefinitionConfigurationIdentity(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.id,
      "id cannot be null");
    id = builder.id;
  }

  /**
   * New builder.
   *
   * @return a WorkflowDefinitionConfigurationIdentity builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Workflow definition identifier.
   *
   * @return the id
   */
  public String id() {
    return id;
  }
}

