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

import com.ibm.cloud.dph_services.dph.v1.model.DQConnection;
import com.ibm.cloud.dph_services.dph.v1.model.DQServerMapping;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQServerMapping model.
 */
public class DQServerMappingTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQServerMapping() throws Throwable {
    DQConnection dqConnectionModel = new DQConnection.Builder()
      .id("e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9")
      .build();
    assertEquals(dqConnectionModel.id(), "e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9");

    DQServerMapping dqServerMappingModel = new DQServerMapping.Builder()
      .server("snowflake_1")
      .connection(dqConnectionModel)
      .build();
    assertEquals(dqServerMappingModel.server(), "snowflake_1");
    assertEquals(dqServerMappingModel.connection(), dqConnectionModel);

    String json = TestUtilities.serialize(dqServerMappingModel);

    DQServerMapping dqServerMappingModelNew = TestUtilities.deserialize(json, DQServerMapping.class);
    assertTrue(dqServerMappingModelNew instanceof DQServerMapping);
    assertEquals(dqServerMappingModelNew.server(), "snowflake_1");
    assertEquals(dqServerMappingModelNew.connection().toString(), dqConnectionModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQServerMappingError() throws Throwable {
    new DQServerMapping.Builder().build();
  }

}