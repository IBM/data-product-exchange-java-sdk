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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Delivery method configuration item.
 */
public class DeliveryMethodConfigItem extends GenericModel {

  protected String name;
  protected Boolean enabled;
  @SerializedName("resource_key")
  protected String resourceKey;

  protected DeliveryMethodConfigItem() { }

  /**
   * Gets the name.
   *
   * The name of the delivery method.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the enabled.
   *
   * Whether the delivery method is enabled.
   *
   * @return the enabled
   */
  public Boolean isEnabled() {
    return enabled;
  }

  /**
   * Gets the resourceKey.
   *
   * The unique resource key of the delivery method.
   *
   * @return the resourceKey
   */
  public String getResourceKey() {
    return resourceKey;
  }
}

