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
 * The model for Asset list aggregation object details.
 */
public class AssetListAggregationGroup extends GenericModel {

  protected String type;
  protected AssetListAggregationGroupValue value;

  protected AssetListAggregationGroup() { }

  /**
   * Gets the type.
   *
   * Parameter indicates the keys in the assetlist resource getting grouped.
   *
   * @return the type
   */
  public String getType() {
    return type;
  }

  /**
   * Gets the value.
   *
   * The properties of an asset list aggregation grouping value. Either an asset reference, or an access control
   * object2.
   *
   * @return the value
   */
  public AssetListAggregationGroupValue getValue() {
    return value;
  }
}

