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

import com.ibm.cloud.dph_services.dph.v1.model.DQColumnsSummary;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQColumnsSummary model.
 */
public class DQColumnsSummaryTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQColumnsSummary() throws Throwable {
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

    String json = TestUtilities.serialize(dqColumnsSummaryModel);

    DQColumnsSummary dqColumnsSummaryModelNew = TestUtilities.deserialize(json, DQColumnsSummary.class);
    assertTrue(dqColumnsSummaryModelNew instanceof DQColumnsSummary);
    assertEquals(dqColumnsSummaryModelNew.expectedCount(), Long.valueOf("6"));
    assertEquals(dqColumnsSummaryModelNew.actualCount(), Long.valueOf("6"));
    assertEquals(dqColumnsSummaryModelNew.matchedCount(), Long.valueOf("5"));
    assertEquals(dqColumnsSummaryModelNew.missingCount(), Long.valueOf("1"));
    assertEquals(dqColumnsSummaryModelNew.unexpectedCount(), Long.valueOf("1"));
  }
}