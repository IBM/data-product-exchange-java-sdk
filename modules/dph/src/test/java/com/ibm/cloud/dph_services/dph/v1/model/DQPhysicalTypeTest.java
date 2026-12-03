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

import com.ibm.cloud.dph_services.dph.v1.model.DQPhysicalType;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQPhysicalType model.
 */
public class DQPhysicalTypeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQPhysicalType() throws Throwable {
    DQPhysicalType dqPhysicalTypeModel = new DQPhysicalType.Builder()
      .expected("table")
      .actual("table")
      .status("pass")
      .build();
    assertEquals(dqPhysicalTypeModel.expected(), "table");
    assertEquals(dqPhysicalTypeModel.actual(), "table");
    assertEquals(dqPhysicalTypeModel.status(), "pass");

    String json = TestUtilities.serialize(dqPhysicalTypeModel);

    DQPhysicalType dqPhysicalTypeModelNew = TestUtilities.deserialize(json, DQPhysicalType.class);
    assertTrue(dqPhysicalTypeModelNew instanceof DQPhysicalType);
    assertEquals(dqPhysicalTypeModelNew.expected(), "table");
    assertEquals(dqPhysicalTypeModelNew.actual(), "table");
    assertEquals(dqPhysicalTypeModelNew.status(), "pass");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQPhysicalTypeError() throws Throwable {
    new DQPhysicalType.Builder().build();
  }

}