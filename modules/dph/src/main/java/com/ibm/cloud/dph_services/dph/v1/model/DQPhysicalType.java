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
 * Physical container type validation result for an asset.
 */
public class DQPhysicalType extends GenericModel {

  /**
   * Validation status of the physical type check.
   */
  public interface Status {
    /** pass. */
    String PASS = "pass";
    /** fail. */
    String FAIL = "fail";
  }

  protected String expected;
  protected String actual;
  protected String status;

  /**
   * Builder.
   */
  public static class Builder {
    private String expected;
    private String actual;
    private String status;

    /**
     * Instantiates a new Builder from an existing DQPhysicalType instance.
     *
     * @param dqPhysicalType the instance to initialize the Builder with
     */
    private Builder(DQPhysicalType dqPhysicalType) {
      this.expected = dqPhysicalType.expected;
      this.actual = dqPhysicalType.actual;
      this.status = dqPhysicalType.status;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param status the status
     */
    public Builder(String status) {
      this.status = status;
    }

    /**
     * Builds a DQPhysicalType.
     *
     * @return the new DQPhysicalType instance
     */
    public DQPhysicalType build() {
      return new DQPhysicalType(this);
    }

    /**
     * Set the expected.
     *
     * @param expected the expected
     * @return the DQPhysicalType builder
     */
    public Builder expected(String expected) {
      this.expected = expected;
      return this;
    }

    /**
     * Set the actual.
     *
     * @param actual the actual
     * @return the DQPhysicalType builder
     */
    public Builder actual(String actual) {
      this.actual = actual;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the DQPhysicalType builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }
  }

  protected DQPhysicalType() { }

  protected DQPhysicalType(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.status,
      "status cannot be null");
    expected = builder.expected;
    actual = builder.actual;
    status = builder.status;
  }

  /**
   * New builder.
   *
   * @return a DQPhysicalType builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the expected.
   *
   * Expected physical container type from the contract.
   *
   * @return the expected
   */
  public String expected() {
    return expected;
  }

  /**
   * Gets the actual.
   *
   * Actual physical container type found in the data source.
   *
   * @return the actual
   */
  public String actual() {
    return actual;
  }

  /**
   * Gets the status.
   *
   * Validation status of the physical type check.
   *
   * @return the status
   */
  public String status() {
    return status;
  }
}

