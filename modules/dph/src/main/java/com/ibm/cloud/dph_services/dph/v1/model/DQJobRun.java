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
 * Run information for a data quality job execution.
 */
public class DQJobRun extends GenericModel {

  protected String id;
  protected String state;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String state;

    /**
     * Instantiates a new Builder from an existing DQJobRun instance.
     *
     * @param dqJobRun the instance to initialize the Builder with
     */
    private Builder(DQJobRun dqJobRun) {
      this.id = dqJobRun.id;
      this.state = dqJobRun.state;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DQJobRun.
     *
     * @return the new DQJobRun instance
     */
    public DQJobRun build() {
      return new DQJobRun(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DQJobRun builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the state.
     *
     * @param state the state
     * @return the DQJobRun builder
     */
    public Builder state(String state) {
      this.state = state;
      return this;
    }
  }

  protected DQJobRun() { }

  protected DQJobRun(Builder builder) {
    id = builder.id;
    state = builder.state;
  }

  /**
   * New builder.
   *
   * @return a DQJobRun builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier of the job run.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the state.
   *
   * State of the job run.
   *
   * @return the state
   */
  public String state() {
    return state;
  }
}

