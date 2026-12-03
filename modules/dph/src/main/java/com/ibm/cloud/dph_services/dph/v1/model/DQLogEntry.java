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

import java.util.Date;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Log entry for data quality check.
 */
public class DQLogEntry extends GenericModel {

  /**
   * Log level indicating severity.
   */
  public interface Level {
    /** info. */
    String INFO = "info";
    /** warning. */
    String WARNING = "warning";
    /** error. */
    String ERROR = "error";
    /** debug. */
    String DEBUG = "debug";
  }

  protected String level;
  protected String message;
  protected Date timestamp;

  /**
   * Builder.
   */
  public static class Builder {
    private String level;
    private String message;
    private Date timestamp;

    /**
     * Instantiates a new Builder from an existing DQLogEntry instance.
     *
     * @param dqLogEntry the instance to initialize the Builder with
     */
    private Builder(DQLogEntry dqLogEntry) {
      this.level = dqLogEntry.level;
      this.message = dqLogEntry.message;
      this.timestamp = dqLogEntry.timestamp;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param level the level
     * @param message the message
     */
    public Builder(String level, String message) {
      this.level = level;
      this.message = message;
    }

    /**
     * Builds a DQLogEntry.
     *
     * @return the new DQLogEntry instance
     */
    public DQLogEntry build() {
      return new DQLogEntry(this);
    }

    /**
     * Set the level.
     *
     * @param level the level
     * @return the DQLogEntry builder
     */
    public Builder level(String level) {
      this.level = level;
      return this;
    }

    /**
     * Set the message.
     *
     * @param message the message
     * @return the DQLogEntry builder
     */
    public Builder message(String message) {
      this.message = message;
      return this;
    }

    /**
     * Set the timestamp.
     *
     * @param timestamp the timestamp
     * @return the DQLogEntry builder
     */
    public Builder timestamp(Date timestamp) {
      this.timestamp = timestamp;
      return this;
    }
  }

  protected DQLogEntry() { }

  protected DQLogEntry(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.level,
      "level cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.message,
      "message cannot be null");
    level = builder.level;
    message = builder.message;
    timestamp = builder.timestamp;
  }

  /**
   * New builder.
   *
   * @return a DQLogEntry builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the level.
   *
   * Log level indicating severity.
   *
   * @return the level
   */
  public String level() {
    return level;
  }

  /**
   * Gets the message.
   *
   * Log message content.
   *
   * @return the message
   */
  public String message() {
    return message;
  }

  /**
   * Gets the timestamp.
   *
   * Timestamp of the log entry in ISO 8601 format.
   *
   * @return the timestamp
   */
  public Date timestamp() {
    return timestamp;
  }
}

