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

import com.ibm.cloud.dph_services.dph.v1.model.DQSchemaSummary;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQSchemaSummary model.
 */
public class DQSchemaSummaryTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQSchemaSummary() throws Throwable {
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

    String json = TestUtilities.serialize(dqSchemaSummaryModel);

    DQSchemaSummary dqSchemaSummaryModelNew = TestUtilities.deserialize(json, DQSchemaSummary.class);
    assertTrue(dqSchemaSummaryModelNew instanceof DQSchemaSummary);
    assertEquals(dqSchemaSummaryModelNew.status(), "fail");
    assertEquals(dqSchemaSummaryModelNew.totalAssets(), Long.valueOf("2"));
    assertEquals(dqSchemaSummaryModelNew.passedAssets(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModelNew.failedAssets(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModelNew.missingAssetsCount(), Long.valueOf("0"));
    assertEquals(dqSchemaSummaryModelNew.totalColumns(), Long.valueOf("12"));
    assertEquals(dqSchemaSummaryModelNew.passedColumns(), Long.valueOf("10"));
    assertEquals(dqSchemaSummaryModelNew.failedColumns(), Long.valueOf("2"));
    assertEquals(dqSchemaSummaryModelNew.missingColumnsCount(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModelNew.typeMismatchCount(), Long.valueOf("1"));
    assertEquals(dqSchemaSummaryModelNew.unexpectedColumnsCount(), Long.valueOf("1"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQSchemaSummaryError() throws Throwable {
    new DQSchemaSummary.Builder().build();
  }

}