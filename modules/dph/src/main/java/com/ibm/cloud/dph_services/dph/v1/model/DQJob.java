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
 * Job details for a data quality test run.
 */
public class DQJob extends GenericModel {

  protected String id;
  protected DQJobRun run;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private DQJobRun run;

    /**
     * Instantiates a new Builder from an existing DQJob instance.
     *
     * @param dqJob the instance to initialize the Builder with
     */
    private Builder(DQJob dqJob) {
      this.id = dqJob.id;
      this.run = dqJob.run;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DQJob.
     *
     * @return the new DQJob instance
     */
    public DQJob build() {
      return new DQJob(this);
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DQJob builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the run.
     *
     * @param run the run
     * @return the DQJob builder
     */
    public Builder run(DQJobRun run) {
      this.run = run;
      return this;
    }
  }

  protected DQJob() { }

  protected DQJob(Builder builder) {
    id = builder.id;
    run = builder.run;
  }

  /**
   * New builder.
   *
   * @return a DQJob builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier of the job.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the run.
   *
   * Run information for a data quality job execution.
   *
   * @return the run
   */
  public DQJobRun run() {
    return run;
  }
}

