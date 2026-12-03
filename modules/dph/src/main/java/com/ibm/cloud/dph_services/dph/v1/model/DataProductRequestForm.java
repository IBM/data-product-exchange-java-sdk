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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Data product request form configuration.
 */
public class DataProductRequestForm extends GenericModel {

  @SerializedName("form_sections")
  protected List<FormSection> formSections;

  /**
   * Builder.
   */
  public static class Builder {
    private List<FormSection> formSections;

    /**
     * Instantiates a new Builder from an existing DataProductRequestForm instance.
     *
     * @param dataProductRequestForm the instance to initialize the Builder with
     */
    private Builder(DataProductRequestForm dataProductRequestForm) {
      this.formSections = dataProductRequestForm.formSections;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a DataProductRequestForm.
     *
     * @return the new DataProductRequestForm instance
     */
    public DataProductRequestForm build() {
      return new DataProductRequestForm(this);
    }

    /**
     * Adds a new element to formSections.
     *
     * @param formSections the new element to be added
     * @return the DataProductRequestForm builder
     */
    public Builder addFormSections(FormSection formSections) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(formSections,
        "formSections cannot be null");
      if (this.formSections == null) {
        this.formSections = new ArrayList<FormSection>();
      }
      this.formSections.add(formSections);
      return this;
    }

    /**
     * Set the formSections.
     * Existing formSections will be replaced.
     *
     * @param formSections the formSections
     * @return the DataProductRequestForm builder
     */
    public Builder formSections(List<FormSection> formSections) {
      this.formSections = formSections;
      return this;
    }
  }

  protected DataProductRequestForm() { }

  protected DataProductRequestForm(Builder builder) {
    formSections = builder.formSections;
  }

  /**
   * New builder.
   *
   * @return a DataProductRequestForm builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the formSections.
   *
   * List of form sections containing fields for the data product request form.
   *
   * @return the formSections
   */
  public List<FormSection> formSections() {
    return formSections;
  }
}

