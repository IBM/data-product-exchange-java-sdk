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

import com.ibm.cloud.dph_services.dph.v1.model.AssetListAccessControl;
import com.ibm.cloud.dph_services.dph.v1.model.AssetPartReference;
import com.ibm.cloud.dph_services.dph.v1.model.AssetPrototype;
import com.ibm.cloud.dph_services.dph.v1.model.AssetReference;
import com.ibm.cloud.dph_services.dph.v1.model.ContainerIdentity;
import com.ibm.cloud.dph_services.dph.v1.model.ContainerReference;
import com.ibm.cloud.dph_services.dph.v1.model.ContractAsset;
import com.ibm.cloud.dph_services.dph.v1.model.ContractAuthoritativeDefinition;
import com.ibm.cloud.dph_services.dph.v1.model.ContractLogicalTypeOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ContractQualityRule;
import com.ibm.cloud.dph_services.dph.v1.model.ContractSchema;
import com.ibm.cloud.dph_services.dph.v1.model.ContractSchemaProperty;
import com.ibm.cloud.dph_services.dph.v1.model.ContractSchemaRelationship;
import com.ibm.cloud.dph_services.dph.v1.model.ContractServer;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTemplateCustomProperty;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTemplateMember;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTemplateSLA;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTemplateSLAProperty;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTemplateSupportAndCommunication;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTerms;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTermsDocument;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTermsDocumentAttachment;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTermsTeam;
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
import com.ibm.cloud.dph_services.dph.v1.model.DataProductCustomWorkflowDefinition;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftPrototype;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftVersionRelease;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductIdentity;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductOrderAccessRequest;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductPart;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductWorkflows;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethod;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodPropertiesModel;
import com.ibm.cloud.dph_services.dph.v1.model.Description;
import com.ibm.cloud.dph_services.dph.v1.model.Domain;
import com.ibm.cloud.dph_services.dph.v1.model.EngineDetailsModel;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorMessage;
import com.ibm.cloud.dph_services.dph.v1.model.Overview;
import com.ibm.cloud.dph_services.dph.v1.model.Pricing;
import com.ibm.cloud.dph_services.dph.v1.model.ProducerInputModel;
import com.ibm.cloud.dph_services.dph.v1.model.Roles;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DataProductDraftPrototype model.
 */
public class DataProductDraftPrototypeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDataProductDraftPrototype() throws Throwable {
    DataProductDraftVersionRelease dataProductDraftVersionReleaseModel = new DataProductDraftVersionRelease.Builder()
      .id("18bdbde1-918e-4ecf-aa23-6727bf319e14")
      .build();
    assertEquals(dataProductDraftVersionReleaseModel.id(), "18bdbde1-918e-4ecf-aa23-6727bf319e14");

    DataProductIdentity dataProductIdentityModel = new DataProductIdentity.Builder()
      .id("b38df608-d34b-4d58-8136-ed25e6c6684e")
      .release(dataProductDraftVersionReleaseModel)
      .build();
    assertEquals(dataProductIdentityModel.id(), "b38df608-d34b-4d58-8136-ed25e6c6684e");
    assertEquals(dataProductIdentityModel.release(), dataProductDraftVersionReleaseModel);

    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();
    assertEquals(containerReferenceModel.id(), "d29c42eb-7100-4b7a-8257-c196dbcca1cd");
    assertEquals(containerReferenceModel.type(), "catalog");

