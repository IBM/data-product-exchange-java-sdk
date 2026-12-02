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

import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Workflow settings for the request new product workflow.
 */
public class SettingsForSingleWorkflow extends GenericModel {

  @SerializedName("default_workflow_definition")
  protected WorkflowDefinitionReference defaultWorkflowDefinition;
  @SerializedName("workflow_definitions")
  protected List<WorkflowDefinitionReference> workflowDefinitions;

  protected SettingsForSingleWorkflow() { }

  /**
   * Gets the defaultWorkflowDefinition.
   *
   * Reference to a workflow definition.
   *
   * @return the defaultWorkflowDefinition
   */
  public WorkflowDefinitionReference getDefaultWorkflowDefinition() {
    return defaultWorkflowDefinition;
  }

  /**
   * Gets the workflowDefinitions.
   *
   * The defined available options for this workflow.
   *
   * @return the workflowDefinitions
   */
  public List<WorkflowDefinitionReference> getWorkflowDefinitions() {
    return workflowDefinitions;
  }
}

