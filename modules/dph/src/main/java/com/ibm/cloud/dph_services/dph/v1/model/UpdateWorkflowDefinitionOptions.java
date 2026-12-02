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
 * The updateWorkflowDefinition options.
 */
public class UpdateWorkflowDefinitionOptions extends GenericModel {

  protected String workflowDefinitionId;
  protected List<JsonPatchOperation> jsonPatchOperation;

  /**
   * Builder.
   */
  public static class Builder {
    private String workflowDefinitionId;
    private List<JsonPatchOperation> jsonPatchOperation;

    /**
     * Instantiates a new Builder from an existing UpdateWorkflowDefinitionOptions instance.
     *
     * @param updateWorkflowDefinitionOptions the instance to initialize the Builder with
     */
    private Builder(UpdateWorkflowDefinitionOptions updateWorkflowDefinitionOptions) {
      this.workflowDefinitionId = updateWorkflowDefinitionOptions.workflowDefinitionId;
      this.jsonPatchOperation = updateWorkflowDefinitionOptions.jsonPatchOperation;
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
     * @param jsonPatchOperation the jsonPatchOperation
     */
    public Builder(String workflowDefinitionId, List<JsonPatchOperation> jsonPatchOperation) {
      this.workflowDefinitionId = workflowDefinitionId;
      this.jsonPatchOperation = jsonPatchOperation;
    }

    /**
     * Builds a UpdateWorkflowDefinitionOptions.
     *
     * @return the new UpdateWorkflowDefinitionOptions instance
     */
    public UpdateWorkflowDefinitionOptions build() {
      return new UpdateWorkflowDefinitionOptions(this);
    }

    /**
     * Adds a new element to jsonPatchOperation.
     *
     * @param jsonPatchOperation the new element to be added
     * @return the UpdateWorkflowDefinitionOptions builder
     */
    public Builder addJsonPatchOperation(JsonPatchOperation jsonPatchOperation) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(jsonPatchOperation,
        "jsonPatchOperation cannot be null");
      if (this.jsonPatchOperation == null) {
        this.jsonPatchOperation = new ArrayList<JsonPatchOperation>();
      }
      this.jsonPatchOperation.add(jsonPatchOperation);
      return this;
    }

    /**
     * Set the workflowDefinitionId.
     *
     * @param workflowDefinitionId the workflowDefinitionId
     * @return the UpdateWorkflowDefinitionOptions builder
     */
    public Builder workflowDefinitionId(String workflowDefinitionId) {
      this.workflowDefinitionId = workflowDefinitionId;
      return this;
    }

    /**
     * Set the jsonPatchOperation.
     * Existing jsonPatchOperation will be replaced.
     *
     * @param jsonPatchOperation the jsonPatchOperation
     * @return the UpdateWorkflowDefinitionOptions builder
     */
    public Builder jsonPatchOperation(List<JsonPatchOperation> jsonPatchOperation) {
      this.jsonPatchOperation = jsonPatchOperation;
      return this;
    }
  }

  protected UpdateWorkflowDefinitionOptions() { }

  protected UpdateWorkflowDefinitionOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.workflowDefinitionId,
      "workflowDefinitionId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.jsonPatchOperation,
      "jsonPatchOperation cannot be null");
    workflowDefinitionId = builder.workflowDefinitionId;
    jsonPatchOperation = builder.jsonPatchOperation;
  }

  /**
   * New builder.
   *
   * @return a UpdateWorkflowDefinitionOptions builder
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

  /**
   * Gets the jsonPatchOperation.
   *
   * A set of patch operations as defined in RFC 6902. See http://jsonpatch.com/ for more information.
   *
   * @return the jsonPatchOperation
   */
  public List<JsonPatchOperation> jsonPatchOperation() {
    return jsonPatchOperation;
  }
}

