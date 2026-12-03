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
 * The createWorkflowDefinition options.
 */
public class CreateWorkflowDefinitionOptions extends GenericModel {

  protected String name;
  protected WorkflowDefinitionConfigurationIdentity workflowConfiguration;
  protected String description;
  protected Long limit;
  protected String start;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private WorkflowDefinitionConfigurationIdentity workflowConfiguration;
    private String description;
    private Long limit;
    private String start;

    /**
     * Instantiates a new Builder from an existing CreateWorkflowDefinitionOptions instance.
     *
     * @param createWorkflowDefinitionOptions the instance to initialize the Builder with
     */
    private Builder(CreateWorkflowDefinitionOptions createWorkflowDefinitionOptions) {
      this.name = createWorkflowDefinitionOptions.name;
      this.workflowConfiguration = createWorkflowDefinitionOptions.workflowConfiguration;
      this.description = createWorkflowDefinitionOptions.description;
      this.limit = createWorkflowDefinitionOptions.limit;
      this.start = createWorkflowDefinitionOptions.start;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param name the name
     * @param workflowConfiguration the workflowConfiguration
     */
    public Builder(String name, WorkflowDefinitionConfigurationIdentity workflowConfiguration) {
      this.name = name;
      this.workflowConfiguration = workflowConfiguration;
    }

    /**
     * Builds a CreateWorkflowDefinitionOptions.
     *
     * @return the new CreateWorkflowDefinitionOptions instance
     */
    public CreateWorkflowDefinitionOptions build() {
      return new CreateWorkflowDefinitionOptions(this);
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the CreateWorkflowDefinitionOptions builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the workflowConfiguration.
     *
     * @param workflowConfiguration the workflowConfiguration
     * @return the CreateWorkflowDefinitionOptions builder
     */
    public Builder workflowConfiguration(WorkflowDefinitionConfigurationIdentity workflowConfiguration) {
      this.workflowConfiguration = workflowConfiguration;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the CreateWorkflowDefinitionOptions builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Set the limit.
     *
     * @param limit the limit
     * @return the CreateWorkflowDefinitionOptions builder
     */
    public Builder limit(long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set the start.
     *
     * @param start the start
     * @return the CreateWorkflowDefinitionOptions builder
     */
    public Builder start(String start) {
      this.start = start;
      return this;
    }
  }

  protected CreateWorkflowDefinitionOptions() { }

  protected CreateWorkflowDefinitionOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.workflowConfiguration,
      "workflowConfiguration cannot be null");
    name = builder.name;
    workflowConfiguration = builder.workflowConfiguration;
    description = builder.description;
    limit = builder.limit;
    start = builder.start;
  }

  /**
   * New builder.
   *
   * @return a CreateWorkflowDefinitionOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * The name of this workflow definition.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the workflowConfiguration.
   *
   * The identifier of workflow configuration of this workflow definition.
   *
   * @return the workflowConfiguration
   */
  public WorkflowDefinitionConfigurationIdentity workflowConfiguration() {
    return workflowConfiguration;
  }

  /**
   * Gets the description.
   *
   * The description of this workflow definition.
   *
   * @return the description
   */
  public String description() {
    return description;
  }

  /**
   * Gets the limit.
   *
   * Limit the number of workflow definitions in the results. The maximum limit is 200.
   *
   * @return the limit
   */
  public Long limit() {
    return limit;
  }

  /**
   * Gets the start.
   *
   * Start token for pagination.
   *
   * @return the start
   */
  public String start() {
    return start;
  }
}

