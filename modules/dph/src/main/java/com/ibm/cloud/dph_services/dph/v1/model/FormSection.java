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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Form section containing multiple fields.
 */
public class FormSection extends GenericModel {

  protected String name;
  protected List<FormField> fields;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private List<FormField> fields;

    /**
     * Instantiates a new Builder from an existing FormSection instance.
     *
     * @param formSection the instance to initialize the Builder with
     */
    private Builder(FormSection formSection) {
      this.name = formSection.name;
      this.fields = formSection.fields;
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
     */
    public Builder(String name) {
      this.name = name;
    }

    /**
     * Builds a FormSection.
     *
     * @return the new FormSection instance
     */
    public FormSection build() {
      return new FormSection(this);
    }

    /**
     * Adds a new element to fields.
     *
     * @param fields the new element to be added
     * @return the FormSection builder
     */
    public Builder addFields(FormField fields) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(fields,
        "fields cannot be null");
      if (this.fields == null) {
        this.fields = new ArrayList<FormField>();
      }
      this.fields.add(fields);
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the FormSection builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the fields.
     * Existing fields will be replaced.
     *
     * @param fields the fields
     * @return the FormSection builder
     */
    public Builder fields(List<FormField> fields) {
      this.fields = fields;
      return this;
    }
  }

  protected FormSection() { }

  protected FormSection(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.name,
      "name cannot be null");
    name = builder.name;
    fields = builder.fields;
  }

  /**
   * New builder.
   *
   * @return a FormSection builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * Section name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the fields.
   *
   * List of fields in this section.
   *
   * @return the fields
   */
  public List<FormField> fields() {
    return fields;
  }
}

