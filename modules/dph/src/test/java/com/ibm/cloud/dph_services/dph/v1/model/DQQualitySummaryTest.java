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
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQQualitySummary model.
 */
public class DQQualitySummaryTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQQualitySummary() throws Throwable {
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

    String json = TestUtilities.serialize(dqQualitySummaryModel);

    DQQualitySummary dqQualitySummaryModelNew = TestUtilities.deserialize(json, DQQualitySummary.class);
    assertTrue(dqQualitySummaryModelNew instanceof DQQualitySummary);
    assertEquals(dqQualitySummaryModelNew.status(), "fail");
    assertEquals(dqQualitySummaryModelNew.totalChecks(), Long.valueOf("8"));
    assertEquals(dqQualitySummaryModelNew.passedChecks(), Long.valueOf("6"));
    assertEquals(dqQualitySummaryModelNew.failedChecks(), Long.valueOf("2"));
    assertEquals(dqQualitySummaryModelNew.errorChecks(), Long.valueOf("0"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQQualitySummaryError() throws Throwable {
    new DQQualitySummary.Builder().build();
  }

}