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
import com.ibm.cloud.dph_services.dph.v1.model.DQCheckResult;
import com.ibm.cloud.dph_services.dph.v1.model.DQCheckResultDetails;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumn;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnPrimaryKey;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnRequired;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnSchemaValidation;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnType;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnUnique;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnsSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DQConnection;
import com.ibm.cloud.dph_services.dph.v1.model.DQContract;
import com.ibm.cloud.dph_services.dph.v1.model.DQDataAsset;
import com.ibm.cloud.dph_services.dph.v1.model.DQDataset;
import com.ibm.cloud.dph_services.dph.v1.model.DQJob;
import com.ibm.cloud.dph_services.dph.v1.model.DQJobRun;
import com.ibm.cloud.dph_services.dph.v1.model.DQLogEntry;
import com.ibm.cloud.dph_services.dph.v1.model.DQPhysicalType;
import com.ibm.cloud.dph_services.dph.v1.model.DQQualityCheck;
import com.ibm.cloud.dph_services.dph.v1.model.DQQualitySummary;
import com.ibm.cloud.dph_services.dph.v1.model.DQRule;
import com.ibm.cloud.dph_services.dph.v1.model.DQSchemaSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DQSchemaValidationResult;
import com.ibm.cloud.dph_services.dph.v1.model.DQServerMapping;
import com.ibm.cloud.dph_services.dph.v1.model.DQSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DataContractDQTestResult;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorMessage;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DataContractDQTestResult model.
 */
public class DataContractDQTestResultTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDataContractDQTestResult() throws Throwable {
    ErrorMessage errorMessageModel = new ErrorMessage.Builder()
      .code("testString")
      .message("testString")
      .build();
    assertEquals(errorMessageModel.code(), "testString");
    assertEquals(errorMessageModel.message(), "testString");

    DQContract dqContractModel = new DQContract.Builder()
      .id("0ea9cf16-542f-4f3d-baf6-9e20da1939f8")
      .name("my contract")
      .version("1.2.3")
      .build();
    assertEquals(dqContractModel.id(), "0ea9cf16-542f-4f3d-baf6-9e20da1939f8");
    assertEquals(dqContractModel.name(), "my contract");
    assertEquals(dqContractModel.version(), "1.2.3");

    DQConnection dqConnectionModel = new DQConnection.Builder()
      .id("e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9")
      .build();
    assertEquals(dqConnectionModel.id(), "e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9");

    DQServerMapping dqServerMappingModel = new DQServerMapping.Builder()
      .server("snowflake_1")
      .connection(dqConnectionModel)
      .build();
    assertEquals(dqServerMappingModel.server(), "snowflake_1");
    assertEquals(dqServerMappingModel.connection(), dqConnectionModel);

