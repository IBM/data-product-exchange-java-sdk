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
 * Form field definition.
 */
public class FormField extends GenericModel {

  /**
   * Data type of the field.
   */
  public interface Type {
    /** short_text. */
    String SHORT_TEXT = "short_text";
    /** long_text. */
    String LONG_TEXT = "long_text";
    /** number. */
    String NUMBER = "number";
    /** dropdown_single_select. */
    String DROPDOWN_SINGLE_SELECT = "dropdown_single_select";
    /** dropdown_multi_select. */
    String DROPDOWN_MULTI_SELECT = "dropdown_multi_select";
    /** radio. */
    String RADIO = "radio";
    /** checkbox. */
    String CHECKBOX = "checkbox";
    /** delivery_method. */
    String DELIVERY_METHOD = "delivery_method";
    /** date. */
    String DATE = "date";
    /** time_range. */
    String TIME_RANGE = "time_range";
    /** attachment. */
    String ATTACHMENT = "attachment";
  }

  protected String label;
  protected String type;
  protected Boolean required;
  protected String description;
  protected List<String> options;
  protected FieldValidation validation;

  /**
   * Builder.
   */
  public static class Builder {
    private String label;
    private String type;
    private Boolean required;
    private String description;
    private List<String> options;
    private FieldValidation validation;

    /**
     * Instantiates a new Builder from an existing FormField instance.
     *
     * @param formField the instance to initialize the Builder with
     */
    private Builder(FormField formField) {
      this.label = formField.label;
      this.type = formField.type;
      this.required = formField.required;
      this.description = formField.description;
      this.options = formField.options;
      this.validation = formField.validation;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param label the label
     * @param type the type
     */
    public Builder(String label, String type) {
      this.label = label;
      this.type = type;
    }

    /**
     * Builds a FormField.
     *
     * @return the new FormField instance
     */
    public FormField build() {
      return new FormField(this);
    }

    /**
     * Adds a new element to options.
     *
     * @param options the new element to be added
     * @return the FormField builder
     */
    public Builder addOptions(String options) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(options,
        "options cannot be null");
      if (this.options == null) {
        this.options = new ArrayList<String>();
      }
      this.options.add(options);
      return this;
    }

    /**
     * Set the label.
     *
     * @param label the label
     * @return the FormField builder
     */
    public Builder label(String label) {
      this.label = label;
      return this;
    }

    /**
     * Set the type.
     *
     * @param type the type
     * @return the FormField builder
     */
    public Builder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * Set the required.
     *
     * @param required the required
     * @return the FormField builder
     */
    public Builder required(Boolean required) {
      this.required = required;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the FormField builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Set the options.
     * Existing options will be replaced.
     *
     * @param options the options
     * @return the FormField builder
     */
    public Builder options(List<String> options) {
      this.options = options;
      return this;
    }

    /**
     * Set the validation.
     *
     * @param validation the validation
     * @return the FormField builder
     */
    public Builder validation(FieldValidation validation) {
      this.validation = validation;
      return this;
    }
  }

  protected FormField() { }

  protected FormField(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.label,
      "label cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.type,
      "type cannot be null");
    label = builder.label;
    type = builder.type;
    required = builder.required;
    description = builder.description;
    options = builder.options;
    validation = builder.validation;
  }

  /**
   * New builder.
   *
   * @return a FormField builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the label.
   *
   * Label to appear in DPH and task inbox UI.
   *
   * @return the label
   */
  public String label() {
    return label;
  }

  /**
   * Gets the type.
   *
   * Data type of the field.
   *
   * @return the type
   */
  public String type() {
    return type;
  }

  /**
   * Gets the required.
   *
   * Whether the field is required.
   *
   * @return the required
   */
  public Boolean required() {
    return required;
  }

  /**
   * Gets the description.
   *
   * Placeholder text in DPH UI.
   *
   * @return the description
   */
  public String description() {
    return description;
  }

  /**
   * Gets the options.
   *
   * List of options for select, radio, or checkbox fields.
   *
   * @return the options
   */
  public List<String> options() {
    return options;
  }

  /**
   * Gets the validation.
   *
   * Validation rules for form fields.
   *
   * @return the validation
   */
  public FieldValidation validation() {
    return validation;
  }
}

