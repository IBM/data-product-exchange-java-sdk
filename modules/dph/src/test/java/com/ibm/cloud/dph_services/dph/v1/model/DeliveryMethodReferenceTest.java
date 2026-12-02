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

import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodReference;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DeliveryMethodReference model.
 */
public class DeliveryMethodReferenceTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDeliveryMethodReference() throws Throwable {
    DeliveryMethodReference deliveryMethodReferenceModel = new DeliveryMethodReference.Builder()
      .id("a1b2c3d4-e5f6-7890-abcd-ef1234567890")
      .resourceKey("delivery_method_resource_key")
      .build();
    assertEquals(deliveryMethodReferenceModel.id(), "a1b2c3d4-e5f6-7890-abcd-ef1234567890");
    assertEquals(deliveryMethodReferenceModel.resourceKey(), "delivery_method_resource_key");

    String json = TestUtilities.serialize(deliveryMethodReferenceModel);

    DeliveryMethodReference deliveryMethodReferenceModelNew = TestUtilities.deserialize(json, DeliveryMethodReference.class);
    assertTrue(deliveryMethodReferenceModelNew instanceof DeliveryMethodReference);
    assertEquals(deliveryMethodReferenceModelNew.id(), "a1b2c3d4-e5f6-7890-abcd-ef1234567890");
    assertEquals(deliveryMethodReferenceModelNew.resourceKey(), "delivery_method_resource_key");
  }
}