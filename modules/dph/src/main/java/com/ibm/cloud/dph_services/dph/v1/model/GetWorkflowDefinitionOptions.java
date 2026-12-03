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
 * The getWorkflowDefinition options.
 */
public class GetWorkflowDefinitionOptions extends GenericModel {

  protected String workflowDefinitionId;

  /**
   * Builder.
   */
  public static class Builder {
    private String workflowDefinitionId;

    /**
     * Instantiates a new Builder from an existing GetWorkflowDefinitionOptions instance.
     *
     * @param getWorkflowDefinitionOptions the instance to initialize the Builder with
     */
    private Builder(GetWorkflowDefinitionOptions getWorkflowDefinitionOptions) {
      this.workflowDefinitionId = getWorkflowDefinitionOptions.workflowDefinitionId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param workflowDefinitionId the workflowDefinitionId
     */
    public Builder(String workflowDefinitionId) {
      this.workflowDefinitionId = workflowDefinitionId;
    }

    /**
     * Builds a GetWorkflowDefinitionOptions.
     *
     * @return the new GetWorkflowDefinitionOptions instance
     */
    public GetWorkflowDefinitionOptions build() {
      return new GetWorkflowDefinitionOptions(this);
    }

    /**
     * Set the workflowDefinitionId.
     *
     * @param workflowDefinitionId the workflowDefinitionId
     * @return the GetWorkflowDefinitionOptions builder
     */
    public Builder workflowDefinitionId(String workflowDefinitionId) {
      this.workflowDefinitionId = workflowDefinitionId;
      return this;
    }
  }

  protected GetWorkflowDefinitionOptions() { }

  protected GetWorkflowDefinitionOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.workflowDefinitionId,
      "workflowDefinitionId cannot be empty");
    workflowDefinitionId = builder.workflowDefinitionId;
  }

  /**
   * New builder.
   *
   * @return a GetWorkflowDefinitionOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the workflowDefinitionId.
   *
   * The ID of the workflow definition.
   *
   * @return the workflowDefinitionId
   */
  public String workflowDefinitionId() {
    return workflowDefinitionId;
  }
}

