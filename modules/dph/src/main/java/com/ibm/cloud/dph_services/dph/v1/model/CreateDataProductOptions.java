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
 * The createDataProduct options.
 */
public class CreateDataProductOptions extends GenericModel {

  protected List<DataProductDraftPrototype> drafts;
  protected Long limit;
  protected String start;
  protected String name;
  protected String domain;
  protected String publishedBy;
  protected String description;

  /**
   * Builder.
   */
  public static class Builder {
    private List<DataProductDraftPrototype> drafts;
    private Long limit;
    private String start;
    private String name;
    private String domain;
    private String publishedBy;
    private String description;

    /**
     * Instantiates a new Builder from an existing CreateDataProductOptions instance.
     *
     * @param createDataProductOptions the instance to initialize the Builder with
     */
    private Builder(CreateDataProductOptions createDataProductOptions) {
      this.drafts = createDataProductOptions.drafts;
      this.limit = createDataProductOptions.limit;
      this.start = createDataProductOptions.start;
      this.name = createDataProductOptions.name;
      this.domain = createDataProductOptions.domain;
      this.publishedBy = createDataProductOptions.publishedBy;
      this.description = createDataProductOptions.description;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param drafts the drafts
     */
    public Builder(List<DataProductDraftPrototype> drafts) {
      this.drafts = drafts;
    }

    /**
     * Builds a CreateDataProductOptions.
     *
     * @return the new CreateDataProductOptions instance
     */
    public CreateDataProductOptions build() {
      return new CreateDataProductOptions(this);
    }

    /**
     * Adds a new element to drafts.
     *
     * @param drafts the new element to be added
     * @return the CreateDataProductOptions builder
     */
    public Builder addDrafts(DataProductDraftPrototype drafts) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(drafts,
        "drafts cannot be null");
      if (this.drafts == null) {
        this.drafts = new ArrayList<DataProductDraftPrototype>();
      }
      this.drafts.add(drafts);
      return this;
    }

    /**
     * Set the drafts.
     * Existing drafts will be replaced.
     *
     * @param drafts the drafts
     * @return the CreateDataProductOptions builder
     */
    public Builder drafts(List<DataProductDraftPrototype> drafts) {
      this.drafts = drafts;
      return this;
    }

    /**
     * Set the limit.
     *
     * @param limit the limit
     * @return the CreateDataProductOptions builder
     */
    public Builder limit(long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set the start.
     *
     * @param start the start
     * @return the CreateDataProductOptions builder
     */
    public Builder start(String start) {
      this.start = start;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the CreateDataProductOptions builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the domain.
     *
     * @param domain the domain
     * @return the CreateDataProductOptions builder
     */
    public Builder domain(String domain) {
      this.domain = domain;
      return this;
    }

    /**
     * Set the publishedBy.
     *
     * @param publishedBy the publishedBy
     * @return the CreateDataProductOptions builder
     */
    public Builder publishedBy(String publishedBy) {
      this.publishedBy = publishedBy;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the CreateDataProductOptions builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }
  }

  protected CreateDataProductOptions() { }

  protected CreateDataProductOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.drafts,
      "drafts cannot be null");
    drafts = builder.drafts;
    limit = builder.limit;
    start = builder.start;
    name = builder.name;
    domain = builder.domain;
    publishedBy = builder.publishedBy;
    description = builder.description;
  }

  /**
   * New builder.
   *
   * @return a CreateDataProductOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the drafts.
   *
   * Collection of data products drafts to add to data product.
   *
   * @return the drafts
   */
  public List<DataProductDraftPrototype> drafts() {
    return drafts;
  }

  /**
   * Gets the limit.
   *
   * Limit the number of data products in the results. The maximum limit is 200.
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

  /**
   * Gets the name.
   *
   * Filter by data product name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the domain.
   *
   * Filter by domain name.
   *
   * @return the domain
   */
  public String domain() {
    return domain;
  }

  /**
   * Gets the publishedBy.
   *
   * Filter by publisher name.
   *
   * @return the publishedBy
   */
  public String publishedBy() {
    return publishedBy;
  }

  /**
   * Gets the description.
   *
   * Filter by description.
   *
   * @return the description
   */
  public String description() {
    return description;
  }
}

