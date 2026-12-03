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

import com.ibm.cloud.dph_services.dph.v1.model.ColumnInput;
import com.ibm.cloud.dph_services.dph.v1.model.ContainerReference;
import com.ibm.cloud.dph_services.dph.v1.model.EngineDetailsModel;
import com.ibm.cloud.dph_services.dph.v1.model.QueryValue;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionConnection;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionItemPropertiesConsumerInput;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the SubscriptionItemPropertiesConsumerInput model.
 */
public class SubscriptionItemPropertiesConsumerInputTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testSubscriptionItemPropertiesConsumerInput() throws Throwable {
    QueryValue queryValueModel = new QueryValue.Builder()
      .name("testString")
      .type("testString")
      .value("testString")
      .build();
    assertEquals(queryValueModel.name(), "testString");
    assertEquals(queryValueModel.type(), "testString");
    assertEquals(queryValueModel.value(), "testString");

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

    EngineDetailsModel engineDetailsModelModel = new EngineDetailsModel.Builder()
      .displayName("Iceberg Engine")
      .engineId("presto767")
      .enginePort("34567")
      .engineHost("a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud")
      .engineType("spark")
      .associatedCatalogs(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(engineDetailsModelModel.displayName(), "Iceberg Engine");
    assertEquals(engineDetailsModelModel.engineId(), "presto767");
    assertEquals(engineDetailsModelModel.enginePort(), "34567");
    assertEquals(engineDetailsModelModel.engineHost(), "a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud");
    assertEquals(engineDetailsModelModel.engineType(), "spark");
    assertEquals(engineDetailsModelModel.associatedCatalogs(), java.util.Arrays.asList("testString"));

    ColumnInput columnInputModel = new ColumnInput.Builder()
      .name("testString")
      .type("testString")
      .build();
    assertEquals(columnInputModel.name(), "testString");
    assertEquals(columnInputModel.type(), "testString");

    SubscriptionItemPropertiesConsumerInput subscriptionItemPropertiesConsumerInputModel = new SubscriptionItemPropertiesConsumerInput.Builder()
      .queryValues(java.util.Arrays.asList(queryValueModel))
      .format("avro")
      .catalog("testString")
      .schema("testString")
      .table("testString")
      .targetConnection(subscriptionConnectionModel)
      .sourceConnection(subscriptionConnectionModel)
      .engines(java.util.Arrays.asList(engineDetailsModelModel))
      .columnsInput(java.util.Arrays.asList(columnInputModel))
      .dynamicProperties(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .build();
    assertEquals(subscriptionItemPropertiesConsumerInputModel.queryValues(), java.util.Arrays.asList(queryValueModel));
    assertEquals(subscriptionItemPropertiesConsumerInputModel.format(), "avro");
    assertEquals(subscriptionItemPropertiesConsumerInputModel.catalog(), "testString");
    assertEquals(subscriptionItemPropertiesConsumerInputModel.schema(), "testString");
    assertEquals(subscriptionItemPropertiesConsumerInputModel.table(), "testString");
    assertEquals(subscriptionItemPropertiesConsumerInputModel.targetConnection(), subscriptionConnectionModel);
    assertEquals(subscriptionItemPropertiesConsumerInputModel.sourceConnection(), subscriptionConnectionModel);
    assertEquals(subscriptionItemPropertiesConsumerInputModel.engines(), java.util.Arrays.asList(engineDetailsModelModel));
    assertEquals(subscriptionItemPropertiesConsumerInputModel.columnsInput(), java.util.Arrays.asList(columnInputModel));
    assertEquals(subscriptionItemPropertiesConsumerInputModel.dynamicProperties(), java.util.Collections.singletonMap("anyKey", "anyValue"));

    String json = TestUtilities.serialize(subscriptionItemPropertiesConsumerInputModel);

    SubscriptionItemPropertiesConsumerInput subscriptionItemPropertiesConsumerInputModelNew = TestUtilities.deserialize(json, SubscriptionItemPropertiesConsumerInput.class);
    assertTrue(subscriptionItemPropertiesConsumerInputModelNew instanceof SubscriptionItemPropertiesConsumerInput);
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.format(), "avro");
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.catalog(), "testString");
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.schema(), "testString");
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.table(), "testString");
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.targetConnection().toString(), subscriptionConnectionModel.toString());
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.sourceConnection().toString(), subscriptionConnectionModel.toString());
    assertEquals(subscriptionItemPropertiesConsumerInputModelNew.dynamicProperties().toString(), java.util.Collections.singletonMap("anyKey", "anyValue").toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testSubscriptionItemPropertiesConsumerInputError() throws Throwable {
    new SubscriptionItemPropertiesConsumerInput.Builder().build();
  }

}