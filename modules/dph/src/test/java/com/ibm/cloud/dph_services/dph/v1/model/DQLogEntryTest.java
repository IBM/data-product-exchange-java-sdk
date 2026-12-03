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

import com.ibm.cloud.dph_services.dph.v1.model.DQLogEntry;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQLogEntry model.
 */
public class DQLogEntryTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQLogEntry() throws Throwable {
    DQLogEntry dqLogEntryModel = new DQLogEntry.Builder()
      .level("error")
      .message("CDIWC6540E: Unexpected response from external service call")
      .timestamp(DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"))
      .build();
    assertEquals(dqLogEntryModel.level(), "error");
    assertEquals(dqLogEntryModel.message(), "CDIWC6540E: Unexpected response from external service call");
    assertEquals(dqLogEntryModel.timestamp(), DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"));

    String json = TestUtilities.serialize(dqLogEntryModel);

    DQLogEntry dqLogEntryModelNew = TestUtilities.deserialize(json, DQLogEntry.class);
    assertTrue(dqLogEntryModelNew instanceof DQLogEntry);
    assertEquals(dqLogEntryModelNew.level(), "error");
    assertEquals(dqLogEntryModelNew.message(), "CDIWC6540E: Unexpected response from external service call");
    assertEquals(dqLogEntryModelNew.timestamp(), DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQLogEntryError() throws Throwable {
    new DQLogEntry.Builder().build();
  }

}