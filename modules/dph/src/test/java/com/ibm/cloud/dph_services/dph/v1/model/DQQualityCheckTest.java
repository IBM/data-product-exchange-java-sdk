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

import com.ibm.cloud.dph_services.dph.v1.model.DQCheckResultDetails;
import com.ibm.cloud.dph_services.dph.v1.model.DQJob;
import com.ibm.cloud.dph_services.dph.v1.model.DQJobRun;
import com.ibm.cloud.dph_services.dph.v1.model.DQQualityCheck;
import com.ibm.cloud.dph_services.dph.v1.model.DQRule;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQQualityCheck model.
 */
public class DQQualityCheckTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQQualityCheck() throws Throwable {
    DQCheckResultDetails dqCheckResultDetailsModel = new DQCheckResultDetails.Builder()
      .testedRecordCount(Long.valueOf("1500000"))
      .passedRecordCount(Long.valueOf("1500000"))
      .failedRecordCount(Long.valueOf("0"))
      .failurePercentage(Double.valueOf("0.0"))
      .status("pass")
      .build();
    assertEquals(dqCheckResultDetailsModel.testedRecordCount(), Long.valueOf("1500000"));
    assertEquals(dqCheckResultDetailsModel.passedRecordCount(), Long.valueOf("1500000"));
    assertEquals(dqCheckResultDetailsModel.failedRecordCount(), Long.valueOf("0"));
    assertEquals(dqCheckResultDetailsModel.failurePercentage(), Double.valueOf("0.0"));
    assertEquals(dqCheckResultDetailsModel.status(), "pass");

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

    DQQualityCheck dqQualityCheckModel = new DQQualityCheck.Builder()
      .id("chk-ord-id-not-empty")
      .name("Order ID cannot be blank")
      .type("library")
      .dimension("completeness")
      .metric("nullValues")
      .query("SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0")
      .mustBe(Double.valueOf("0"))
      .mustNotBe(Double.valueOf("72.5"))
      .mustBeGreaterThan(Double.valueOf("1000000"))
      .mustBeGreaterOrEqualTo(Double.valueOf("72.5"))
      .mustBeLessThan(Double.valueOf("72.5"))
      .mustBeLessOrEqualTo(Double.valueOf("72.5"))
      .mustBeBetween(java.util.Arrays.asList(Double.valueOf("72.5")))
      .mustNotBeBetween(java.util.Arrays.asList(Double.valueOf("72.5")))
      .businessImpact("High")
      .severity("critical")
      .unit("rows")
      .results(dqCheckResultDetailsModel)
      .dataQualityRule(dqRuleModel)
      .build();
    assertEquals(dqQualityCheckModel.id(), "chk-ord-id-not-empty");
    assertEquals(dqQualityCheckModel.name(), "Order ID cannot be blank");
    assertEquals(dqQualityCheckModel.type(), "library");
    assertEquals(dqQualityCheckModel.dimension(), "completeness");
    assertEquals(dqQualityCheckModel.metric(), "nullValues");
    assertEquals(dqQualityCheckModel.query(), "SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0");
    assertEquals(dqQualityCheckModel.mustBe(), Double.valueOf("0"));
    assertEquals(dqQualityCheckModel.mustNotBe(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModel.mustBeGreaterThan(), Double.valueOf("1000000"));
    assertEquals(dqQualityCheckModel.mustBeGreaterOrEqualTo(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModel.mustBeLessThan(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModel.mustBeLessOrEqualTo(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModel.mustBeBetween(), java.util.Arrays.asList(Double.valueOf("72.5")));
    assertEquals(dqQualityCheckModel.mustNotBeBetween(), java.util.Arrays.asList(Double.valueOf("72.5")));
    assertEquals(dqQualityCheckModel.businessImpact(), "High");
    assertEquals(dqQualityCheckModel.severity(), "critical");
    assertEquals(dqQualityCheckModel.unit(), "rows");
    assertEquals(dqQualityCheckModel.results(), dqCheckResultDetailsModel);
    assertEquals(dqQualityCheckModel.dataQualityRule(), dqRuleModel);

    String json = TestUtilities.serialize(dqQualityCheckModel);

    DQQualityCheck dqQualityCheckModelNew = TestUtilities.deserialize(json, DQQualityCheck.class);
    assertTrue(dqQualityCheckModelNew instanceof DQQualityCheck);
    assertEquals(dqQualityCheckModelNew.id(), "chk-ord-id-not-empty");
    assertEquals(dqQualityCheckModelNew.name(), "Order ID cannot be blank");
    assertEquals(dqQualityCheckModelNew.type(), "library");
    assertEquals(dqQualityCheckModelNew.dimension(), "completeness");
    assertEquals(dqQualityCheckModelNew.metric(), "nullValues");
    assertEquals(dqQualityCheckModelNew.query(), "SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0");
    assertEquals(dqQualityCheckModelNew.mustBe(), Double.valueOf("0"));
    assertEquals(dqQualityCheckModelNew.mustNotBe(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModelNew.mustBeGreaterThan(), Double.valueOf("1000000"));
    assertEquals(dqQualityCheckModelNew.mustBeGreaterOrEqualTo(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModelNew.mustBeLessThan(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModelNew.mustBeLessOrEqualTo(), Double.valueOf("72.5"));
    assertEquals(dqQualityCheckModelNew.businessImpact(), "High");
    assertEquals(dqQualityCheckModelNew.severity(), "critical");
    assertEquals(dqQualityCheckModelNew.unit(), "rows");
    assertEquals(dqQualityCheckModelNew.results().toString(), dqCheckResultDetailsModel.toString());
    assertEquals(dqQualityCheckModelNew.dataQualityRule().toString(), dqRuleModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQQualityCheckError() throws Throwable {
    new DQQualityCheck.Builder().build();
  }

}