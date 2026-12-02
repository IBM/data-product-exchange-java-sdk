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
 * List of all subscriptions with one state.
 */
public class SubscriptionListModalItem extends GenericModel {

  protected String id;
  @SerializedName("created_at")
  protected Date createdAt;
  protected String name;
  protected Boolean archived;
  protected String owner;
  @SerializedName("product_id")
  protected String productId;
  @SerializedName("asset_list_items")
  protected List<SubscriptionListAssetListItem> assetListItems;

  protected SubscriptionListModalItem() { }

  /**
   * Gets the id.
   *
   * ID of the asset.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the createdAt.
   *
   * Date and time of asset creation.
   *
   * @return the createdAt
   */
  public Date getCreatedAt() {
    return createdAt;
  }

  /**
   * Gets the name.
   *
   * Name of the asset.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the archived.
   *
   * Flag indicating if the asset is archived.
   *
   * @return the archived
   */
  public Boolean isArchived() {
    return archived;
  }

  /**
   * Gets the owner.
   *
   * Owner of the asset.
   *
   * @return the owner
   */
  public String getOwner() {
    return owner;
  }

  /**
   * Gets the productId.
   *
   * Product ID of the asset.
   *
   * @return the productId
   */
  public String getProductId() {
    return productId;
  }

  /**
   * Gets the assetListItems.
   *
   * List of asset items included in the subscription when include_item_properties is true.
   *
   * @return the assetListItems
   */
  public List<SubscriptionListAssetListItem> getAssetListItems() {
    return assetListItems;
  }
}