    AssetReference assetReferenceModel = new AssetReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .build();
    assertEquals(assetReferenceModel.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(assetReferenceModel.name(), "testString");
    assertEquals(assetReferenceModel.container(), containerReferenceModel);

    ContractTermsDocumentAttachment contractTermsDocumentAttachmentModel = new ContractTermsDocumentAttachment.Builder()
      .id("testString")
      .build();
    assertEquals(contractTermsDocumentAttachmentModel.id(), "testString");

    ContractTermsDocument contractTermsDocumentModel = new ContractTermsDocument.Builder()
      .url("testString")
      .type("terms_and_conditions")
      .name("testString")
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .attachment(contractTermsDocumentAttachmentModel)
      .uploadUrl("testString")
      .build();
    assertEquals(contractTermsDocumentModel.url(), "testString");
    assertEquals(contractTermsDocumentModel.type(), "terms_and_conditions");
    assertEquals(contractTermsDocumentModel.name(), "testString");
    assertEquals(contractTermsDocumentModel.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(contractTermsDocumentModel.attachment(), contractTermsDocumentAttachmentModel);
    assertEquals(contractTermsDocumentModel.uploadUrl(), "testString");

    Domain domainModel = new Domain.Builder()
      .id("testString")
      .name("testString")
      .container(containerReferenceModel)
      .build();
    assertEquals(domainModel.id(), "testString");
    assertEquals(domainModel.name(), "testString");
    assertEquals(domainModel.container(), containerReferenceModel);

    ContractAuthoritativeDefinition contractAuthoritativeDefinitionModel = new ContractAuthoritativeDefinition.Builder()
      .id("auth-def-001")
      .url("https://data.example.com/authoritative-source")
      .type("database")
      .description("This is the primary authoritative source for customer data")
      .build();
    assertEquals(contractAuthoritativeDefinitionModel.id(), "auth-def-001");
    assertEquals(contractAuthoritativeDefinitionModel.url(), "https://data.example.com/authoritative-source");
    assertEquals(contractAuthoritativeDefinitionModel.type(), "database");
    assertEquals(contractAuthoritativeDefinitionModel.description(), "This is the primary authoritative source for customer data");

    Overview overviewModel = new Overview.Builder()
      .apiVersion("v3.1.0")
      .kind("DataContract")
      .status("proposed")
      .name("Sample Data Contract")
      .version("0.0.0")
      .domain(domainModel)
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .tenant("tenant1")
      .dataProduct("Customer Data Product")
      .contractCreatedTs(DateUtils.parseAsDateTime("2024-01-15T09:30:00.000Z"))
      .tags(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(overviewModel.apiVersion(), "v3.1.0");
    assertEquals(overviewModel.kind(), "DataContract");
    assertEquals(overviewModel.status(), "proposed");
    assertEquals(overviewModel.name(), "Sample Data Contract");
    assertEquals(overviewModel.version(), "0.0.0");
    assertEquals(overviewModel.domain(), domainModel);
    assertEquals(overviewModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));
    assertEquals(overviewModel.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(overviewModel.tenant(), "tenant1");
    assertEquals(overviewModel.dataProduct(), "Customer Data Product");
    assertEquals(overviewModel.contractCreatedTs(), DateUtils.parseAsDateTime("2024-01-15T09:30:00.000Z"));
    assertEquals(overviewModel.tags(), java.util.Arrays.asList("testString"));

    ContractTemplateCustomProperty contractTemplateCustomPropertyModel = new ContractTemplateCustomProperty.Builder()
      .id("custom-prop-001")
      .property("customPropertyKey")
      .value("customPropertyValue")
      .description("This is a custom property for tracking purposes")
      .build();
    assertEquals(contractTemplateCustomPropertyModel.id(), "custom-prop-001");
    assertEquals(contractTemplateCustomPropertyModel.property(), "customPropertyKey");
    assertEquals(contractTemplateCustomPropertyModel.value(), "customPropertyValue");
    assertEquals(contractTemplateCustomPropertyModel.description(), "This is a custom property for tracking purposes");

    Description descriptionModel = new Description.Builder()
      .purpose("Used for customer behavior analysis.")
      .limitations("Data cannot be used for marketing.")
      .usage("Data should be used only for analytics.")
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();
    assertEquals(descriptionModel.purpose(), "Used for customer behavior analysis.");
    assertEquals(descriptionModel.limitations(), "Data cannot be used for marketing.");
    assertEquals(descriptionModel.usage(), "Data should be used only for analytics.");
    assertEquals(descriptionModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));
    assertEquals(descriptionModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));

    ContractTemplateMember contractTemplateMemberModel = new ContractTemplateMember.Builder()
      .id("member-001")
      .userId("IBMid-691000IN4G")
      .name("John Doe")
      .role("owner")
      .description("Responsible for data quality and governance")
      .dateIn(DateUtils.parseAsDate("2024-01-15"))
      .dateOut(DateUtils.parseAsDate("2024-12-31"))
      .replacedByUsername("jane_smith")
      .tags(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();
    assertEquals(contractTemplateMemberModel.id(), "member-001");
    assertEquals(contractTemplateMemberModel.userId(), "IBMid-691000IN4G");
    assertEquals(contractTemplateMemberModel.name(), "John Doe");
    assertEquals(contractTemplateMemberModel.role(), "owner");
    assertEquals(contractTemplateMemberModel.description(), "Responsible for data quality and governance");
    assertEquals(contractTemplateMemberModel.dateIn(), DateUtils.parseAsDate("2024-01-15"));
    assertEquals(contractTemplateMemberModel.dateOut(), DateUtils.parseAsDate("2024-12-31"));
    assertEquals(contractTemplateMemberModel.replacedByUsername(), "jane_smith");
    assertEquals(contractTemplateMemberModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(contractTemplateMemberModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));
    assertEquals(contractTemplateMemberModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));

    ContractTermsTeam contractTermsTeamModel = new ContractTermsTeam.Builder()
      .id("team-001")
      .name("Data Governance Team")
      .description("Team responsible for data governance and quality")
      .members(java.util.Arrays.asList(contractTemplateMemberModel))
      .tags(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();
    assertEquals(contractTermsTeamModel.id(), "team-001");
    assertEquals(contractTermsTeamModel.name(), "Data Governance Team");
    assertEquals(contractTermsTeamModel.description(), "Team responsible for data governance and quality");
    assertEquals(contractTermsTeamModel.members(), java.util.Arrays.asList(contractTemplateMemberModel));
    assertEquals(contractTermsTeamModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(contractTermsTeamModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));
    assertEquals(contractTermsTeamModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));

    Roles rolesModel = new Roles.Builder()
      .id("role-001")
      .role("owner")
      .access("read")
      .firstLevelApprovers("manager_user")
      .secondLevelApprovers("director_user")
      .description("Administrator role with full access")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();
    assertEquals(rolesModel.id(), "role-001");
    assertEquals(rolesModel.role(), "owner");
    assertEquals(rolesModel.access(), "read");
    assertEquals(rolesModel.firstLevelApprovers(), "manager_user");
    assertEquals(rolesModel.secondLevelApprovers(), "director_user");
    assertEquals(rolesModel.description(), "Administrator role with full access");
    assertEquals(rolesModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));

