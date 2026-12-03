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
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Data Product.
 */
public class DataProduct extends GenericModel {

  /**
   * Data product state.
   */
  public interface State {
    /** draft. */
    String DRAFT = "draft";
    /** available. */
    String AVAILABLE = "available";
    /** retired. */
    String RETIRED = "retired";
  }

  protected String id;
  protected DataProductDraftVersionRelease release;
  protected ContainerReference container;
  protected String name;
  protected String description;
  protected String state;
  protected String version;
  protected Domain domain;
  @SerializedName("published_by_user_iam_id")
  protected String publishedByUserIamId;
  @SerializedName("published_at")
  protected Date publishedAt;
  @SerializedName("is_restricted")
  protected Boolean isRestricted;
  @SerializedName("latest_release")
  protected DataProductVersionSummary latestRelease;
  protected List<DataProductVersionSummary> drafts;

  protected DataProduct() { }

  /**
   * Gets the id.
   *
   * Data product identifier.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the release.
   *
   * A data product draft version object.
   *
   * @return the release
   */
  public DataProductDraftVersionRelease getRelease() {
    return release;
  }

  /**
   * Gets the container.
   *
   * Container reference.
   *
   * @return the container
   */
  public ContainerReference getContainer() {
    return container;
  }

  /**
   * Gets the name.
   *
   * Data product name.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the description.
   *
   * Data product description.
   *
   * @return the description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Gets the state.
   *
   * Data product state.
   *
   * @return the state
   */
  public String getState() {
    return state;
  }

  /**
   * Gets the version.
   *
   * Data product version.
   *
   * @return the version
   */
  public String getVersion() {
    return version;
  }

  /**
   * Gets the domain.
   *
   * Domain information.
   *
   * @return the domain
   */
  public Domain getDomain() {
    return domain;
  }

  /**
   * Gets the publishedByUserIamId.
   *
   * IAM ID of the user who published the data product.
   *
   * @return the publishedByUserIamId
   */
  public String getPublishedByUserIamId() {
    return publishedByUserIamId;
  }

  /**
   * Gets the publishedAt.
   *
   * Timestamp when the data product was published.
   *
   * @return the publishedAt
   */
  public Date getPublishedAt() {
    return publishedAt;
  }

  /**
   * Gets the isRestricted.
   *
   * Indicates if the data product is restricted.
   *
   * @return the isRestricted
   */
  public Boolean isIsRestricted() {
    return isRestricted;
  }

  /**
   * Gets the latestRelease.
   *
   * Summary of Data Product Version object.
   *
   * @return the latestRelease
   */
  public DataProductVersionSummary getLatestRelease() {
    return latestRelease;
  }

  /**
   * Gets the drafts.
   *
   * List of draft summaries of this data product.
   *
   * @return the drafts
   */
  public List<DataProductVersionSummary> getDrafts() {
    return drafts;
  }
}

