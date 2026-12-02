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

import com.ibm.cloud.dph_services.dph.v1.model.TopDataProductsResponseModel;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the TopDataProductsResponseModel model.
 */
public class TopDataProductsResponseModelTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testTopDataProductsResponseModel() throws Throwable {
    TopDataProductsResponseModel topDataProductsResponseModelModel = new TopDataProductsResponseModel();
    assertNull(topDataProductsResponseModelModel.getName());
    assertNull(topDataProductsResponseModelModel.getDescription());
    assertNull(topDataProductsResponseModelModel.getRating());
    assertNull(topDataProductsResponseModelModel.getSize());
    assertNull(topDataProductsResponseModelModel.getVersion());
    assertNull(topDataProductsResponseModelModel.getTags());
    assertNull(topDataProductsResponseModelModel.getSubscriptions());
    assertNull(topDataProductsResponseModelModel.isIsLinkedWithSubContainer());
    assertNull(topDataProductsResponseModelModel.getAssetType());
    assertNull(topDataProductsResponseModelModel.getOriginCountry());
    assertNull(topDataProductsResponseModelModel.getTotalRatings());
    assertNull(topDataProductsResponseModelModel.getCatalogId());
    assertNull(topDataProductsResponseModelModel.getCreatedAt());
    assertNull(topDataProductsResponseModelModel.getOwnerId());
    assertNull(topDataProductsResponseModelModel.getAssetState());
    assertNull(topDataProductsResponseModelModel.getAssetAttributes());
    assertNull(topDataProductsResponseModelModel.getAssetId());
    assertNull(topDataProductsResponseModelModel.getAssetCategory());
    assertNull(topDataProductsResponseModelModel.getCreatorId());
    assertNull(topDataProductsResponseModelModel.getProductId());
    assertNull(topDataProductsResponseModelModel.isIsManagedAsset());
  }
}