    Pricing pricingModel = new Pricing.Builder()
      .id("price-001")
      .amount("100.0")
      .currency("USD")
      .unit("megabyte")
      .build();
    assertEquals(pricingModel.id(), "price-001");
    assertEquals(pricingModel.amount(), "100.0");
    assertEquals(pricingModel.currency(), "USD");
    assertEquals(pricingModel.unit(), "megabyte");

    ContractTemplateSLAProperty contractTemplateSlaPropertyModel = new ContractTemplateSLAProperty.Builder()
      .id("sla-prop-001")
      .property("Uptime Guarantee")
      .value("99.9")
      .valueExt("extended_value")
      .unit("d")
      .element("column1,column2")
      .driver("regulatory")
      .description("Guaranteed uptime for the service")
      .scheduler("cron")
      .schedule("0 20 * * *")
      .build();
    assertEquals(contractTemplateSlaPropertyModel.id(), "sla-prop-001");
    assertEquals(contractTemplateSlaPropertyModel.property(), "Uptime Guarantee");
    assertEquals(contractTemplateSlaPropertyModel.value(), "99.9");
    assertEquals(contractTemplateSlaPropertyModel.valueExt(), "extended_value");
    assertEquals(contractTemplateSlaPropertyModel.unit(), "d");
    assertEquals(contractTemplateSlaPropertyModel.element(), "column1,column2");
    assertEquals(contractTemplateSlaPropertyModel.driver(), "regulatory");
    assertEquals(contractTemplateSlaPropertyModel.description(), "Guaranteed uptime for the service");
    assertEquals(contractTemplateSlaPropertyModel.scheduler(), "cron");
    assertEquals(contractTemplateSlaPropertyModel.schedule(), "0 20 * * *");

    ContractTemplateSLA contractTemplateSlaModel = new ContractTemplateSLA.Builder()
      .defaultElement("Standard SLA Policy")
      .xProperties(java.util.Arrays.asList(contractTemplateSlaPropertyModel))
      .build();
    assertEquals(contractTemplateSlaModel.defaultElement(), "Standard SLA Policy");
    assertEquals(contractTemplateSlaModel.xProperties(), java.util.Arrays.asList(contractTemplateSlaPropertyModel));

