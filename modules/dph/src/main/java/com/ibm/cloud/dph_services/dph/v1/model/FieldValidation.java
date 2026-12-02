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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Validation rules for form fields.
 */
public class FieldValidation extends GenericModel {

  @SerializedName("min_value")
  protected Long minValue;
  @SerializedName("max_value")
  protected Long maxValue;
  @SerializedName("min_date")
  protected Date minDate;
  @SerializedName("max_date")
  protected Date maxDate;

  /**
   * Builder.
   */
  public static class Builder {
    private Long minValue;
    private Long maxValue;
    private Date minDate;
    private Date maxDate;

    /**
     * Instantiates a new Builder from an existing FieldValidation instance.
     *
     * @param fieldValidation the instance to initialize the Builder with
     */
    private Builder(FieldValidation fieldValidation) {
      this.minValue = fieldValidation.minValue;
      this.maxValue = fieldValidation.maxValue;
      this.minDate = fieldValidation.minDate;
      this.maxDate = fieldValidation.maxDate;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a FieldValidation.
     *
     * @return the new FieldValidation instance
     */
    public FieldValidation build() {
      return new FieldValidation(this);
    }

    /**
     * Set the minValue.
     *
     * @param minValue the minValue
     * @return the FieldValidation builder
     */
    public Builder minValue(long minValue) {
      this.minValue = minValue;
      return this;
    }

    /**
     * Set the maxValue.
     *
     * @param maxValue the maxValue
     * @return the FieldValidation builder
     */
    public Builder maxValue(long maxValue) {
      this.maxValue = maxValue;
      return this;
    }

    /**
     * Set the minDate.
     *
     * @param minDate the minDate
     * @return the FieldValidation builder
     */
    public Builder minDate(Date minDate) {
      this.minDate = minDate;
      return this;
    }

    /**
     * Set the maxDate.
     *
     * @param maxDate the maxDate
     * @return the FieldValidation builder
     */
    public Builder maxDate(Date maxDate) {
      this.maxDate = maxDate;
      return this;
    }
  }

  protected FieldValidation() { }

  protected FieldValidation(Builder builder) {
    minValue = builder.minValue;
    maxValue = builder.maxValue;
    minDate = builder.minDate;
    maxDate = builder.maxDate;
  }

  /**
   * New builder.
   *
   * @return a FieldValidation builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the minValue.
   *
   * Minimum numeric value allowed.
   *
   * @return the minValue
   */
  public Long minValue() {
    return minValue;
  }

  /**
   * Gets the maxValue.
   *
   * Maximum numeric value allowed.
   *
   * @return the maxValue
   */
  public Long maxValue() {
    return maxValue;
  }

  /**
   * Gets the minDate.
   *
   * Minimum date allowed (ISO 8601 format).
   *
   * @return the minDate
   */
  public Date minDate() {
    return minDate;
  }

  /**
   * Gets the maxDate.
   *
   * Maximum date allowed (ISO 8601 format).
   *
   * @return the maxDate
   */
  public Date maxDate() {
    return maxDate;
  }
}

