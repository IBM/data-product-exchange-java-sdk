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

import com.ibm.cloud.dph_services.dph.v1.model.ContainerReference;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionConnection;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the SubscriptionConnection model.
 */
public class SubscriptionConnectionTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testSubscriptionConnection() throws Throwable {
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();
    assertEquals(containerReferenceModel.id(), "d29c42eb-7100-4b7a-8257-c196dbcca1cd");
    assertEquals(containerReferenceModel.type(), "catalog");

    SubscriptionConnection subscriptionConnectionModel = new SubscriptionConnection.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .connectionProperties(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .build();
    assertEquals(subscriptionConnectionModel.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(subscriptionConnectionModel.name(), "testString");
    assertEquals(subscriptionConnectionModel.container(), containerReferenceModel);
    assertEquals(subscriptionConnectionModel.connectionProperties(), java.util.Collections.singletonMap("anyKey", "anyValue"));

    String json = TestUtilities.serialize(subscriptionConnectionModel);

    SubscriptionConnection subscriptionConnectionModelNew = TestUtilities.deserialize(json, SubscriptionConnection.class);
    assertTrue(subscriptionConnectionModelNew instanceof SubscriptionConnection);
    assertEquals(subscriptionConnectionModelNew.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(subscriptionConnectionModelNew.name(), "testString");
    assertEquals(subscriptionConnectionModelNew.container().toString(), containerReferenceModel.toString());
    assertEquals(subscriptionConnectionModelNew.connectionProperties().toString(), java.util.Collections.singletonMap("anyKey", "anyValue").toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testSubscriptionConnectionError() throws Throwable {
    new SubscriptionConnection.Builder().build();
  }

}