    ContractTemplateSupportAndCommunication contractTemplateSupportAndCommunicationModel = new ContractTemplateSupportAndCommunication.Builder()
      .id("support-001")
      .channel("Email Support")
      .url("https://support.example.com")
      .description("Primary support channel for technical issues")
      .tool("slack")
      .scope("interactive")
      .invitationUrl("https://slack.com/invite/abc123")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();
    assertEquals(contractTemplateSupportAndCommunicationModel.id(), "support-001");
    assertEquals(contractTemplateSupportAndCommunicationModel.channel(), "Email Support");
    assertEquals(contractTemplateSupportAndCommunicationModel.url(), "https://support.example.com");
    assertEquals(contractTemplateSupportAndCommunicationModel.description(), "Primary support channel for technical issues");
    assertEquals(contractTemplateSupportAndCommunicationModel.tool(), "slack");
    assertEquals(contractTemplateSupportAndCommunicationModel.scope(), "interactive");
    assertEquals(contractTemplateSupportAndCommunicationModel.invitationUrl(), "https://slack.com/invite/abc123");
    assertEquals(contractTemplateSupportAndCommunicationModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));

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

    ContractAsset contractAssetModel = new ContractAsset.Builder()
      .name("testString")
      .id("testString")
      .build();
    assertEquals(contractAssetModel.name(), "testString");
    assertEquals(contractAssetModel.id(), "testString");

    ContractServer contractServerModel = new ContractServer.Builder()
      .id("testString")
      .server("testString")
      .asset(contractAssetModel)
      .connectionId("testString")
      .type("testString")
      .description("testString")
      .environment("testString")
      .account("testString")
      .catalog("testString")
      .database("testString")
      .dataset("testString")
      .delimiter("testString")
      .endpointUrl("testString")
      .format("testString")
      .host("testString")
      .location("testString")
      .path("testString")
      .port("testString")
      .project("testString")
      .region("testString")
      .regionName("testString")
      .schema("testString")
      .serviceName("testString")
      .stagingDir("testString")
      .stream("testString")
      .warehouse("testString")
      .roles(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();
    assertEquals(contractServerModel.id(), "testString");
    assertEquals(contractServerModel.server(), "testString");
    assertEquals(contractServerModel.asset(), contractAssetModel);
    assertEquals(contractServerModel.connectionId(), "testString");
    assertEquals(contractServerModel.type(), "testString");
    assertEquals(contractServerModel.description(), "testString");
    assertEquals(contractServerModel.environment(), "testString");
    assertEquals(contractServerModel.account(), "testString");
    assertEquals(contractServerModel.catalog(), "testString");
    assertEquals(contractServerModel.database(), "testString");
    assertEquals(contractServerModel.dataset(), "testString");
    assertEquals(contractServerModel.delimiter(), "testString");
    assertEquals(contractServerModel.endpointUrl(), "testString");
    assertEquals(contractServerModel.format(), "testString");
    assertEquals(contractServerModel.host(), "testString");
    assertEquals(contractServerModel.location(), "testString");
    assertEquals(contractServerModel.path(), "testString");
    assertEquals(contractServerModel.port(), "testString");
    assertEquals(contractServerModel.project(), "testString");
    assertEquals(contractServerModel.region(), "testString");
    assertEquals(contractServerModel.regionName(), "testString");
    assertEquals(contractServerModel.schema(), "testString");
    assertEquals(contractServerModel.serviceName(), "testString");
    assertEquals(contractServerModel.stagingDir(), "testString");
    assertEquals(contractServerModel.stream(), "testString");
    assertEquals(contractServerModel.warehouse(), "testString");
    assertEquals(contractServerModel.roles(), java.util.Arrays.asList("testString"));
    assertEquals(contractServerModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));

    ContractLogicalTypeOptions contractLogicalTypeOptionsModel = new ContractLogicalTypeOptions.Builder()
      .format("date-time")
      .minimum("0")
      .maximum("100")
      .minLength(Long.valueOf("1"))
      .maxLength(Long.valueOf("255"))
      .pattern("^[A-Z][a-z]+$")
      .exclusiveMaximum("testString")
      .exclusiveMinimum("testString")
      .timezone(true)
      .defaultTimezone("UTC")
      .multipleOf(Double.valueOf("72.5"))
      .maxProperties(Long.valueOf("0"))
      .minProperties(Long.valueOf("0"))
      .required(java.util.Arrays.asList("testString"))
      .maxItems(Long.valueOf("0"))
      .minItems(Long.valueOf("0"))
      .uniqueItems(true)
      .build();
    assertEquals(contractLogicalTypeOptionsModel.format(), "date-time");
    assertEquals(contractLogicalTypeOptionsModel.minimum(), "0");
    assertEquals(contractLogicalTypeOptionsModel.maximum(), "100");
    assertEquals(contractLogicalTypeOptionsModel.minLength(), Long.valueOf("1"));
    assertEquals(contractLogicalTypeOptionsModel.maxLength(), Long.valueOf("255"));
    assertEquals(contractLogicalTypeOptionsModel.pattern(), "^[A-Z][a-z]+$");
    assertEquals(contractLogicalTypeOptionsModel.exclusiveMaximum(), "testString");
    assertEquals(contractLogicalTypeOptionsModel.exclusiveMinimum(), "testString");
    assertEquals(contractLogicalTypeOptionsModel.timezone(), Boolean.valueOf(true));
    assertEquals(contractLogicalTypeOptionsModel.defaultTimezone(), "UTC");
    assertEquals(contractLogicalTypeOptionsModel.multipleOf(), Double.valueOf("72.5"));
    assertEquals(contractLogicalTypeOptionsModel.maxProperties(), Long.valueOf("0"));
    assertEquals(contractLogicalTypeOptionsModel.minProperties(), Long.valueOf("0"));
    assertEquals(contractLogicalTypeOptionsModel.required(), java.util.Arrays.asList("testString"));
    assertEquals(contractLogicalTypeOptionsModel.maxItems(), Long.valueOf("0"));
    assertEquals(contractLogicalTypeOptionsModel.minItems(), Long.valueOf("0"));
    assertEquals(contractLogicalTypeOptionsModel.uniqueItems(), Boolean.valueOf(true));

    ContractQualityRule contractQualityRuleModel = new ContractQualityRule.Builder()
      .id("quality-rule-001")
      .type("sql")
      .description("testString")
      .tags(java.util.Arrays.asList("testString"))
      .metric("testString")
      .threshold("testString")
      .validValues(java.util.Arrays.asList("testString"))
      .dimension("testString")
      .method("testString")
      .severity("testString")
      .businessImpact("testString")
      .scheduler("testString")
      .schedule("testString")
      .rule("testString")
      .implementation("testString")
      .engine("testString")
      .mustBeLessThan("testString")
      .mustBeLessOrEqualTo("testString")
      .mustBeGreaterThan("testString")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .mustBeGreaterOrEqualTo("testString")
      .mustBeBetween(java.util.Arrays.asList("testString"))
      .mustNotBeBetween(java.util.Arrays.asList("testString"))
      .mustBe("testString")
      .mustNotBe("testString")
      .name("testString")
      .unit("testString")
      .query("testString")
      .arguments(java.util.Collections.singletonMap("key1", "testString"))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();
    assertEquals(contractQualityRuleModel.id(), "quality-rule-001");
    assertEquals(contractQualityRuleModel.type(), "sql");
    assertEquals(contractQualityRuleModel.description(), "testString");
    assertEquals(contractQualityRuleModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(contractQualityRuleModel.metric(), "testString");
    assertEquals(contractQualityRuleModel.threshold(), "testString");
    assertEquals(contractQualityRuleModel.validValues(), java.util.Arrays.asList("testString"));
    assertEquals(contractQualityRuleModel.dimension(), "testString");
    assertEquals(contractQualityRuleModel.method(), "testString");
    assertEquals(contractQualityRuleModel.severity(), "testString");
    assertEquals(contractQualityRuleModel.businessImpact(), "testString");
    assertEquals(contractQualityRuleModel.scheduler(), "testString");
    assertEquals(contractQualityRuleModel.schedule(), "testString");
    assertEquals(contractQualityRuleModel.rule(), "testString");
    assertEquals(contractQualityRuleModel.implementation(), "testString");
    assertEquals(contractQualityRuleModel.engine(), "testString");
    assertEquals(contractQualityRuleModel.mustBeLessThan(), "testString");
    assertEquals(contractQualityRuleModel.mustBeLessOrEqualTo(), "testString");
    assertEquals(contractQualityRuleModel.mustBeGreaterThan(), "testString");
    assertEquals(contractQualityRuleModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));
    assertEquals(contractQualityRuleModel.mustBeGreaterOrEqualTo(), "testString");
    assertEquals(contractQualityRuleModel.mustBeBetween(), java.util.Arrays.asList("testString"));
    assertEquals(contractQualityRuleModel.mustNotBeBetween(), java.util.Arrays.asList("testString"));
    assertEquals(contractQualityRuleModel.mustBe(), "testString");
    assertEquals(contractQualityRuleModel.mustNotBe(), "testString");
    assertEquals(contractQualityRuleModel.name(), "testString");
    assertEquals(contractQualityRuleModel.unit(), "testString");
    assertEquals(contractQualityRuleModel.query(), "testString");
    assertEquals(contractQualityRuleModel.arguments(), java.util.Collections.singletonMap("key1", "testString"));
    assertEquals(contractQualityRuleModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));

    ContractSchemaRelationship contractSchemaRelationshipModel = new ContractSchemaRelationship.Builder()
      .type("foreignKey")
      .from(java.util.Arrays.asList("testString"))
      .to(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();
    assertEquals(contractSchemaRelationshipModel.type(), "foreignKey");
    assertEquals(contractSchemaRelationshipModel.from(), java.util.Arrays.asList("testString"));
    assertEquals(contractSchemaRelationshipModel.to(), java.util.Arrays.asList("testString"));
    assertEquals(contractSchemaRelationshipModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));

    ContractSchemaProperty contractSchemaPropertyModel = new ContractSchemaProperty.Builder()
      .id("testString")
      .name("testString")
      .primaryKey(true)
      .primaryKeyPosition(Long.valueOf("0"))
      .logicalType("testString")
      .logicalTypeOptions(contractLogicalTypeOptionsModel)
      .physicalType("testString")
      .required(true)
      .unique(true)
      .description("testString")
      .businessName("testString")
      .tags(java.util.Arrays.asList("testString"))
      .examples(java.util.Arrays.asList("testString"))
      .partitioned(true)
      .partitionKeyPosition(Long.valueOf("0"))
      .classification("testString")
      .quality(java.util.Arrays.asList(contractQualityRuleModel))
      .physicalName("testString")
      .encryptedName("testString")
      .transformSourceObjects(java.util.Arrays.asList("testString"))
      .transformLogic("testString")
      .transformDescription("testString")
      .criticalDataElement(true)
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .relationships(java.util.Arrays.asList(contractSchemaRelationshipModel))
      .build();
    assertEquals(contractSchemaPropertyModel.id(), "testString");
    assertEquals(contractSchemaPropertyModel.name(), "testString");
    assertEquals(contractSchemaPropertyModel.primaryKey(), Boolean.valueOf(true));
    assertEquals(contractSchemaPropertyModel.primaryKeyPosition(), Long.valueOf("0"));
    assertEquals(contractSchemaPropertyModel.logicalType(), "testString");
    assertEquals(contractSchemaPropertyModel.logicalTypeOptions(), contractLogicalTypeOptionsModel);
    assertEquals(contractSchemaPropertyModel.physicalType(), "testString");
    assertEquals(contractSchemaPropertyModel.required(), Boolean.valueOf(true));
    assertEquals(contractSchemaPropertyModel.unique(), Boolean.valueOf(true));
    assertEquals(contractSchemaPropertyModel.description(), "testString");
    assertEquals(contractSchemaPropertyModel.businessName(), "testString");
    assertEquals(contractSchemaPropertyModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(contractSchemaPropertyModel.examples(), java.util.Arrays.asList("testString"));
    assertEquals(contractSchemaPropertyModel.partitioned(), Boolean.valueOf(true));
    assertEquals(contractSchemaPropertyModel.partitionKeyPosition(), Long.valueOf("0"));
    assertEquals(contractSchemaPropertyModel.classification(), "testString");
    assertEquals(contractSchemaPropertyModel.quality(), java.util.Arrays.asList(contractQualityRuleModel));
    assertEquals(contractSchemaPropertyModel.physicalName(), "testString");
    assertEquals(contractSchemaPropertyModel.encryptedName(), "testString");
    assertEquals(contractSchemaPropertyModel.transformSourceObjects(), java.util.Arrays.asList("testString"));
    assertEquals(contractSchemaPropertyModel.transformLogic(), "testString");
    assertEquals(contractSchemaPropertyModel.transformDescription(), "testString");
    assertEquals(contractSchemaPropertyModel.criticalDataElement(), Boolean.valueOf(true));
    assertEquals(contractSchemaPropertyModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));
    assertEquals(contractSchemaPropertyModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));
    assertEquals(contractSchemaPropertyModel.relationships(), java.util.Arrays.asList(contractSchemaRelationshipModel));

    ContractSchema contractSchemaModel = new ContractSchema.Builder()
      .id("schema-001")
      .assetId("2b0bf220-079c-41ee-be56-0242ac120002")
      .connectionId("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .type("table")
      .description("testString")
      .connectionPath("testString")
      .physicalType("testString")
      .businessName("testString")
      .logicalType("testString")
      .physicalName("testString")
      .dataGranularityDescription("testString")
      .physicalSchema("testString")
      .server("testString")
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .tags(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .xProperties(java.util.Arrays.asList(contractSchemaPropertyModel))
      .quality(java.util.Arrays.asList(contractQualityRuleModel))
      .relationships(java.util.Arrays.asList(contractSchemaRelationshipModel))
      .build();
    assertEquals(contractSchemaModel.id(), "schema-001");
    assertEquals(contractSchemaModel.assetId(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(contractSchemaModel.connectionId(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(contractSchemaModel.name(), "testString");
    assertEquals(contractSchemaModel.type(), "table");
    assertEquals(contractSchemaModel.description(), "testString");
    assertEquals(contractSchemaModel.connectionPath(), "testString");
    assertEquals(contractSchemaModel.physicalType(), "testString");
    assertEquals(contractSchemaModel.businessName(), "testString");
    assertEquals(contractSchemaModel.logicalType(), "testString");
    assertEquals(contractSchemaModel.physicalName(), "testString");
    assertEquals(contractSchemaModel.dataGranularityDescription(), "testString");
    assertEquals(contractSchemaModel.physicalSchema(), "testString");
    assertEquals(contractSchemaModel.server(), "testString");
    assertEquals(contractSchemaModel.authoritativeDefinitions(), java.util.Arrays.asList(contractAuthoritativeDefinitionModel));
    assertEquals(contractSchemaModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(contractSchemaModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));
    assertEquals(contractSchemaModel.xProperties(), java.util.Arrays.asList(contractSchemaPropertyModel));
    assertEquals(contractSchemaModel.quality(), java.util.Arrays.asList(contractQualityRuleModel));
    assertEquals(contractSchemaModel.relationships(), java.util.Arrays.asList(contractSchemaRelationshipModel));

    ContractTerms contractTermsModel = new ContractTerms.Builder()
      .asset(assetReferenceModel)
      .id("testString")
      .documents(java.util.Arrays.asList(contractTermsDocumentModel))
      .errorMsg("testString")
      .overview(overviewModel)
      .description(descriptionModel)
      .team(contractTermsTeamModel)
      .roles(java.util.Arrays.asList(rolesModel))
      .price(pricingModel)
      .sla(contractTemplateSlaModel)
      .support(java.util.Arrays.asList(contractTemplateSupportAndCommunicationModel))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .contractTest(java.util.Arrays.asList(dataContractDqTestResultModel))
      .servers(java.util.Arrays.asList(contractServerModel))
      .schema(java.util.Arrays.asList(contractSchemaModel))
      .dataContractId("2b0bf220-079c-41ee-be56-0242ac120002")
      .build();
    assertEquals(contractTermsModel.asset(), assetReferenceModel);
    assertEquals(contractTermsModel.id(), "testString");
    assertEquals(contractTermsModel.documents(), java.util.Arrays.asList(contractTermsDocumentModel));
    assertEquals(contractTermsModel.errorMsg(), "testString");
    assertEquals(contractTermsModel.overview(), overviewModel);
    assertEquals(contractTermsModel.description(), descriptionModel);
    assertEquals(contractTermsModel.team(), contractTermsTeamModel);
    assertEquals(contractTermsModel.roles(), java.util.Arrays.asList(rolesModel));
    assertEquals(contractTermsModel.price(), pricingModel);
    assertEquals(contractTermsModel.sla(), contractTemplateSlaModel);
    assertEquals(contractTermsModel.support(), java.util.Arrays.asList(contractTemplateSupportAndCommunicationModel));
    assertEquals(contractTermsModel.customProperties(), java.util.Arrays.asList(contractTemplateCustomPropertyModel));
    assertEquals(contractTermsModel.contractTest(), java.util.Arrays.asList(dataContractDqTestResultModel));
    assertEquals(contractTermsModel.servers(), java.util.Arrays.asList(contractServerModel));
    assertEquals(contractTermsModel.schema(), java.util.Arrays.asList(contractSchemaModel));
    assertEquals(contractTermsModel.dataContractId(), "2b0bf220-079c-41ee-be56-0242ac120002");

    AssetPartReference assetPartReferenceModel = new AssetPartReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .type("data_asset")
      .build();
    assertEquals(assetPartReferenceModel.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(assetPartReferenceModel.name(), "testString");
    assertEquals(assetPartReferenceModel.container(), containerReferenceModel);
    assertEquals(assetPartReferenceModel.type(), "data_asset");

    EngineDetailsModel engineDetailsModelModel = new EngineDetailsModel.Builder()
      .displayName("Iceberg Engine")
      .engineId("presto767")
      .enginePort("34567")
      .engineHost("a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud")
      .engineType("spark")
      .associatedCatalogs(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(engineDetailsModelModel.displayName(), "Iceberg Engine");
    assertEquals(engineDetailsModelModel.engineId(), "presto767");
    assertEquals(engineDetailsModelModel.enginePort(), "34567");
    assertEquals(engineDetailsModelModel.engineHost(), "a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud");
    assertEquals(engineDetailsModelModel.engineType(), "spark");
    assertEquals(engineDetailsModelModel.associatedCatalogs(), java.util.Arrays.asList("testString"));

    ProducerInputModel producerInputModelModel = new ProducerInputModel.Builder()
      .engineDetails(engineDetailsModelModel)
      .engines(java.util.Arrays.asList(engineDetailsModelModel))
      .accessTokenIds(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(producerInputModelModel.engineDetails(), engineDetailsModelModel);
    assertEquals(producerInputModelModel.engines(), java.util.Arrays.asList(engineDetailsModelModel));
    assertEquals(producerInputModelModel.accessTokenIds(), java.util.Arrays.asList("testString"));

    DeliveryMethodPropertiesModel deliveryMethodPropertiesModelModel = new DeliveryMethodPropertiesModel.Builder()
      .producerInput(producerInputModelModel)
      .build();
    assertEquals(deliveryMethodPropertiesModelModel.producerInput(), producerInputModelModel);

    DeliveryMethod deliveryMethodModel = new DeliveryMethod.Builder()
      .id("09cf5fcc-cb9d-4995-a8e4-16517b25229f")
      .container(containerReferenceModel)
      .getproperties(deliveryMethodPropertiesModelModel)
      .build();
    assertEquals(deliveryMethodModel.id(), "09cf5fcc-cb9d-4995-a8e4-16517b25229f");
    assertEquals(deliveryMethodModel.container(), containerReferenceModel);
    assertEquals(deliveryMethodModel.getproperties(), deliveryMethodPropertiesModelModel);

    DataProductPart dataProductPartModel = new DataProductPart.Builder()
      .asset(assetPartReferenceModel)
      .deliveryMethods(java.util.Arrays.asList(deliveryMethodModel))
      .build();
    assertEquals(dataProductPartModel.asset(), assetPartReferenceModel);
    assertEquals(dataProductPartModel.deliveryMethods(), java.util.Arrays.asList(deliveryMethodModel));

    DataProductCustomWorkflowDefinition dataProductCustomWorkflowDefinitionModel = new DataProductCustomWorkflowDefinition.Builder()
      .id("18bdbde1-918e-4ecf-aa23-6727bf319e14")
      .build();
    assertEquals(dataProductCustomWorkflowDefinitionModel.id(), "18bdbde1-918e-4ecf-aa23-6727bf319e14");

    DataProductOrderAccessRequest dataProductOrderAccessRequestModel = new DataProductOrderAccessRequest.Builder()
      .taskAssigneeUsers(java.util.Arrays.asList("testString"))
      .preApprovedUsers(java.util.Arrays.asList("testString"))
      .customWorkflowDefinition(dataProductCustomWorkflowDefinitionModel)
      .build();
    assertEquals(dataProductOrderAccessRequestModel.taskAssigneeUsers(), java.util.Arrays.asList("testString"));
    assertEquals(dataProductOrderAccessRequestModel.preApprovedUsers(), java.util.Arrays.asList("testString"));
    assertEquals(dataProductOrderAccessRequestModel.customWorkflowDefinition(), dataProductCustomWorkflowDefinitionModel);

    DataProductWorkflows dataProductWorkflowsModel = new DataProductWorkflows.Builder()
      .orderAccessRequest(dataProductOrderAccessRequestModel)
      .build();
    assertEquals(dataProductWorkflowsModel.orderAccessRequest(), dataProductOrderAccessRequestModel);

    AssetListAccessControl assetListAccessControlModel = new AssetListAccessControl.Builder()
      .owner("IBMid-696000KYV9")
      .build();
    assertEquals(assetListAccessControlModel.owner(), "IBMid-696000KYV9");

    ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();
    assertEquals(containerIdentityModel.id(), "d29c42eb-7100-4b7a-8257-c196dbcca1cd");

    AssetPrototype assetPrototypeModel = new AssetPrototype.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .container(containerIdentityModel)
      .build();
    assertEquals(assetPrototypeModel.id(), "2b0bf220-079c-41ee-be56-0242ac120002");
    assertEquals(assetPrototypeModel.container(), containerIdentityModel);

    DataProductDraftPrototype dataProductDraftPrototypeModel = new DataProductDraftPrototype.Builder()
      .version("1.0.0")
      .state("draft")
      .dataProduct(dataProductIdentityModel)
      .name("My Data Product")
      .description("This is a description of My Data Product.")
      .tags(java.util.Arrays.asList("testString"))
      .types(java.util.Arrays.asList("data"))
      .contractTerms(java.util.Arrays.asList(contractTermsModel))
      .domain(domainModel)
      .partsOut(java.util.Arrays.asList(dataProductPartModel))
      .workflows(dataProductWorkflowsModel)
      .dataviewEnabled(true)
      .comments("Comments by a producer that are provided either at the time of data product version creation or retiring")
      .accessControl(assetListAccessControlModel)
      .lastUpdatedAt(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .createdDate(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .publishedDate(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .subContainer(containerIdentityModel)
      .memberRoles(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .contractTestStatus("testString")
      .contractTestLastRunAt(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .isRestricted(true)
      .asset(assetPrototypeModel)
      .build();
    assertEquals(dataProductDraftPrototypeModel.version(), "1.0.0");
    assertEquals(dataProductDraftPrototypeModel.state(), "draft");
    assertEquals(dataProductDraftPrototypeModel.dataProduct(), dataProductIdentityModel);
    assertEquals(dataProductDraftPrototypeModel.name(), "My Data Product");
    assertEquals(dataProductDraftPrototypeModel.description(), "This is a description of My Data Product.");
    assertEquals(dataProductDraftPrototypeModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(dataProductDraftPrototypeModel.types(), java.util.Arrays.asList("data"));
    assertEquals(dataProductDraftPrototypeModel.contractTerms(), java.util.Arrays.asList(contractTermsModel));
    assertEquals(dataProductDraftPrototypeModel.domain(), domainModel);
    assertEquals(dataProductDraftPrototypeModel.partsOut(), java.util.Arrays.asList(dataProductPartModel));
    assertEquals(dataProductDraftPrototypeModel.workflows(), dataProductWorkflowsModel);
    assertEquals(dataProductDraftPrototypeModel.dataviewEnabled(), Boolean.valueOf(true));
    assertEquals(dataProductDraftPrototypeModel.comments(), "Comments by a producer that are provided either at the time of data product version creation or retiring");
    assertEquals(dataProductDraftPrototypeModel.accessControl(), assetListAccessControlModel);
    assertEquals(dataProductDraftPrototypeModel.lastUpdatedAt(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModel.createdDate(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModel.publishedDate(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModel.subContainer(), containerIdentityModel);
    assertEquals(dataProductDraftPrototypeModel.memberRoles(), java.util.Collections.singletonMap("anyKey", "anyValue"));
    assertEquals(dataProductDraftPrototypeModel.contractTestStatus(), "testString");
    assertEquals(dataProductDraftPrototypeModel.contractTestLastRunAt(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModel.isRestricted(), Boolean.valueOf(true));
    assertEquals(dataProductDraftPrototypeModel.asset(), assetPrototypeModel);

    String json = TestUtilities.serialize(dataProductDraftPrototypeModel);

    DataProductDraftPrototype dataProductDraftPrototypeModelNew = TestUtilities.deserialize(json, DataProductDraftPrototype.class);
    assertTrue(dataProductDraftPrototypeModelNew instanceof DataProductDraftPrototype);
    assertEquals(dataProductDraftPrototypeModelNew.version(), "1.0.0");
    assertEquals(dataProductDraftPrototypeModelNew.state(), "draft");
    assertEquals(dataProductDraftPrototypeModelNew.dataProduct().toString(), dataProductIdentityModel.toString());
    assertEquals(dataProductDraftPrototypeModelNew.name(), "My Data Product");
    assertEquals(dataProductDraftPrototypeModelNew.description(), "This is a description of My Data Product.");
    assertEquals(dataProductDraftPrototypeModelNew.domain().toString(), domainModel.toString());
    assertEquals(dataProductDraftPrototypeModelNew.workflows().toString(), dataProductWorkflowsModel.toString());
    assertEquals(dataProductDraftPrototypeModelNew.dataviewEnabled(), Boolean.valueOf(true));
    assertEquals(dataProductDraftPrototypeModelNew.comments(), "Comments by a producer that are provided either at the time of data product version creation or retiring");
    assertEquals(dataProductDraftPrototypeModelNew.accessControl().toString(), assetListAccessControlModel.toString());
    assertEquals(dataProductDraftPrototypeModelNew.lastUpdatedAt(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModelNew.createdDate(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModelNew.publishedDate(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModelNew.subContainer().toString(), containerIdentityModel.toString());
    assertEquals(dataProductDraftPrototypeModelNew.memberRoles().toString(), java.util.Collections.singletonMap("anyKey", "anyValue").toString());
    assertEquals(dataProductDraftPrototypeModelNew.contractTestStatus(), "testString");
    assertEquals(dataProductDraftPrototypeModelNew.contractTestLastRunAt(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(dataProductDraftPrototypeModelNew.isRestricted(), Boolean.valueOf(true));
    assertEquals(dataProductDraftPrototypeModelNew.asset().toString(), assetPrototypeModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDataProductDraftPrototypeError() throws Throwable {
    new DataProductDraftPrototype.Builder().build();
  }

}