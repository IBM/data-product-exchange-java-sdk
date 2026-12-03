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

import com.ibm.cloud.dph_services.dph.v1.model.DQCheckResult;
import com.ibm.cloud.dph_services.dph.v1.model.DQDataset;
import com.ibm.cloud.dph_services.dph.v1.model.DQJob;
import com.ibm.cloud.dph_services.dph.v1.model.DQJobRun;
import com.ibm.cloud.dph_services.dph.v1.model.DQLogEntry;
import com.ibm.cloud.dph_services.dph.v1.model.DQRule;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQCheckResult model.
 */
public class DQCheckResultTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQCheckResult() throws Throwable {
    DQDataset dqDatasetModel = new DQDataset.Builder()
      .name("BNFT_PKG_PRCP")
      .assetId("019fd636-3693-453c-b857-ad857ddc9642")
      .field("CLAIM_ID")
      .build();
    assertEquals(dqDatasetModel.name(), "BNFT_PKG_PRCP");
    assertEquals(dqDatasetModel.assetId(), "019fd636-3693-453c-b857-ad857ddc9642");
    assertEquals(dqDatasetModel.field(), "CLAIM_ID");

    DQJobRun dqJobRunModel = new DQJobRun.Builder()
      .id("run-67890")
      .state("completed")
      .build();
    assertEquals(dqJobRunModel.id(), "run-67890");
    assertEquals(dqJobRunModel.state(), "completed");

    DQJob dqJobModel = new DQJob.Builder()
      .id("job-12345")
      .run(dqJobRunModel)
      .build();
    assertEquals(dqJobModel.id(), "job-12345");
    assertEquals(dqJobModel.run(), dqJobRunModel);

    DQRule dqRuleModel = new DQRule.Builder()
      .id("9e1c1ecb-5122-4dab-95ff-cf8c7f45261a")
      .name("test sql id 2")
      .job(dqJobModel)
      .build();
    assertEquals(dqRuleModel.id(), "9e1c1ecb-5122-4dab-95ff-cf8c7f45261a");
    assertEquals(dqRuleModel.name(), "test sql id 2");
    assertEquals(dqRuleModel.job(), dqJobModel);

    DQLogEntry dqLogEntryModel = new DQLogEntry.Builder()
      .level("error")
      .message("CDIWC6540E: Unexpected response from external service call")
      .timestamp(DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"))
      .build();
    assertEquals(dqLogEntryModel.level(), "error");
    assertEquals(dqLogEntryModel.message(), "CDIWC6540E: Unexpected response from external service call");
    assertEquals(dqLogEntryModel.timestamp(), DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"));

    DQCheckResult dqCheckResultModel = new DQCheckResult.Builder()
      .dataset(dqDatasetModel)
      .dataQualityRule(dqRuleModel)
      .status("error")
      .failedRecordCount(Long.valueOf("42"))
      .testedRecordCount(Long.valueOf("10000"))
      .passedRecordCount(Long.valueOf("10000"))
      .runBy("testString")
      .logs(java.util.Arrays.asList(dqLogEntryModel))
      .start(DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"))
      .end(DateUtils.parseAsDateTime("2026-01-15T09:18:27.161Z"))
      .build();
    assertEquals(dqCheckResultModel.dataset(), dqDatasetModel);
    assertEquals(dqCheckResultModel.dataQualityRule(), dqRuleModel);
    assertEquals(dqCheckResultModel.status(), "error");
    assertEquals(dqCheckResultModel.failedRecordCount(), Long.valueOf("42"));
    assertEquals(dqCheckResultModel.testedRecordCount(), Long.valueOf("10000"));
    assertEquals(dqCheckResultModel.passedRecordCount(), Long.valueOf("10000"));
    assertEquals(dqCheckResultModel.runBy(), "testString");
    assertEquals(dqCheckResultModel.logs(), java.util.Arrays.asList(dqLogEntryModel));
    assertEquals(dqCheckResultModel.start(), DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"));
    assertEquals(dqCheckResultModel.end(), DateUtils.parseAsDateTime("2026-01-15T09:18:27.161Z"));

    String json = TestUtilities.serialize(dqCheckResultModel);

    DQCheckResult dqCheckResultModelNew = TestUtilities.deserialize(json, DQCheckResult.class);
    assertTrue(dqCheckResultModelNew instanceof DQCheckResult);
    assertEquals(dqCheckResultModelNew.dataset().toString(), dqDatasetModel.toString());
    assertEquals(dqCheckResultModelNew.dataQualityRule().toString(), dqRuleModel.toString());
    assertEquals(dqCheckResultModelNew.status(), "error");
    assertEquals(dqCheckResultModelNew.failedRecordCount(), Long.valueOf("42"));
    assertEquals(dqCheckResultModelNew.testedRecordCount(), Long.valueOf("10000"));
    assertEquals(dqCheckResultModelNew.passedRecordCount(), Long.valueOf("10000"));
    assertEquals(dqCheckResultModelNew.runBy(), "testString");
    assertEquals(dqCheckResultModelNew.start(), DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"));
    assertEquals(dqCheckResultModelNew.end(), DateUtils.parseAsDateTime("2026-01-15T09:18:27.161Z"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQCheckResultError() throws Throwable {
    new DQCheckResult.Builder().build();
  }

}