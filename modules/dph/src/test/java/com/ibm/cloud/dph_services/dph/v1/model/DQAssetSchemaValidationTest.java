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

import com.ibm.cloud.dph_services.dph.v1.model.DQAssetSchemaValidation;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnsSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DQPhysicalType;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQAssetSchemaValidation model.
 */
public class DQAssetSchemaValidationTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQAssetSchemaValidation() throws Throwable {
    DQPhysicalType dqPhysicalTypeModel = new DQPhysicalType.Builder()
      .expected("table")
      .actual("table")
      .status("pass")
      .build();
    assertEquals(dqPhysicalTypeModel.expected(), "table");
    assertEquals(dqPhysicalTypeModel.actual(), "table");
    assertEquals(dqPhysicalTypeModel.status(), "pass");

    DQColumnsSummary dqColumnsSummaryModel = new DQColumnsSummary.Builder()
      .expectedCount(Long.valueOf("6"))
      .actualCount(Long.valueOf("6"))
      .matchedCount(Long.valueOf("5"))
      .missingCount(Long.valueOf("1"))
      .unexpectedCount(Long.valueOf("1"))
      .build();
    assertEquals(dqColumnsSummaryModel.expectedCount(), Long.valueOf("6"));
    assertEquals(dqColumnsSummaryModel.actualCount(), Long.valueOf("6"));
    assertEquals(dqColumnsSummaryModel.matchedCount(), Long.valueOf("5"));
    assertEquals(dqColumnsSummaryModel.missingCount(), Long.valueOf("1"));
    assertEquals(dqColumnsSummaryModel.unexpectedCount(), Long.valueOf("1"));

    DQAssetSchemaValidation dqAssetSchemaValidationModel = new DQAssetSchemaValidation.Builder()
      .status("fail")
      .exists(true)
      .physicalType(dqPhysicalTypeModel)
      .columnsSummary(dqColumnsSummaryModel)
      .missingColumns(java.util.Arrays.asList("testString"))
      .unexpectedColumns(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(dqAssetSchemaValidationModel.status(), "fail");
    assertEquals(dqAssetSchemaValidationModel.exists(), Boolean.valueOf(true));
    assertEquals(dqAssetSchemaValidationModel.physicalType(), dqPhysicalTypeModel);
    assertEquals(dqAssetSchemaValidationModel.columnsSummary(), dqColumnsSummaryModel);
    assertEquals(dqAssetSchemaValidationModel.missingColumns(), java.util.Arrays.asList("testString"));
    assertEquals(dqAssetSchemaValidationModel.unexpectedColumns(), java.util.Arrays.asList("testString"));

    String json = TestUtilities.serialize(dqAssetSchemaValidationModel);

    DQAssetSchemaValidation dqAssetSchemaValidationModelNew = TestUtilities.deserialize(json, DQAssetSchemaValidation.class);
    assertTrue(dqAssetSchemaValidationModelNew instanceof DQAssetSchemaValidation);
    assertEquals(dqAssetSchemaValidationModelNew.status(), "fail");
    assertEquals(dqAssetSchemaValidationModelNew.exists(), Boolean.valueOf(true));
    assertEquals(dqAssetSchemaValidationModelNew.physicalType().toString(), dqPhysicalTypeModel.toString());
    assertEquals(dqAssetSchemaValidationModelNew.columnsSummary().toString(), dqColumnsSummaryModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQAssetSchemaValidationError() throws Throwable {
    new DQAssetSchemaValidation.Builder().build();
  }

}