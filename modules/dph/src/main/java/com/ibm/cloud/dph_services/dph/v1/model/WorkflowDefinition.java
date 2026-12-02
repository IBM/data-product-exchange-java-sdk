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
 * Custom Workflow Definition.
 */
public class WorkflowDefinition extends GenericModel {

  protected String name;
  protected String description;
  @SerializedName("workflow_configuration")
  protected WorkflowDefinitionWorkflowConfiguration workflowConfiguration;
  protected String id;

  protected WorkflowDefinition() { }

  /**
   * Gets the name.
   *
   * The name of this workflow definition.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the description.
   *
   * The description of this workflow definition.
   *
   * @return the description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Gets the workflowConfiguration.
   *
   * Custom Workflow Definition.
   *
   * @return the workflowConfiguration
   */
  public WorkflowDefinitionWorkflowConfiguration getWorkflowConfiguration() {
    return workflowConfiguration;
  }

  /**
   * Gets the id.
   *
   * Workflow definition identifier.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }
}

