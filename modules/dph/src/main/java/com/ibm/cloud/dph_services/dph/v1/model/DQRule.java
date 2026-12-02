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
 * Data quality rule information.
 */
public class DQRule extends GenericModel {

  protected String id;
  protected String name;
  protected DQJob job;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String name;
    private DQJob job;

    /**
     * Instantiates a new Builder from an existing DQRule instance.
     *
     * @param dqRule the instance to initialize the Builder with
     */
    private Builder(DQRule dqRule) {
      this.id = dqRule.id;
      this.name = dqRule.name;
      this.job = dqRule.job;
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
     * @param name the name
     */
    public Builder(String id, String name) {
      this.id = id;
      this.name = name;
    }

    /**
     * Builds a DQRule.
     *
     * @return the new DQRule instance
     */
    public DQRule build() {
      return new DQRule(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DQRule builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the DQRule builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the job.
     *
     * @param job the job
     * @return the DQRule builder
     */
    public Builder job(DQJob job) {
      this.job = job;
      return this;
    }
  }

  protected DQRule() { }

  protected DQRule(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.id,
      "id cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    id = builder.id;
    name = builder.name;
    job = builder.job;
  }

  /**
   * New builder.
   *
   * @return a DQRule builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier of the data quality rule.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the name.
   *
   * Name of the data quality rule.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the job.
   *
   * Job details for a data quality test run.
   *
   * @return the job
   */
  public DQJob job() {
    return job;
  }
}

