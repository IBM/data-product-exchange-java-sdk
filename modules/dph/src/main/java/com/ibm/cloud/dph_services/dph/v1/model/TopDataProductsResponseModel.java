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
 * The top data products response model.
 */
public class TopDataProductsResponseModel extends GenericModel {

  protected String name;
  protected String description;
  protected Long rating;
  protected Long size;
  protected Long version;
  protected List<String> tags;
  protected Long subscriptions;
  @SerializedName("is_linked_with_sub_container")
  protected Boolean isLinkedWithSubContainer;
  @SerializedName("asset_type")
  protected String assetType;
  @SerializedName("origin_country")
  protected String originCountry;
  @SerializedName("total_ratings")
  protected Long totalRatings;
  @SerializedName("catalog_id")
  protected String catalogId;
  @SerializedName("created_at")
  protected Date createdAt;
  @SerializedName("owner_id")
  protected String ownerId;
  @SerializedName("asset_state")
  protected String assetState;
  @SerializedName("asset_attributes")
  protected List<String> assetAttributes;
  @SerializedName("asset_id")
  protected String assetId;
  @SerializedName("asset_category")
  protected String assetCategory;
  @SerializedName("creator_id")
  protected String creatorId;
  @SerializedName("product_id")
  protected String productId;
  @SerializedName("is_managed_asset")
  protected Boolean isManagedAsset;

  protected TopDataProductsResponseModel() { }

  /**
   * Gets the name.
   *
   * The name of the data product.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the description.
   *
   * The description of the data product.
   *
   * @return the description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Gets the rating.
   *
   * The rating of the data product.
   *
   * @return the rating
   */
  public Long getRating() {
    return rating;
  }

  /**
   * Gets the size.
   *
   * The size of the data product.
   *
   * @return the size
   */
  public Long getSize() {
    return size;
  }

  /**
   * Gets the version.
   *
   * The version of the data product asset.
   *
   * @return the version
   */
  public Long getVersion() {
    return version;
  }

  /**
   * Gets the tags.
   *
   * Tags associated with the data product.
   *
   * @return the tags
   */
  public List<String> getTags() {
    return tags;
  }

  /**
   * Gets the subscriptions.
   *
   * The number of times that the data product has been subscribed to.
   *
   * @return the subscriptions
   */
  public Long getSubscriptions() {
    return subscriptions;
  }

  /**
   * Gets the isLinkedWithSubContainer.
   *
   * Whether or not the data product is linked with a sub-container.
   *
   * @return the isLinkedWithSubContainer
   */
  public Boolean isIsLinkedWithSubContainer() {
    return isLinkedWithSubContainer;
  }

  /**
   * Gets the assetType.
   *
   * The asset type of the data product.
   *
   * @return the assetType
   */
  public String getAssetType() {
    return assetType;
  }

  /**
   * Gets the originCountry.
   *
   * The origin country of the data product.
   *
   * @return the originCountry
   */
  public String getOriginCountry() {
    return originCountry;
  }

  /**
   * Gets the totalRatings.
   *
   * The total ratings of the data product.
   *
   * @return the totalRatings
   */
  public Long getTotalRatings() {
    return totalRatings;
  }

  /**
   * Gets the catalogId.
   *
   * The catalog to which the data product belongs.
   *
   * @return the catalogId
   */
  public String getCatalogId() {
    return catalogId;
  }

  /**
   * Gets the createdAt.
   *
   * The creation date time of the data product.
   *
   * @return the createdAt
   */
  public Date getCreatedAt() {
    return createdAt;
  }

  /**
   * Gets the ownerId.
   *
   * The id of the owner of the data product.
   *
   * @return the ownerId
   */
  public String getOwnerId() {
    return ownerId;
  }

  /**
   * Gets the assetState.
   *
   * The state of the data product asset.
   *
   * @return the assetState
   */
  public String getAssetState() {
    return assetState;
  }

  /**
   * Gets the assetAttributes.
   *
   * The attributes of the data product asset.
   *
   * @return the assetAttributes
   */
  public List<String> getAssetAttributes() {
    return assetAttributes;
  }

  /**
   * Gets the assetId.
   *
   * The id of the data product version asset.
   *
   * @return the assetId
   */
  public String getAssetId() {
    return assetId;
  }

  /**
   * Gets the assetCategory.
   *
   * The category of the data product asset.
   *
   * @return the assetCategory
   */
  public String getAssetCategory() {
    return assetCategory;
  }

  /**
   * Gets the creatorId.
   *
   * The id of the creator of the data product.
   *
   * @return the creatorId
   */
  public String getCreatorId() {
    return creatorId;
  }

  /**
   * Gets the productId.
   *
   * The id of the data product.
   *
   * @return the productId
   */
  public String getProductId() {
    return productId;
  }

  /**
   * Gets the isManagedAsset.
   *
   * Whether the data product is a managed asset.
   *
   * @return the isManagedAsset
   */
  public Boolean isIsManagedAsset() {
    return isManagedAsset;
  }
}

