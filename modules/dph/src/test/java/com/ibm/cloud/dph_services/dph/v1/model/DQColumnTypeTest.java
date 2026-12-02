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

import com.ibm.cloud.dph_services.dph.v1.model.DQColumnType;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQColumnType model.
 */
public class DQColumnTypeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQColumnType() throws Throwable {
    DQColumnType dqColumnTypeModel = new DQColumnType.Builder()
      .expectedLogicalType("string")
      .actualLogicalType("string")
      .expectedPhysicalType("VARCHAR(36)")
      .actualPhysicalType("VARCHAR(36)")
      .status("pass")
      .build();
    assertEquals(dqColumnTypeModel.expectedLogicalType(), "string");
    assertEquals(dqColumnTypeModel.actualLogicalType(), "string");
    assertEquals(dqColumnTypeModel.expectedPhysicalType(), "VARCHAR(36)");
    assertEquals(dqColumnTypeModel.actualPhysicalType(), "VARCHAR(36)");
    assertEquals(dqColumnTypeModel.status(), "pass");

    String json = TestUtilities.serialize(dqColumnTypeModel);

    DQColumnType dqColumnTypeModelNew = TestUtilities.deserialize(json, DQColumnType.class);
    assertTrue(dqColumnTypeModelNew instanceof DQColumnType);
    assertEquals(dqColumnTypeModelNew.expectedLogicalType(), "string");
    assertEquals(dqColumnTypeModelNew.actualLogicalType(), "string");
    assertEquals(dqColumnTypeModelNew.expectedPhysicalType(), "VARCHAR(36)");
    assertEquals(dqColumnTypeModelNew.actualPhysicalType(), "VARCHAR(36)");
    assertEquals(dqColumnTypeModelNew.status(), "pass");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQColumnTypeError() throws Throwable {
    new DQColumnType.Builder().build();
  }

}