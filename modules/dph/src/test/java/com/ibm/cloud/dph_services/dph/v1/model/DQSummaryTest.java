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

import com.ibm.cloud.dph_services.dph.v1.model.DQQualitySummary;
import com.ibm.cloud.dph_services.dph.v1.model.DQSchemaSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DQSummary;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQSummary model.
 */
public class DQSummaryTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQSummary() throws Throwable {
    DQSchemaSummary dqSchemaSummaryModel = new DQSchemaSummary.Builder()
      .status("fail")
      .totalAssets(Long.valueOf("2"))
      .passedAssets(Long.valueOf("1"))
      .failedAssets(Long.valueOf("1"))
      .missingAssetsCount(Long.valueOf("0"))
      .totalColumns(Long.valueOf("12"))
      .passedColumns(Long.valueOf("10"))
      .failedColumns(Long.valueOf("2"))
      .missingColumnsCount(Long.valueOf("1"))
      .typeMismatchCount(Long.valueOf("1"))
      .unexpectedColumnsCount(Long.valueOf("1"))
      .build();
    assertEquals(dqSchemaSummaryModel.status(), "fail");
    assertEquals(dqSchemaSummaryModel.totalAssets(), Long.valueOf("2"));
    assertEquals(dqSchemaSummaryModel.passedAssets(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModel.failedAssets(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModel.missingAssetsCount(), Long.valueOf("0"));
    assertEquals(dqSchemaSummaryModel.totalColumns(), Long.valueOf("12"));
    assertEquals(dqSchemaSummaryModel.passedColumns(), Long.valueOf("10"));
    assertEquals(dqSchemaSummaryModel.failedColumns(), Long.valueOf("2"));
    assertEquals(dqSchemaSummaryModel.missingColumnsCount(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModel.typeMismatchCount(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModel.unexpectedColumnsCount(), Long.valueOf("1"));

    DQQualitySummary dqQualitySummaryModel = new DQQualitySummary.Builder()
      .status("fail")
      .totalChecks(Long.valueOf("8"))
      .passedChecks(Long.valueOf("6"))
      .failedChecks(Long.valueOf("2"))
      .errorChecks(Long.valueOf("0"))
      .build();
    assertEquals(dqQualitySummaryModel.status(), "fail");
    assertEquals(dqQualitySummaryModel.totalChecks(), Long.valueOf("8"));
    assertEquals(dqQualitySummaryModel.passedChecks(), Long.valueOf("6"));
    assertEquals(dqQualitySummaryModel.failedChecks(), Long.valueOf("2"));
    assertEquals(dqQualitySummaryModel.errorChecks(), Long.valueOf("0"));

    DQSummary dqSummaryModel = new DQSummary.Builder()
      .status("fail")
      .schemaValidation(dqSchemaSummaryModel)
      .dataQuality(dqQualitySummaryModel)
      .build();
    assertEquals(dqSummaryModel.status(), "fail");
    assertEquals(dqSummaryModel.schemaValidation(), dqSchemaSummaryModel);
    assertEquals(dqSummaryModel.dataQuality(), dqQualitySummaryModel);

    String json = TestUtilities.serialize(dqSummaryModel);

    DQSummary dqSummaryModelNew = TestUtilities.deserialize(json, DQSummary.class);
    assertTrue(dqSummaryModelNew instanceof DQSummary);
    assertEquals(dqSummaryModelNew.status(), "fail");
    assertEquals(dqSummaryModelNew.schemaValidation().toString(), dqSchemaSummaryModel.toString());
    assertEquals(dqSummaryModelNew.dataQuality().toString(), dqQualitySummaryModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQSummaryError() throws Throwable {
    new DQSummary.Builder().build();
  }

}