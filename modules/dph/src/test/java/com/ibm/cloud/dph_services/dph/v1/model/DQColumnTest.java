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
import com.ibm.cloud.dph_services.dph.v1.model.DQColumn;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnPrimaryKey;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnRequired;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnSchemaValidation;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnType;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnUnique;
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
 * Unit test class for the DQColumn model.
 */
public class DQColumnTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQColumn() throws Throwable {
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

    DQColumnRequired dqColumnRequiredModel = new DQColumnRequired.Builder()
      .expectedRequired(true)
      .actualNullable(false)
      .nullCount(Long.valueOf("0"))
      .status("pass")
      .build();
    assertEquals(dqColumnRequiredModel.expectedRequired(), Boolean.valueOf(true));
    assertEquals(dqColumnRequiredModel.actualNullable(), Boolean.valueOf(false));
    assertEquals(dqColumnRequiredModel.nullCount(), Long.valueOf("0"));
    assertEquals(dqColumnRequiredModel.status(), "pass");

    DQColumnPrimaryKey dqColumnPrimaryKeyModel = new DQColumnPrimaryKey.Builder()
      .expectedPrimaryKey(true)
      .actualPrimaryKey(true)
      .expectedPosition(Long.valueOf("1"))
      .actualPosition(Long.valueOf("1"))
      .status("pass")
      .build();
    assertEquals(dqColumnPrimaryKeyModel.expectedPrimaryKey(), Boolean.valueOf(true));
    assertEquals(dqColumnPrimaryKeyModel.actualPrimaryKey(), Boolean.valueOf(true));
    assertEquals(dqColumnPrimaryKeyModel.expectedPosition(), Long.valueOf("1"));
    assertEquals(dqColumnPrimaryKeyModel.actualPosition(), Long.valueOf("1"));
    assertEquals(dqColumnPrimaryKeyModel.status(), "pass");

    DQColumnUnique dqColumnUniqueModel = new DQColumnUnique.Builder()
      .expectedUnique(true)
      .duplicateCount(Long.valueOf("0"))
      .status("pass")
      .build();
    assertEquals(dqColumnUniqueModel.expectedUnique(), Boolean.valueOf(true));
    assertEquals(dqColumnUniqueModel.duplicateCount(), Long.valueOf("0"));
    assertEquals(dqColumnUniqueModel.status(), "pass");

    DQColumnSchemaValidation dqColumnSchemaValidationModel = new DQColumnSchemaValidation.Builder()
      .status("pass")
      .exists(true)
      .type(dqColumnTypeModel)
      .required(dqColumnRequiredModel)
      .primaryKey(dqColumnPrimaryKeyModel)
      .unique(dqColumnUniqueModel)
      .build();
    assertEquals(dqColumnSchemaValidationModel.status(), "pass");
    assertEquals(dqColumnSchemaValidationModel.exists(), Boolean.valueOf(true));
    assertEquals(dqColumnSchemaValidationModel.type(), dqColumnTypeModel);
    assertEquals(dqColumnSchemaValidationModel.required(), dqColumnRequiredModel);
    assertEquals(dqColumnSchemaValidationModel.primaryKey(), dqColumnPrimaryKeyModel);
    assertEquals(dqColumnSchemaValidationModel.unique(), dqColumnUniqueModel);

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

    DQColumn dqColumnModel = new DQColumn.Builder()
      .name("order_id")
      .physicalName("ORDER_ID")
      .status("pass")
      .schemaValidation(dqColumnSchemaValidationModel)
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();
    assertEquals(dqColumnModel.name(), "order_id");
    assertEquals(dqColumnModel.physicalName(), "ORDER_ID");
    assertEquals(dqColumnModel.status(), "pass");
    assertEquals(dqColumnModel.schemaValidation(), dqColumnSchemaValidationModel);
    assertEquals(dqColumnModel.dataQualityChecks(), java.util.Arrays.asList(dqQualityCheckModel));

    String json = TestUtilities.serialize(dqColumnModel);

    DQColumn dqColumnModelNew = TestUtilities.deserialize(json, DQColumn.class);
    assertTrue(dqColumnModelNew instanceof DQColumn);
    assertEquals(dqColumnModelNew.name(), "order_id");
    assertEquals(dqColumnModelNew.physicalName(), "ORDER_ID");
    assertEquals(dqColumnModelNew.status(), "pass");
    assertEquals(dqColumnModelNew.schemaValidation().toString(), dqColumnSchemaValidationModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQColumnError() throws Throwable {
    new DQColumn.Builder().build();
  }

}