    DQLogEntry dqLogEntryModel = new DQLogEntry.Builder()
      .level("error")
      .message("CDIWC6540E: Unexpected response from external service call")
      .timestamp(DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"))
      .build();
    assertEquals(dqLogEntryModel.level(), "error");
    assertEquals(dqLogEntryModel.message(), "CDIWC6540E: Unexpected response from external service call");
    assertEquals(dqLogEntryModel.timestamp(), DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"));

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

    DQSchemaValidationResult dqSchemaValidationResultModel = new DQSchemaValidationResult.Builder()
      .level("COLUMN")
      .message("Column 'CLAIM_ID' type mismatch.")
      .blocking(false)
      .columnName("CLAIM_ID")
      .actualValue("integer")
      .failureType("COLUMN_TYPE_MISMATCH")
      .expectedValue("string")
      .build();
    assertEquals(dqSchemaValidationResultModel.level(), "COLUMN");
    assertEquals(dqSchemaValidationResultModel.message(), "Column 'CLAIM_ID' type mismatch.");
    assertEquals(dqSchemaValidationResultModel.blocking(), Boolean.valueOf(false));
    assertEquals(dqSchemaValidationResultModel.columnName(), "CLAIM_ID");
    assertEquals(dqSchemaValidationResultModel.actualValue(), "integer");
    assertEquals(dqSchemaValidationResultModel.failureType(), "COLUMN_TYPE_MISMATCH");
    assertEquals(dqSchemaValidationResultModel.expectedValue(), "string");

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

    DQDataAsset dqDataAssetModel = new DQDataAsset.Builder()
      .id("asset-cams-orders-001")
      .name("orders")
      .physicalName("TBL_ORDERS")
      .status("fail")
      .schemaValidation(dqAssetSchemaValidationModel)
      .columns(java.util.Arrays.asList(dqColumnModel))
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();
    assertEquals(dqDataAssetModel.id(), "asset-cams-orders-001");
    assertEquals(dqDataAssetModel.name(), "orders");
    assertEquals(dqDataAssetModel.physicalName(), "TBL_ORDERS");
    assertEquals(dqDataAssetModel.status(), "fail");
    assertEquals(dqDataAssetModel.schemaValidation(), dqAssetSchemaValidationModel);
    assertEquals(dqDataAssetModel.columns(), java.util.Arrays.asList(dqColumnModel));
    assertEquals(dqDataAssetModel.dataQualityChecks(), java.util.Arrays.asList(dqQualityCheckModel));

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

    DataContractDQTestResult dataContractDqTestResultModel = new DataContractDQTestResult.Builder()
      .id("7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f")
      .status("failed")
      .dataContractId("58be8340-2844-47ab-9528-c6d0cb235354")
      .dataContractName("my contract")
      .dataContractVersion("1.2.3")
      .startTime(DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"))
      .runBy("testString")
      .message("Data contract test completed with errors")
      .errorMessages(java.util.Arrays.asList(errorMessageModel))
      .contract(dqContractModel)
      .serverMappings(java.util.Arrays.asList(dqServerMappingModel))
      .dataProduct("restricted DP")
      .start(DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"))
      .end(DateUtils.parseAsDateTime("2026-01-15T09:18:27.697Z"))
      .logs(java.util.Arrays.asList(dqLogEntryModel))
      .checkResults(java.util.Arrays.asList(dqCheckResultModel))
      .projectId("16e54701-ec4e-4619-85c4-736ef434dd75")
      .schemaValidationResults(java.util.Collections.singletonMap("key1", java.util.Arrays.asList(dqSchemaValidationResultModel)))
      .dataAssets(java.util.Arrays.asList(dqDataAssetModel))
      .job(dqJobModel)
      .summary(dqSummaryModel)
      .build();
    assertEquals(dataContractDqTestResultModel.id(), "7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f");
    assertEquals(dataContractDqTestResultModel.status(), "failed");
    assertEquals(dataContractDqTestResultModel.dataContractId(), "58be8340-2844-47ab-9528-c6d0cb235354");
    assertEquals(dataContractDqTestResultModel.dataContractName(), "my contract");
    assertEquals(dataContractDqTestResultModel.dataContractVersion(), "1.2.3");
    assertEquals(dataContractDqTestResultModel.startTime(), DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"));
    assertEquals(dataContractDqTestResultModel.runBy(), "testString");
    assertEquals(dataContractDqTestResultModel.message(), "Data contract test completed with errors");
    assertEquals(dataContractDqTestResultModel.errorMessages(), java.util.Arrays.asList(errorMessageModel));
    assertEquals(dataContractDqTestResultModel.contract(), dqContractModel);
    assertEquals(dataContractDqTestResultModel.serverMappings(), java.util.Arrays.asList(dqServerMappingModel));
    assertEquals(dataContractDqTestResultModel.dataProduct(), "restricted DP");
    assertEquals(dataContractDqTestResultModel.start(), DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"));
    assertEquals(dataContractDqTestResultModel.end(), DateUtils.parseAsDateTime("2026-01-15T09:18:27.697Z"));
    assertEquals(dataContractDqTestResultModel.logs(), java.util.Arrays.asList(dqLogEntryModel));
    assertEquals(dataContractDqTestResultModel.checkResults(), java.util.Arrays.asList(dqCheckResultModel));
    assertEquals(dataContractDqTestResultModel.projectId(), "16e54701-ec4e-4619-85c4-736ef434dd75");
    assertEquals(dataContractDqTestResultModel.schemaValidationResults(), java.util.Collections.singletonMap("key1", java.util.Arrays.asList(dqSchemaValidationResultModel)));
    assertEquals(dataContractDqTestResultModel.dataAssets(), java.util.Arrays.asList(dqDataAssetModel));
    assertEquals(dataContractDqTestResultModel.job(), dqJobModel);
    assertEquals(dataContractDqTestResultModel.summary(), dqSummaryModel);

    String json = TestUtilities.serialize(dataContractDqTestResultModel);

    DataContractDQTestResult dataContractDqTestResultModelNew = TestUtilities.deserialize(json, DataContractDQTestResult.class);
    assertTrue(dataContractDqTestResultModelNew instanceof DataContractDQTestResult);
    assertEquals(dataContractDqTestResultModelNew.id(), "7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f");
    assertEquals(dataContractDqTestResultModelNew.status(), "failed");
    assertEquals(dataContractDqTestResultModelNew.dataContractId(), "58be8340-2844-47ab-9528-c6d0cb235354");
    assertEquals(dataContractDqTestResultModelNew.dataContractName(), "my contract");
    assertEquals(dataContractDqTestResultModelNew.dataContractVersion(), "1.2.3");
    assertEquals(dataContractDqTestResultModelNew.startTime(), DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"));
    assertEquals(dataContractDqTestResultModelNew.runBy(), "testString");
    assertEquals(dataContractDqTestResultModelNew.message(), "Data contract test completed with errors");
    assertEquals(dataContractDqTestResultModelNew.contract().toString(), dqContractModel.toString());
    assertEquals(dataContractDqTestResultModelNew.dataProduct(), "restricted DP");
    assertEquals(dataContractDqTestResultModelNew.start(), DateUtils.parseAsDateTime("2026-01-15T09:18:26.923Z"));
    assertEquals(dataContractDqTestResultModelNew.end(), DateUtils.parseAsDateTime("2026-01-15T09:18:27.697Z"));
    assertEquals(dataContractDqTestResultModelNew.projectId(), "16e54701-ec4e-4619-85c4-736ef434dd75");
    assertEquals(dataContractDqTestResultModelNew.job().toString(), dqJobModel.toString());
    assertEquals(dataContractDqTestResultModelNew.summary().toString(), dqSummaryModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDataContractDQTestResultError() throws Throwable {
    new DataContractDQTestResult.Builder().build();
  }

}