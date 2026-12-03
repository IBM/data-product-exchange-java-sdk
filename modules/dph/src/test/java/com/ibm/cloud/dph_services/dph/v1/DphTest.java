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

package com.ibm.cloud.dph_services.dph.v1;

import com.ibm.cloud.dph_services.dph.v1.Dph;
import com.ibm.cloud.dph_services.dph.v1.model.Asset;
import com.ibm.cloud.dph_services.dph.v1.model.AssetListAccessControl;
import com.ibm.cloud.dph_services.dph.v1.model.AssetListAggregation;
import com.ibm.cloud.dph_services.dph.v1.model.AssetListAggregationGroup;
import com.ibm.cloud.dph_services.dph.v1.model.AssetListAggregationGroupValue;
import com.ibm.cloud.dph_services.dph.v1.model.AssetPartReference;
import com.ibm.cloud.dph_services.dph.v1.model.AssetPrototype;
import com.ibm.cloud.dph_services.dph.v1.model.AssetReference;
import com.ibm.cloud.dph_services.dph.v1.model.BucketResponse;
import com.ibm.cloud.dph_services.dph.v1.model.BucketValidationResponse;
import com.ibm.cloud.dph_services.dph.v1.model.CatalogWorkflowSettings;
import com.ibm.cloud.dph_services.dph.v1.model.ColumnInput;
import com.ibm.cloud.dph_services.dph.v1.model.CompleteDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CompleteDraftUploadFileOptions;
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
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataAssetVisualizationOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataContractTestRunOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataProductDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataProductOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataProductSubdomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDeliveryMethodOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateRevokeAccessProcessOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateS3BucketOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateSubscriptionOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CreateWorkflowDefinitionOptions;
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
import com.ibm.cloud.dph_services.dph.v1.model.DataAssetRelationship;
import com.ibm.cloud.dph_services.dph.v1.model.DataAssetVisualizationRes;
import com.ibm.cloud.dph_services.dph.v1.model.DataContractDQTestResult;
import com.ibm.cloud.dph_services.dph.v1.model.DataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductCustomWorkflowDefinition;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDomain;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDomainCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraft;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftDataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftPrototype;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftSummaryDataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftVersionRelease;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftsPager;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductIdentity;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductOrderAccessRequest;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductPart;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductRelease;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductReleaseCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductReleaseDataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductReleaseSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductReleaseSummaryDataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductReleasesPager;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductRequestForm;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductStatisticsCounts;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersion;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersionCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersionDataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersionSummary;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersionSummaryDataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductWorkflows;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductsPager;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteCommunityMemberOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDeliveryMethodOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteWorkflowDefinitionOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethod;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodConfig;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodConfigItem;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodPropertiesModel;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodReference;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodRes;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodResCollection;
import com.ibm.cloud.dph_services.dph.v1.model.Description;
import com.ibm.cloud.dph_services.dph.v1.model.Domain;
import com.ibm.cloud.dph_services.dph.v1.model.DomainRequestNewProductSettings;
import com.ibm.cloud.dph_services.dph.v1.model.DomainWorkflowSettings;
import com.ibm.cloud.dph_services.dph.v1.model.EngineDetailsModel;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorExtraResource;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorMessage;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorModelResource;
import com.ibm.cloud.dph_services.dph.v1.model.FieldValidation;
import com.ibm.cloud.dph_services.dph.v1.model.FirstPage;
import com.ibm.cloud.dph_services.dph.v1.model.FormField;
import com.ibm.cloud.dph_services.dph.v1.model.FormSection;
import com.ibm.cloud.dph_services.dph.v1.model.GetContractTemplatesByDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetContractTermsInSpecifiedFormatOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataContractTestResultsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductByDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductDraftContractTermsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductReleaseOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductStatisticsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataSharesOverTimeStatisticsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDataSharesOverTimeStatisticsPager;
import com.ibm.cloud.dph_services.dph.v1.model.GetDeliveryConfigurationOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDeliveryMethodOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetInitializeStatusOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetPublishedDataProductDraftContractTermsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetReleaseContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetRevokeAccessProcessStateOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetS3BucketValidationOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetServiceIdCredentialsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetSubscriptionListOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetSubscriptionStatisticsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetTopDataProductStatisticsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetWorkflowDefinitionOptions;
import com.ibm.cloud.dph_services.dph.v1.model.GetWorkflowSettingsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.InitializeOptions;
import com.ibm.cloud.dph_services.dph.v1.model.InitializeResource;
import com.ibm.cloud.dph_services.dph.v1.model.InitializeSubDomain;
import com.ibm.cloud.dph_services.dph.v1.model.InitializedOption;
import com.ibm.cloud.dph_services.dph.v1.model.JsonPatchOperation;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductDomainsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductDraftsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductReleasesOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDeliveryMethodsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListRetiredDataProductReleasesLatestOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListWorkflowDefinitionsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ManageApiKeysOptions;
import com.ibm.cloud.dph_services.dph.v1.model.MemberRolesSchema;
import com.ibm.cloud.dph_services.dph.v1.model.NextPage;
import com.ibm.cloud.dph_services.dph.v1.model.Overview;
import com.ibm.cloud.dph_services.dph.v1.model.PeriodBucketDetails;
import com.ibm.cloud.dph_services.dph.v1.model.Pricing;
import com.ibm.cloud.dph_services.dph.v1.model.ProducerInputModel;
import com.ibm.cloud.dph_services.dph.v1.model.PropertiesSchema;
import com.ibm.cloud.dph_services.dph.v1.model.ProvidedCatalogWorkflows;
import com.ibm.cloud.dph_services.dph.v1.model.ProvidedWorkflowResource;
import com.ibm.cloud.dph_services.dph.v1.model.PublishDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.QueryValue;
import com.ibm.cloud.dph_services.dph.v1.model.ReinitiateDataAssetVisualizationOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ReplaceDataProductDraftContractTermsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.RetireDataProductReleaseOptions;
import com.ibm.cloud.dph_services.dph.v1.model.RetiredDataProductReleasesLatestPager;
import com.ibm.cloud.dph_services.dph.v1.model.RevokeAccessResponse;
import com.ibm.cloud.dph_services.dph.v1.model.RevokeAccessStateResponse;
import com.ibm.cloud.dph_services.dph.v1.model.Roles;
import com.ibm.cloud.dph_services.dph.v1.model.SearchAssetPaginationInfo;
import com.ibm.cloud.dph_services.dph.v1.model.ServerMapping;
import com.ibm.cloud.dph_services.dph.v1.model.ServiceIdCredentials;
import com.ibm.cloud.dph_services.dph.v1.model.SettingsForSingleWorkflow;
import com.ibm.cloud.dph_services.dph.v1.model.SharesOverTimeStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.Subscription;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionConnection;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionItemProperties;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionItemPropertiesConsumerInput;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionListAssetListItem;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionListAssetListItemAsset;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionListModal;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionListModalItem;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionResponse;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionStatisticsCounts;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionsListStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.TopDataProductsResponseModel;
import com.ibm.cloud.dph_services.dph.v1.model.TopDataProductsStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDataProductDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDataProductDraftContractTermsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDataProductReleaseOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDeliveryConfigurationOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDeliveryMethodOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateSubscriptionItemOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateWorkflowDefinitionOptions;
import com.ibm.cloud.dph_services.dph.v1.model.UpdateWorkflowSettingsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.Visualization;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinition;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionCollection;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionConfigurationIdentity;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionReference;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionWorkflowConfiguration;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionsPager;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowTypeReference;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.NoAuthAuthenticator;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import com.ibm.cloud.sdk.core.util.RequestUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the Dph service.
 */
public class DphTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected Dph dphService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    new Dph(serviceName, null);
  }

  // Test the getInitializeStatus operation with a valid options model parameter
  @Test
  public void testGetInitializeStatusWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"href\": \"https://api.example.com/configuration/initialize/status?catalog_id=d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"status\": \"not_started\", \"trace\": \"trace\", \"errors\": [{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}], \"last_started_at\": \"2023-08-21T15:24:06.021Z\", \"last_finished_at\": \"2023-08-21T20:24:34.450Z\", \"initialized_options\": [{\"name\": \"name\", \"version\": 1}], \"workflows\": {\"data_access\": {\"definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}, \"request_new_product\": {\"definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}}";
    String getInitializeStatusPath = "/data_product_exchange/v1/configuration/initialize/status";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetInitializeStatusOptions model
    GetInitializeStatusOptions getInitializeStatusOptionsModel = new GetInitializeStatusOptions.Builder()
      .containerId("testString")
      .build();

    // Invoke getInitializeStatus() with a valid options model and verify the result
    Response<InitializeResource> response = dphService.getInitializeStatus(getInitializeStatusOptionsModel).execute();
    assertNotNull(response);
    InitializeResource responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getInitializeStatusPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the getInitializeStatus operation with and without retries enabled
  @Test
  public void testGetInitializeStatusWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetInitializeStatusWOptions();

    dphService.disableRetries();
    testGetInitializeStatusWOptions();
  }

  // Test the getServiceIdCredentials operation with a valid options model parameter
  @Test
  public void testGetServiceIdCredentialsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"data-product-admin-service-id-API-key\", \"created_at\": \"2019-01-01T12:00:00.000Z\"}";
    String getServiceIdCredentialsPath = "/data_product_exchange/v1/configuration/credentials";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetServiceIdCredentialsOptions model
    GetServiceIdCredentialsOptions getServiceIdCredentialsOptionsModel = new GetServiceIdCredentialsOptions();

    // Invoke getServiceIdCredentials() with a valid options model and verify the result
    Response<ServiceIdCredentials> response = dphService.getServiceIdCredentials(getServiceIdCredentialsOptionsModel).execute();
    assertNotNull(response);
    ServiceIdCredentials responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getServiceIdCredentialsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getServiceIdCredentials operation with and without retries enabled
  @Test
  public void testGetServiceIdCredentialsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetServiceIdCredentialsWOptions();

    dphService.disableRetries();
    testGetServiceIdCredentialsWOptions();
  }

  // Test the initialize operation with a valid options model parameter
  @Test
  public void testInitializeWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"href\": \"https://api.example.com/configuration/initialize/status?catalog_id=d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"status\": \"not_started\", \"trace\": \"trace\", \"errors\": [{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}], \"last_started_at\": \"2023-08-21T15:24:06.021Z\", \"last_finished_at\": \"2023-08-21T20:24:34.450Z\", \"initialized_options\": [{\"name\": \"name\", \"version\": 1}], \"workflows\": {\"data_access\": {\"definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}, \"request_new_product\": {\"definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}}";
    String initializePath = "/data_product_exchange/v1/configuration/initialize";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(202)
      .setBody(mockResponseBody));

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();

    // Construct an instance of the InitializeOptions model
    InitializeOptions initializeOptionsModel = new InitializeOptions.Builder()
      .container(containerReferenceModel)
      .include(java.util.Arrays.asList("delivery_methods", "domains_multi_industry", "data_product_samples", "workflows", "project", "catalog_configurations"))
      .build();

    // Invoke initialize() with a valid options model and verify the result
    Response<InitializeResource> response = dphService.initialize(initializeOptionsModel).execute();
    assertNotNull(response);
    InitializeResource responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, initializePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the initialize operation with and without retries enabled
  @Test
  public void testInitializeWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testInitializeWOptions();

    dphService.disableRetries();
    testInitializeWOptions();
  }

  // Test the getDeliveryConfiguration operation with a valid options model parameter
  @Test
  public void testGetDeliveryConfigurationWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"delivery_methods\": [{\"name\": \"Snowflake-DirectAccess\", \"enabled\": true, \"resource_key\": \"data_product_hub_delivery_method_snowflake-direct-access\"}], \"persist_consumer_connection\": false}";
    String getDeliveryConfigurationPath = "/data_product_exchange/v1/configuration/delivery";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDeliveryConfigurationOptions model
    GetDeliveryConfigurationOptions getDeliveryConfigurationOptionsModel = new GetDeliveryConfigurationOptions.Builder()
      .containerId("testString")
      .build();

    // Invoke getDeliveryConfiguration() with a valid options model and verify the result
    Response<DeliveryMethodConfig> response = dphService.getDeliveryConfiguration(getDeliveryConfigurationOptionsModel).execute();
    assertNotNull(response);
    DeliveryMethodConfig responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDeliveryConfigurationPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the getDeliveryConfiguration operation with and without retries enabled
  @Test
  public void testGetDeliveryConfigurationWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDeliveryConfigurationWOptions();

    dphService.disableRetries();
    testGetDeliveryConfigurationWOptions();
  }

  // Test the updateDeliveryConfiguration operation with a valid options model parameter
  @Test
  public void testUpdateDeliveryConfigurationWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"delivery_methods\": [{\"name\": \"Snowflake-DirectAccess\", \"enabled\": true, \"resource_key\": \"data_product_hub_delivery_method_snowflake-direct-access\"}], \"persist_consumer_connection\": false}";
    String updateDeliveryConfigurationPath = "/data_product_exchange/v1/configuration/delivery";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDeliveryConfigurationOptions model
    UpdateDeliveryConfigurationOptions updateDeliveryConfigurationOptionsModel = new UpdateDeliveryConfigurationOptions.Builder()
      .containerId("testString")
      .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDeliveryConfiguration() with a valid options model and verify the result
    Response<DeliveryMethodConfig> response = dphService.updateDeliveryConfiguration(updateDeliveryConfigurationOptionsModel).execute();
    assertNotNull(response);
    DeliveryMethodConfig responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDeliveryConfigurationPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the updateDeliveryConfiguration operation with and without retries enabled
  @Test
  public void testUpdateDeliveryConfigurationWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDeliveryConfigurationWOptions();

    dphService.disableRetries();
    testUpdateDeliveryConfigurationWOptions();
  }

  // Test the updateDeliveryConfiguration operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDeliveryConfigurationNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDeliveryConfiguration(null).execute();
  }

  // Test the manageApiKeys operation with a valid options model parameter
  @Test
  public void testManageApiKeysWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String manageApiKeysPath = "/data_product_exchange/v1/configuration/rotate_credentials";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the ManageApiKeysOptions model
    ManageApiKeysOptions manageApiKeysOptionsModel = new ManageApiKeysOptions();

    // Invoke manageApiKeys() with a valid options model and verify the result
    Response<Void> response = dphService.manageApiKeys(manageApiKeysOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, manageApiKeysPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the manageApiKeys operation with and without retries enabled
  @Test
  public void testManageApiKeysWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testManageApiKeysWOptions();

    dphService.disableRetries();
    testManageApiKeysWOptions();
  }

  // Test the deleteCommunityMember operation with a valid options model parameter
  @Test
  public void testDeleteCommunityMemberWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String deleteCommunityMemberPath = "/data_product_exchange/v1/community/testString/members/testString";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteCommunityMemberOptions model
    DeleteCommunityMemberOptions deleteCommunityMemberOptionsModel = new DeleteCommunityMemberOptions.Builder()
      .containerId("testString")
      .memberId("testString")
      .memberType("all")
      .build();

    // Invoke deleteCommunityMember() with a valid options model and verify the result
    Response<Void> response = dphService.deleteCommunityMember(deleteCommunityMemberOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteCommunityMemberPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("member_type"), "all");
  }

  // Test the deleteCommunityMember operation with and without retries enabled
  @Test
  public void testDeleteCommunityMemberWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testDeleteCommunityMemberWOptions();

    dphService.disableRetries();
    testDeleteCommunityMemberWOptions();
  }

  // Test the deleteCommunityMember operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteCommunityMemberNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.deleteCommunityMember(null).execute();
  }

  // Test the createDataAssetVisualization operation with a valid options model parameter
  @Test
  public void testCreateDataAssetVisualizationWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"results\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String createDataAssetVisualizationPath = "/data_product_exchange/v1/data_asset/visualization";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the Visualization model
    Visualization visualizationModel = new Visualization.Builder()
      .id("testString")
      .name("testString")
      .build();

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("2be8f727-c5d2-4cb0-9216-f9888f428048")
      .type("catalog")
      .build();

    // Construct an instance of the AssetReference model
    AssetReference assetReferenceModel = new AssetReference.Builder()
      .id("caeee3f3-756e-47d5-846d-da4600809e22")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ErrorMessage model
    ErrorMessage errorMessageModel = new ErrorMessage.Builder()
      .code("testString")
      .message("testString")
      .build();

    // Construct an instance of the DataAssetRelationship model
    DataAssetRelationship dataAssetRelationshipModel = new DataAssetRelationship.Builder()
      .visualization(visualizationModel)
      .asset(assetReferenceModel)
      .relatedAsset(assetReferenceModel)
      .error(errorMessageModel)
      .build();

    // Construct an instance of the CreateDataAssetVisualizationOptions model
    CreateDataAssetVisualizationOptions createDataAssetVisualizationOptionsModel = new CreateDataAssetVisualizationOptions.Builder()
      .assets(java.util.Arrays.asList(dataAssetRelationshipModel))
      .build();

    // Invoke createDataAssetVisualization() with a valid options model and verify the result
    Response<DataAssetVisualizationRes> response = dphService.createDataAssetVisualization(createDataAssetVisualizationOptionsModel).execute();
    assertNotNull(response);
    DataAssetVisualizationRes responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDataAssetVisualizationPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createDataAssetVisualization operation with and without retries enabled
  @Test
  public void testCreateDataAssetVisualizationWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDataAssetVisualizationWOptions();

    dphService.disableRetries();
    testCreateDataAssetVisualizationWOptions();
  }

  // Test the reinitiateDataAssetVisualization operation with a valid options model parameter
  @Test
  public void testReinitiateDataAssetVisualizationWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"results\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String reinitiateDataAssetVisualizationPath = "/data_product_exchange/v1/data_asset/visualization/reinitiate";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the Visualization model
    Visualization visualizationModel = new Visualization.Builder()
      .id("testString")
      .name("testString")
      .build();

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("2be8f727-c5d2-4cb0-9216-f9888f428048")
      .type("catalog")
      .build();

    // Construct an instance of the AssetReference model
    AssetReference assetReferenceModel = new AssetReference.Builder()
      .id("caeee3f3-756e-47d5-846d-da4600809e22")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ErrorMessage model
    ErrorMessage errorMessageModel = new ErrorMessage.Builder()
      .code("testString")
      .message("testString")
      .build();

    // Construct an instance of the DataAssetRelationship model
    DataAssetRelationship dataAssetRelationshipModel = new DataAssetRelationship.Builder()
      .visualization(visualizationModel)
      .asset(assetReferenceModel)
      .relatedAsset(assetReferenceModel)
      .error(errorMessageModel)
      .build();

    // Construct an instance of the ReinitiateDataAssetVisualizationOptions model
    ReinitiateDataAssetVisualizationOptions reinitiateDataAssetVisualizationOptionsModel = new ReinitiateDataAssetVisualizationOptions.Builder()
      .assets(java.util.Arrays.asList(dataAssetRelationshipModel))
      .build();

    // Invoke reinitiateDataAssetVisualization() with a valid options model and verify the result
    Response<DataAssetVisualizationRes> response = dphService.reinitiateDataAssetVisualization(reinitiateDataAssetVisualizationOptionsModel).execute();
    assertNotNull(response);
    DataAssetVisualizationRes responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, reinitiateDataAssetVisualizationPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the reinitiateDataAssetVisualization operation with and without retries enabled
  @Test
  public void testReinitiateDataAssetVisualizationWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testReinitiateDataAssetVisualizationWOptions();

    dphService.disableRetries();
    testReinitiateDataAssetVisualizationWOptions();
  }

  // Test the listDataProducts operation with a valid options model parameter
  @Test
  public void testListDataProductsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"data_products\": [{\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"name\": \"name\", \"description\": \"description\", \"state\": \"draft\", \"version\": \"version\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by_user_iam_id\": \"publishedByUserIamId\", \"published_at\": \"2026-05-28T16:20:00.000Z\", \"is_restricted\": true}]}";
    String listDataProductsPath = "/data_product_exchange/v1/data_products";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListDataProductsOptions model
    ListDataProductsOptions listDataProductsOptionsModel = new ListDataProductsOptions.Builder()
      .limit(Long.valueOf("10"))
      .start("testString")
      .name("testString")
      .domain("testString")
      .publishedBy("testString")
      .description("testString")
      .build();

    // Invoke listDataProducts() with a valid options model and verify the result
    Response<DataProductCollection> response = dphService.listDataProducts(listDataProductsOptionsModel).execute();
    assertNotNull(response);
    DataProductCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listDataProductsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("10"));
    assertEquals(query.get("start"), "testString");
    assertEquals(query.get("name"), "testString");
    assertEquals(query.get("domain"), "testString");
    assertEquals(query.get("published_by"), "testString");
    assertEquals(query.get("description"), "testString");
  }

  // Test the listDataProducts operation with and without retries enabled
  @Test
  public void testListDataProductsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListDataProductsWOptions();

    dphService.disableRetries();
    testListDataProductsWOptions();
  }

  // Test the listDataProducts operation using the DataProductsPager.getNext() method
  @Test
  public void testListDataProductsWithPagerGetNext() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"data_products\":[{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"name\":\"name\",\"description\":\"description\",\"state\":\"draft\",\"version\":\"version\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"published_by_user_iam_id\":\"publishedByUserIamId\",\"published_at\":\"2026-05-28T16:20:00.000Z\",\"is_restricted\":true}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"data_products\":[{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"name\":\"name\",\"description\":\"description\",\"state\":\"draft\",\"version\":\"version\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"published_by_user_iam_id\":\"publishedByUserIamId\",\"published_at\":\"2026-05-28T16:20:00.000Z\",\"is_restricted\":true}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListDataProductsOptions listDataProductsOptions = new ListDataProductsOptions.Builder()
      .limit(Long.valueOf("10"))
      .name("testString")
      .domain("testString")
      .publishedBy("testString")
      .description("testString")
      .build();

    List<DataProductSummary> allResults = new ArrayList<>();
    DataProductsPager pager = new DataProductsPager(dphService, listDataProductsOptions);
    while (pager.hasNext()) {
      List<DataProductSummary> nextPage = pager.getNext();
      assertNotNull(nextPage);
      allResults.addAll(nextPage);
    }
    assertEquals(allResults.size(), 2);
  }
  
  // Test the listDataProducts operation using the DataProductsPager.getAll() method
  @Test
  public void testListDataProductsWithPagerGetAll() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"data_products\":[{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"name\":\"name\",\"description\":\"description\",\"state\":\"draft\",\"version\":\"version\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"published_by_user_iam_id\":\"publishedByUserIamId\",\"published_at\":\"2026-05-28T16:20:00.000Z\",\"is_restricted\":true}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"data_products\":[{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"name\":\"name\",\"description\":\"description\",\"state\":\"draft\",\"version\":\"version\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"published_by_user_iam_id\":\"publishedByUserIamId\",\"published_at\":\"2026-05-28T16:20:00.000Z\",\"is_restricted\":true}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListDataProductsOptions listDataProductsOptions = new ListDataProductsOptions.Builder()
      .limit(Long.valueOf("10"))
      .name("testString")
      .domain("testString")
      .publishedBy("testString")
      .description("testString")
      .build();

    DataProductsPager pager = new DataProductsPager(dphService, listDataProductsOptions);
    List<DataProductSummary> allResults = pager.getAll();
    assertNotNull(allResults);
    assertEquals(allResults.size(), 2);
  }
  
  // Test the createDataProduct operation with a valid options model parameter
  @Test
  public void testCreateDataProductWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"name\": \"name\", \"description\": \"description\", \"state\": \"draft\", \"version\": \"version\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by_user_iam_id\": \"publishedByUserIamId\", \"published_at\": \"2026-05-28T16:20:00.000Z\", \"is_restricted\": true, \"latest_release\": {\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}, \"drafts\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String createDataProductPath = "/data_product_exchange/v1/data_products";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the DataProductDraftVersionRelease model
    DataProductDraftVersionRelease dataProductDraftVersionReleaseModel = new DataProductDraftVersionRelease.Builder()
      .id("18bdbde1-918e-4ecf-aa23-6727bf319e14")
      .build();

    // Construct an instance of the DataProductIdentity model
    DataProductIdentity dataProductIdentityModel = new DataProductIdentity.Builder()
      .id("b38df608-d34b-4d58-8136-ed25e6c6684e")
      .release(dataProductDraftVersionReleaseModel)
      .build();

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();

    // Construct an instance of the AssetReference model
    AssetReference assetReferenceModel = new AssetReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ContractTermsDocumentAttachment model
    ContractTermsDocumentAttachment contractTermsDocumentAttachmentModel = new ContractTermsDocumentAttachment.Builder()
      .id("testString")
      .build();

    // Construct an instance of the ContractTermsDocument model
    ContractTermsDocument contractTermsDocumentModel = new ContractTermsDocument.Builder()
      .url("testString")
      .type("terms_and_conditions")
      .name("testString")
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .attachment(contractTermsDocumentAttachmentModel)
      .uploadUrl("testString")
      .build();

    // Construct an instance of the Domain model
    Domain domainModel = new Domain.Builder()
      .id("testString")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ContractAuthoritativeDefinition model
    ContractAuthoritativeDefinition contractAuthoritativeDefinitionModel = new ContractAuthoritativeDefinition.Builder()
      .id("auth-def-001")
      .url("https://data.example.com/authoritative-source")
      .type("database")
      .description("This is the primary authoritative source for customer data")
      .build();

    // Construct an instance of the Overview model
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

    // Construct an instance of the ContractTemplateCustomProperty model
    ContractTemplateCustomProperty contractTemplateCustomPropertyModel = new ContractTemplateCustomProperty.Builder()
      .id("custom-prop-001")
      .property("customPropertyKey")
      .value("customPropertyValue")
      .description("This is a custom property for tracking purposes")
      .build();

    // Construct an instance of the Description model
    Description descriptionModel = new Description.Builder()
      .purpose("Used for customer behavior analysis.")
      .limitations("Data cannot be used for marketing.")
      .usage("Data should be used only for analytics.")
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractTemplateMember model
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

    // Construct an instance of the ContractTermsTeam model
    ContractTermsTeam contractTermsTeamModel = new ContractTermsTeam.Builder()
      .id("team-001")
      .name("Data Governance Team")
      .description("Team responsible for data governance and quality")
      .members(java.util.Arrays.asList(contractTemplateMemberModel))
      .tags(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();

    // Construct an instance of the Roles model
    Roles rolesModel = new Roles.Builder()
      .id("role-001")
      .role("owner")
      .access("read")
      .firstLevelApprovers("manager_user")
      .secondLevelApprovers("director_user")
      .description("Administrator role with full access")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the Pricing model
    Pricing pricingModel = new Pricing.Builder()
      .id("price-001")
      .amount("100.0")
      .currency("USD")
      .unit("megabyte")
      .build();

    // Construct an instance of the ContractTemplateSLAProperty model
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

    // Construct an instance of the ContractTemplateSLA model
    ContractTemplateSLA contractTemplateSlaModel = new ContractTemplateSLA.Builder()
      .defaultElement("Standard SLA Policy")
      .xProperties(java.util.Arrays.asList(contractTemplateSlaPropertyModel))
      .build();

    // Construct an instance of the ContractTemplateSupportAndCommunication model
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

    // Construct an instance of the ErrorMessage model
    ErrorMessage errorMessageModel = new ErrorMessage.Builder()
      .code("testString")
      .message("testString")
      .build();

    // Construct an instance of the DQContract model
    DQContract dqContractModel = new DQContract.Builder()
      .id("0ea9cf16-542f-4f3d-baf6-9e20da1939f8")
      .name("my contract")
      .version("1.2.3")
      .build();

    // Construct an instance of the DQConnection model
    DQConnection dqConnectionModel = new DQConnection.Builder()
      .id("e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9")
      .build();

    // Construct an instance of the DQServerMapping model
    DQServerMapping dqServerMappingModel = new DQServerMapping.Builder()
      .server("snowflake_1")
      .connection(dqConnectionModel)
      .build();

    // Construct an instance of the DQLogEntry model
    DQLogEntry dqLogEntryModel = new DQLogEntry.Builder()
      .level("error")
      .message("CDIWC6540E: Unexpected response from external service call")
      .timestamp(DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"))
      .build();

    // Construct an instance of the DQDataset model
    DQDataset dqDatasetModel = new DQDataset.Builder()
      .name("BNFT_PKG_PRCP")
      .assetId("019fd636-3693-453c-b857-ad857ddc9642")
      .field("CLAIM_ID")
      .build();

    // Construct an instance of the DQJobRun model
    DQJobRun dqJobRunModel = new DQJobRun.Builder()
      .id("run-67890")
      .state("completed")
      .build();

    // Construct an instance of the DQJob model
    DQJob dqJobModel = new DQJob.Builder()
      .id("job-12345")
      .run(dqJobRunModel)
      .build();

    // Construct an instance of the DQRule model
    DQRule dqRuleModel = new DQRule.Builder()
      .id("9e1c1ecb-5122-4dab-95ff-cf8c7f45261a")
      .name("test sql id 2")
      .job(dqJobModel)
      .build();

    // Construct an instance of the DQCheckResult model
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

    // Construct an instance of the DQSchemaValidationResult model
    DQSchemaValidationResult dqSchemaValidationResultModel = new DQSchemaValidationResult.Builder()
      .level("COLUMN")
      .message("Column 'CLAIM_ID' type mismatch.")
      .blocking(false)
      .columnName("CLAIM_ID")
      .actualValue("integer")
      .failureType("COLUMN_TYPE_MISMATCH")
      .expectedValue("string")
      .build();

    // Construct an instance of the DQPhysicalType model
    DQPhysicalType dqPhysicalTypeModel = new DQPhysicalType.Builder()
      .expected("table")
      .actual("table")
      .status("pass")
      .build();

    // Construct an instance of the DQColumnsSummary model
    DQColumnsSummary dqColumnsSummaryModel = new DQColumnsSummary.Builder()
      .expectedCount(Long.valueOf("6"))
      .actualCount(Long.valueOf("6"))
      .matchedCount(Long.valueOf("5"))
      .missingCount(Long.valueOf("1"))
      .unexpectedCount(Long.valueOf("1"))
      .build();

    // Construct an instance of the DQAssetSchemaValidation model
    DQAssetSchemaValidation dqAssetSchemaValidationModel = new DQAssetSchemaValidation.Builder()
      .status("fail")
      .exists(true)
      .physicalType(dqPhysicalTypeModel)
      .columnsSummary(dqColumnsSummaryModel)
      .missingColumns(java.util.Arrays.asList("testString"))
      .unexpectedColumns(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the DQColumnType model
    DQColumnType dqColumnTypeModel = new DQColumnType.Builder()
      .expectedLogicalType("string")
      .actualLogicalType("string")
      .expectedPhysicalType("VARCHAR(36)")
      .actualPhysicalType("VARCHAR(36)")
      .status("pass")
      .build();

    // Construct an instance of the DQColumnRequired model
    DQColumnRequired dqColumnRequiredModel = new DQColumnRequired.Builder()
      .expectedRequired(true)
      .actualNullable(false)
      .nullCount(Long.valueOf("0"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnPrimaryKey model
    DQColumnPrimaryKey dqColumnPrimaryKeyModel = new DQColumnPrimaryKey.Builder()
      .expectedPrimaryKey(true)
      .actualPrimaryKey(true)
      .expectedPosition(Long.valueOf("1"))
      .actualPosition(Long.valueOf("1"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnUnique model
    DQColumnUnique dqColumnUniqueModel = new DQColumnUnique.Builder()
      .expectedUnique(true)
      .duplicateCount(Long.valueOf("0"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnSchemaValidation model
    DQColumnSchemaValidation dqColumnSchemaValidationModel = new DQColumnSchemaValidation.Builder()
      .status("pass")
      .exists(true)
      .type(dqColumnTypeModel)
      .required(dqColumnRequiredModel)
      .primaryKey(dqColumnPrimaryKeyModel)
      .unique(dqColumnUniqueModel)
      .build();

    // Construct an instance of the DQCheckResultDetails model
    DQCheckResultDetails dqCheckResultDetailsModel = new DQCheckResultDetails.Builder()
      .testedRecordCount(Long.valueOf("1500000"))
      .passedRecordCount(Long.valueOf("1500000"))
      .failedRecordCount(Long.valueOf("0"))
      .failurePercentage(Double.valueOf("0.0"))
      .status("pass")
      .build();

    // Construct an instance of the DQQualityCheck model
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

    // Construct an instance of the DQColumn model
    DQColumn dqColumnModel = new DQColumn.Builder()
      .name("order_id")
      .physicalName("ORDER_ID")
      .status("pass")
      .schemaValidation(dqColumnSchemaValidationModel)
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();

    // Construct an instance of the DQDataAsset model
    DQDataAsset dqDataAssetModel = new DQDataAsset.Builder()
      .id("asset-cams-orders-001")
      .name("orders")
      .physicalName("TBL_ORDERS")
      .status("fail")
      .schemaValidation(dqAssetSchemaValidationModel)
      .columns(java.util.Arrays.asList(dqColumnModel))
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();

    // Construct an instance of the DQSchemaSummary model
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

    // Construct an instance of the DQQualitySummary model
    DQQualitySummary dqQualitySummaryModel = new DQQualitySummary.Builder()
      .status("fail")
      .totalChecks(Long.valueOf("8"))
      .passedChecks(Long.valueOf("6"))
      .failedChecks(Long.valueOf("2"))
      .errorChecks(Long.valueOf("0"))
      .build();

    // Construct an instance of the DQSummary model
    DQSummary dqSummaryModel = new DQSummary.Builder()
      .status("fail")
      .schemaValidation(dqSchemaSummaryModel)
      .dataQuality(dqQualitySummaryModel)
      .build();

    // Construct an instance of the DataContractDQTestResult model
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

    // Construct an instance of the ContractAsset model
    ContractAsset contractAssetModel = new ContractAsset.Builder()
      .name("testString")
      .id("testString")
      .build();

    // Construct an instance of the ContractServer model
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

    // Construct an instance of the ContractLogicalTypeOptions model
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

    // Construct an instance of the ContractQualityRule model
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

    // Construct an instance of the ContractSchemaRelationship model
    ContractSchemaRelationship contractSchemaRelationshipModel = new ContractSchemaRelationship.Builder()
      .type("foreignKey")
      .from(java.util.Arrays.asList("testString"))
      .to(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractSchemaProperty model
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

    // Construct an instance of the ContractSchema model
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

    // Construct an instance of the ContractTerms model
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

    // Construct an instance of the AssetPartReference model
    AssetPartReference assetPartReferenceModel = new AssetPartReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .type("data_asset")
      .build();

    // Construct an instance of the EngineDetailsModel model
    EngineDetailsModel engineDetailsModelModel = new EngineDetailsModel.Builder()
      .displayName("Iceberg Engine")
      .engineId("presto767")
      .enginePort("34567")
      .engineHost("a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud")
      .engineType("spark")
      .associatedCatalogs(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the ProducerInputModel model
    ProducerInputModel producerInputModelModel = new ProducerInputModel.Builder()
      .engineDetails(engineDetailsModelModel)
      .engines(java.util.Arrays.asList(engineDetailsModelModel))
      .accessTokenIds(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the DeliveryMethodPropertiesModel model
    DeliveryMethodPropertiesModel deliveryMethodPropertiesModelModel = new DeliveryMethodPropertiesModel.Builder()
      .producerInput(producerInputModelModel)
      .build();

    // Construct an instance of the DeliveryMethod model
    DeliveryMethod deliveryMethodModel = new DeliveryMethod.Builder()
      .id("09cf5fcc-cb9d-4995-a8e4-16517b25229f")
      .container(containerReferenceModel)
      .getproperties(deliveryMethodPropertiesModelModel)
      .build();

    // Construct an instance of the DataProductPart model
    DataProductPart dataProductPartModel = new DataProductPart.Builder()
      .asset(assetPartReferenceModel)
      .deliveryMethods(java.util.Arrays.asList(deliveryMethodModel))
      .build();

    // Construct an instance of the DataProductCustomWorkflowDefinition model
    DataProductCustomWorkflowDefinition dataProductCustomWorkflowDefinitionModel = new DataProductCustomWorkflowDefinition.Builder()
      .id("18bdbde1-918e-4ecf-aa23-6727bf319e14")
      .build();

    // Construct an instance of the DataProductOrderAccessRequest model
    DataProductOrderAccessRequest dataProductOrderAccessRequestModel = new DataProductOrderAccessRequest.Builder()
      .taskAssigneeUsers(java.util.Arrays.asList("testString"))
      .preApprovedUsers(java.util.Arrays.asList("testString"))
      .customWorkflowDefinition(dataProductCustomWorkflowDefinitionModel)
      .build();

    // Construct an instance of the DataProductWorkflows model
    DataProductWorkflows dataProductWorkflowsModel = new DataProductWorkflows.Builder()
      .orderAccessRequest(dataProductOrderAccessRequestModel)
      .build();

    // Construct an instance of the AssetListAccessControl model
    AssetListAccessControl assetListAccessControlModel = new AssetListAccessControl.Builder()
      .owner("IBMid-696000KYV9")
      .build();

    // Construct an instance of the ContainerIdentity model
    ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();

    // Construct an instance of the AssetPrototype model
    AssetPrototype assetPrototypeModel = new AssetPrototype.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .container(containerIdentityModel)
      .build();

    // Construct an instance of the DataProductDraftPrototype model
    DataProductDraftPrototype dataProductDraftPrototypeModel = new DataProductDraftPrototype.Builder()
      .version("1.0.0")
      .state("draft")
      .dataProduct(dataProductIdentityModel)
      .name("My New Data Product")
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

    // Construct an instance of the CreateDataProductOptions model
    CreateDataProductOptions createDataProductOptionsModel = new CreateDataProductOptions.Builder()
      .drafts(java.util.Arrays.asList(dataProductDraftPrototypeModel))
      .limit(Long.valueOf("200"))
      .start("testString")
      .name("testString")
      .domain("testString")
      .publishedBy("testString")
      .description("testString")
      .build();

    // Invoke createDataProduct() with a valid options model and verify the result
    Response<DataProduct> response = dphService.createDataProduct(createDataProductOptionsModel).execute();
    assertNotNull(response);
    DataProduct responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDataProductPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("200"));
    assertEquals(query.get("start"), "testString");
    assertEquals(query.get("name"), "testString");
    assertEquals(query.get("domain"), "testString");
    assertEquals(query.get("published_by"), "testString");
    assertEquals(query.get("description"), "testString");
  }

  // Test the createDataProduct operation with and without retries enabled
  @Test
  public void testCreateDataProductWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDataProductWOptions();

    dphService.disableRetries();
    testCreateDataProductWOptions();
  }

  // Test the createDataProduct operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDataProductNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDataProduct(null).execute();
  }

  // Test the getDataProduct operation with a valid options model parameter
  @Test
  public void testGetDataProductWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"name\": \"name\", \"description\": \"description\", \"state\": \"draft\", \"version\": \"version\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by_user_iam_id\": \"publishedByUserIamId\", \"published_at\": \"2026-05-28T16:20:00.000Z\", \"is_restricted\": true, \"latest_release\": {\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}, \"drafts\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String getDataProductPath = "/data_product_exchange/v1/data_products/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataProductOptions model
    GetDataProductOptions getDataProductOptionsModel = new GetDataProductOptions.Builder()
      .dataProductId("testString")
      .build();

    // Invoke getDataProduct() with a valid options model and verify the result
    Response<DataProduct> response = dphService.getDataProduct(getDataProductOptionsModel).execute();
    assertNotNull(response);
    DataProduct responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataProductPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getDataProduct operation with and without retries enabled
  @Test
  public void testGetDataProductWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataProductWOptions();

    dphService.disableRetries();
    testGetDataProductWOptions();
  }

  // Test the getDataProduct operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataProduct(null).execute();
  }

  // Test the completeDraftContractTermsDocument operation with a valid options model parameter
  @Test
  public void testCompleteDraftContractTermsDocumentWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}";
    String completeDraftContractTermsDocumentPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString/documents/testString/complete";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the CompleteDraftContractTermsDocumentOptions model
    CompleteDraftContractTermsDocumentOptions completeDraftContractTermsDocumentOptionsModel = new CompleteDraftContractTermsDocumentOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .documentId("testString")
      .build();

    // Invoke completeDraftContractTermsDocument() with a valid options model and verify the result
    Response<ContractTermsDocument> response = dphService.completeDraftContractTermsDocument(completeDraftContractTermsDocumentOptionsModel).execute();
    assertNotNull(response);
    ContractTermsDocument responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, completeDraftContractTermsDocumentPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the completeDraftContractTermsDocument operation with and without retries enabled
  @Test
  public void testCompleteDraftContractTermsDocumentWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCompleteDraftContractTermsDocumentWOptions();

    dphService.disableRetries();
    testCompleteDraftContractTermsDocumentWOptions();
  }

  // Test the completeDraftContractTermsDocument operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCompleteDraftContractTermsDocumentNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.completeDraftContractTermsDocument(null).execute();
  }

  // Test the completeDraftUploadFile operation with a valid options model parameter
  @Test
  public void testCompleteDraftUploadFileWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String completeDraftUploadFilePath = "/data_product_exchange/v1/data_products/testString/drafts/testString/upload_file/testString/complete";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the CompleteDraftUploadFileOptions model
    CompleteDraftUploadFileOptions completeDraftUploadFileOptionsModel = new CompleteDraftUploadFileOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .attachmentId("testString")
      .build();

    // Invoke completeDraftUploadFile() with a valid options model and verify the result
    Response<DataProductVersion> response = dphService.completeDraftUploadFile(completeDraftUploadFileOptionsModel).execute();
    assertNotNull(response);
    DataProductVersion responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, completeDraftUploadFilePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the completeDraftUploadFile operation with and without retries enabled
  @Test
  public void testCompleteDraftUploadFileWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCompleteDraftUploadFileWOptions();

    dphService.disableRetries();
    testCompleteDraftUploadFileWOptions();
  }

  // Test the completeDraftUploadFile operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCompleteDraftUploadFileNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.completeDraftUploadFile(null).execute();
  }

  // Test the listDataProductDrafts operation with a valid options model parameter
  @Test
  public void testListDataProductDraftsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"drafts\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String listDataProductDraftsPath = "/data_product_exchange/v1/data_products/testString/drafts";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListDataProductDraftsOptions model
    ListDataProductDraftsOptions listDataProductDraftsOptionsModel = new ListDataProductDraftsOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .version("testString")
      .limit(Long.valueOf("10"))
      .start("testString")
      .page(Long.valueOf("1"))
      .build();

    // Invoke listDataProductDrafts() with a valid options model and verify the result
    Response<DataProductDraftCollection> response = dphService.listDataProductDrafts(listDataProductDraftsOptionsModel).execute();
    assertNotNull(response);
    DataProductDraftCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listDataProductDraftsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("asset.container.id"), "testString");
    assertEquals(query.get("version"), "testString");
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("10"));
    assertEquals(query.get("start"), "testString");
    assertEquals(Long.valueOf(query.get("page")), Long.valueOf("1"));
  }

  // Test the listDataProductDrafts operation with and without retries enabled
  @Test
  public void testListDataProductDraftsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListDataProductDraftsWOptions();

    dphService.disableRetries();
    testListDataProductDraftsWOptions();
  }

  // Test the listDataProductDrafts operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testListDataProductDraftsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.listDataProductDrafts(null).execute();
  }

  // Test the listDataProductDrafts operation using the DataProductDraftsPager.getNext() method
  @Test
  public void testListDataProductDraftsWithPagerGetNext() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"drafts\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"drafts\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListDataProductDraftsOptions listDataProductDraftsOptions = new ListDataProductDraftsOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .version("testString")
      .limit(Long.valueOf("10"))
      .page(Long.valueOf("1"))
      .build();

    List<DataProductDraftSummary> allResults = new ArrayList<>();
    DataProductDraftsPager pager = new DataProductDraftsPager(dphService, listDataProductDraftsOptions);
    while (pager.hasNext()) {
      List<DataProductDraftSummary> nextPage = pager.getNext();
      assertNotNull(nextPage);
      allResults.addAll(nextPage);
    }
    assertEquals(allResults.size(), 2);
  }
  
  // Test the listDataProductDrafts operation using the DataProductDraftsPager.getAll() method
  @Test
  public void testListDataProductDraftsWithPagerGetAll() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"drafts\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"drafts\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListDataProductDraftsOptions listDataProductDraftsOptions = new ListDataProductDraftsOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .version("testString")
      .limit(Long.valueOf("10"))
      .page(Long.valueOf("1"))
      .build();

    DataProductDraftsPager pager = new DataProductDraftsPager(dphService, listDataProductDraftsOptions);
    List<DataProductDraftSummary> allResults = pager.getAll();
    assertNotNull(allResults);
    assertEquals(allResults.size(), 2);
  }
  
  // Test the createDataProductDraft operation with a valid options model parameter
  @Test
  public void testCreateDataProductDraftWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String createDataProductDraftPath = "/data_product_exchange/v1/data_products/testString/drafts";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the ContainerIdentity model
    ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();

    // Construct an instance of the AssetPrototype model
    AssetPrototype assetPrototypeModel = new AssetPrototype.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .container(containerIdentityModel)
      .build();

    // Construct an instance of the DataProductDraftVersionRelease model
    DataProductDraftVersionRelease dataProductDraftVersionReleaseModel = new DataProductDraftVersionRelease.Builder()
      .id("8bf83660-11fe-4427-a72a-8d8359af24e3")
      .build();

    // Construct an instance of the DataProductIdentity model
    DataProductIdentity dataProductIdentityModel = new DataProductIdentity.Builder()
      .id("b38df608-d34b-4d58-8136-ed25e6c6684e")
      .release(dataProductDraftVersionReleaseModel)
      .build();

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();

    // Construct an instance of the AssetReference model
    AssetReference assetReferenceModel = new AssetReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ContractTermsDocumentAttachment model
    ContractTermsDocumentAttachment contractTermsDocumentAttachmentModel = new ContractTermsDocumentAttachment.Builder()
      .id("testString")
      .build();

    // Construct an instance of the ContractTermsDocument model
    ContractTermsDocument contractTermsDocumentModel = new ContractTermsDocument.Builder()
      .url("testString")
      .type("terms_and_conditions")
      .name("testString")
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .attachment(contractTermsDocumentAttachmentModel)
      .uploadUrl("testString")
      .build();

    // Construct an instance of the Domain model
    Domain domainModel = new Domain.Builder()
      .id("testString")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ContractAuthoritativeDefinition model
    ContractAuthoritativeDefinition contractAuthoritativeDefinitionModel = new ContractAuthoritativeDefinition.Builder()
      .id("auth-def-001")
      .url("https://data.example.com/authoritative-source")
      .type("database")
      .description("This is the primary authoritative source for customer data")
      .build();

    // Construct an instance of the Overview model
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

    // Construct an instance of the ContractTemplateCustomProperty model
    ContractTemplateCustomProperty contractTemplateCustomPropertyModel = new ContractTemplateCustomProperty.Builder()
      .id("custom-prop-001")
      .property("customPropertyKey")
      .value("customPropertyValue")
      .description("This is a custom property for tracking purposes")
      .build();

    // Construct an instance of the Description model
    Description descriptionModel = new Description.Builder()
      .purpose("Used for customer behavior analysis.")
      .limitations("Data cannot be used for marketing.")
      .usage("Data should be used only for analytics.")
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractTemplateMember model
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

    // Construct an instance of the ContractTermsTeam model
    ContractTermsTeam contractTermsTeamModel = new ContractTermsTeam.Builder()
      .id("team-001")
      .name("Data Governance Team")
      .description("Team responsible for data governance and quality")
      .members(java.util.Arrays.asList(contractTemplateMemberModel))
      .tags(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();

    // Construct an instance of the Roles model
    Roles rolesModel = new Roles.Builder()
      .id("role-001")
      .role("owner")
      .access("read")
      .firstLevelApprovers("manager_user")
      .secondLevelApprovers("director_user")
      .description("Administrator role with full access")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the Pricing model
    Pricing pricingModel = new Pricing.Builder()
      .id("price-001")
      .amount("100.0")
      .currency("USD")
      .unit("megabyte")
      .build();

    // Construct an instance of the ContractTemplateSLAProperty model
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

    // Construct an instance of the ContractTemplateSLA model
    ContractTemplateSLA contractTemplateSlaModel = new ContractTemplateSLA.Builder()
      .defaultElement("Standard SLA Policy")
      .xProperties(java.util.Arrays.asList(contractTemplateSlaPropertyModel))
      .build();

    // Construct an instance of the ContractTemplateSupportAndCommunication model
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

    // Construct an instance of the ErrorMessage model
    ErrorMessage errorMessageModel = new ErrorMessage.Builder()
      .code("testString")
      .message("testString")
      .build();

    // Construct an instance of the DQContract model
    DQContract dqContractModel = new DQContract.Builder()
      .id("0ea9cf16-542f-4f3d-baf6-9e20da1939f8")
      .name("my contract")
      .version("1.2.3")
      .build();

    // Construct an instance of the DQConnection model
    DQConnection dqConnectionModel = new DQConnection.Builder()
      .id("e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9")
      .build();

    // Construct an instance of the DQServerMapping model
    DQServerMapping dqServerMappingModel = new DQServerMapping.Builder()
      .server("snowflake_1")
      .connection(dqConnectionModel)
      .build();

    // Construct an instance of the DQLogEntry model
    DQLogEntry dqLogEntryModel = new DQLogEntry.Builder()
      .level("error")
      .message("CDIWC6540E: Unexpected response from external service call")
      .timestamp(DateUtils.parseAsDateTime("2026-01-18T16:18:15.155Z"))
      .build();

    // Construct an instance of the DQDataset model
    DQDataset dqDatasetModel = new DQDataset.Builder()
      .name("BNFT_PKG_PRCP")
      .assetId("019fd636-3693-453c-b857-ad857ddc9642")
      .field("CLAIM_ID")
      .build();

    // Construct an instance of the DQJobRun model
    DQJobRun dqJobRunModel = new DQJobRun.Builder()
      .id("run-67890")
      .state("completed")
      .build();

    // Construct an instance of the DQJob model
    DQJob dqJobModel = new DQJob.Builder()
      .id("job-12345")
      .run(dqJobRunModel)
      .build();

    // Construct an instance of the DQRule model
    DQRule dqRuleModel = new DQRule.Builder()
      .id("9e1c1ecb-5122-4dab-95ff-cf8c7f45261a")
      .name("test sql id 2")
      .job(dqJobModel)
      .build();

    // Construct an instance of the DQCheckResult model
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

    // Construct an instance of the DQSchemaValidationResult model
    DQSchemaValidationResult dqSchemaValidationResultModel = new DQSchemaValidationResult.Builder()
      .level("COLUMN")
      .message("Column 'CLAIM_ID' type mismatch.")
      .blocking(false)
      .columnName("CLAIM_ID")
      .actualValue("integer")
      .failureType("COLUMN_TYPE_MISMATCH")
      .expectedValue("string")
      .build();

    // Construct an instance of the DQPhysicalType model
    DQPhysicalType dqPhysicalTypeModel = new DQPhysicalType.Builder()
      .expected("table")
      .actual("table")
      .status("pass")
      .build();

    // Construct an instance of the DQColumnsSummary model
    DQColumnsSummary dqColumnsSummaryModel = new DQColumnsSummary.Builder()
      .expectedCount(Long.valueOf("6"))
      .actualCount(Long.valueOf("6"))
      .matchedCount(Long.valueOf("5"))
      .missingCount(Long.valueOf("1"))
      .unexpectedCount(Long.valueOf("1"))
      .build();

    // Construct an instance of the DQAssetSchemaValidation model
    DQAssetSchemaValidation dqAssetSchemaValidationModel = new DQAssetSchemaValidation.Builder()
      .status("fail")
      .exists(true)
      .physicalType(dqPhysicalTypeModel)
      .columnsSummary(dqColumnsSummaryModel)
      .missingColumns(java.util.Arrays.asList("testString"))
      .unexpectedColumns(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the DQColumnType model
    DQColumnType dqColumnTypeModel = new DQColumnType.Builder()
      .expectedLogicalType("string")
      .actualLogicalType("string")
      .expectedPhysicalType("VARCHAR(36)")
      .actualPhysicalType("VARCHAR(36)")
      .status("pass")
      .build();

    // Construct an instance of the DQColumnRequired model
    DQColumnRequired dqColumnRequiredModel = new DQColumnRequired.Builder()
      .expectedRequired(true)
      .actualNullable(false)
      .nullCount(Long.valueOf("0"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnPrimaryKey model
    DQColumnPrimaryKey dqColumnPrimaryKeyModel = new DQColumnPrimaryKey.Builder()
      .expectedPrimaryKey(true)
      .actualPrimaryKey(true)
      .expectedPosition(Long.valueOf("1"))
      .actualPosition(Long.valueOf("1"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnUnique model
    DQColumnUnique dqColumnUniqueModel = new DQColumnUnique.Builder()
      .expectedUnique(true)
      .duplicateCount(Long.valueOf("0"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnSchemaValidation model
    DQColumnSchemaValidation dqColumnSchemaValidationModel = new DQColumnSchemaValidation.Builder()
      .status("pass")
      .exists(true)
      .type(dqColumnTypeModel)
      .required(dqColumnRequiredModel)
      .primaryKey(dqColumnPrimaryKeyModel)
      .unique(dqColumnUniqueModel)
      .build();

    // Construct an instance of the DQCheckResultDetails model
    DQCheckResultDetails dqCheckResultDetailsModel = new DQCheckResultDetails.Builder()
      .testedRecordCount(Long.valueOf("1500000"))
      .passedRecordCount(Long.valueOf("1500000"))
      .failedRecordCount(Long.valueOf("0"))
      .failurePercentage(Double.valueOf("0.0"))
      .status("pass")
      .build();

    // Construct an instance of the DQQualityCheck model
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

    // Construct an instance of the DQColumn model
    DQColumn dqColumnModel = new DQColumn.Builder()
      .name("order_id")
      .physicalName("ORDER_ID")
      .status("pass")
      .schemaValidation(dqColumnSchemaValidationModel)
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();

    // Construct an instance of the DQDataAsset model
    DQDataAsset dqDataAssetModel = new DQDataAsset.Builder()
      .id("asset-cams-orders-001")
      .name("orders")
      .physicalName("TBL_ORDERS")
      .status("fail")
      .schemaValidation(dqAssetSchemaValidationModel)
      .columns(java.util.Arrays.asList(dqColumnModel))
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();

    // Construct an instance of the DQSchemaSummary model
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

    // Construct an instance of the DQQualitySummary model
    DQQualitySummary dqQualitySummaryModel = new DQQualitySummary.Builder()
      .status("fail")
      .totalChecks(Long.valueOf("8"))
      .passedChecks(Long.valueOf("6"))
      .failedChecks(Long.valueOf("2"))
      .errorChecks(Long.valueOf("0"))
      .build();

    // Construct an instance of the DQSummary model
    DQSummary dqSummaryModel = new DQSummary.Builder()
      .status("fail")
      .schemaValidation(dqSchemaSummaryModel)
      .dataQuality(dqQualitySummaryModel)
      .build();

    // Construct an instance of the DataContractDQTestResult model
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

    // Construct an instance of the ContractAsset model
    ContractAsset contractAssetModel = new ContractAsset.Builder()
      .name("testString")
      .id("testString")
      .build();

    // Construct an instance of the ContractServer model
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

    // Construct an instance of the ContractLogicalTypeOptions model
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

    // Construct an instance of the ContractQualityRule model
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

    // Construct an instance of the ContractSchemaRelationship model
    ContractSchemaRelationship contractSchemaRelationshipModel = new ContractSchemaRelationship.Builder()
      .type("foreignKey")
      .from(java.util.Arrays.asList("testString"))
      .to(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractSchemaProperty model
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

    // Construct an instance of the ContractSchema model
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

    // Construct an instance of the ContractTerms model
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

    // Construct an instance of the AssetPartReference model
    AssetPartReference assetPartReferenceModel = new AssetPartReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .type("data_asset")
      .build();

    // Construct an instance of the EngineDetailsModel model
    EngineDetailsModel engineDetailsModelModel = new EngineDetailsModel.Builder()
      .displayName("Iceberg Engine")
      .engineId("presto767")
      .enginePort("34567")
      .engineHost("a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud")
      .engineType("spark")
      .associatedCatalogs(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the ProducerInputModel model
    ProducerInputModel producerInputModelModel = new ProducerInputModel.Builder()
      .engineDetails(engineDetailsModelModel)
      .engines(java.util.Arrays.asList(engineDetailsModelModel))
      .accessTokenIds(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the DeliveryMethodPropertiesModel model
    DeliveryMethodPropertiesModel deliveryMethodPropertiesModelModel = new DeliveryMethodPropertiesModel.Builder()
      .producerInput(producerInputModelModel)
      .build();

    // Construct an instance of the DeliveryMethod model
    DeliveryMethod deliveryMethodModel = new DeliveryMethod.Builder()
      .id("09cf5fcc-cb9d-4995-a8e4-16517b25229f")
      .container(containerReferenceModel)
      .getproperties(deliveryMethodPropertiesModelModel)
      .build();

    // Construct an instance of the DataProductPart model
    DataProductPart dataProductPartModel = new DataProductPart.Builder()
      .asset(assetPartReferenceModel)
      .deliveryMethods(java.util.Arrays.asList(deliveryMethodModel))
      .build();

    // Construct an instance of the DataProductCustomWorkflowDefinition model
    DataProductCustomWorkflowDefinition dataProductCustomWorkflowDefinitionModel = new DataProductCustomWorkflowDefinition.Builder()
      .id("18bdbde1-918e-4ecf-aa23-6727bf319e14")
      .build();

    // Construct an instance of the DataProductOrderAccessRequest model
    DataProductOrderAccessRequest dataProductOrderAccessRequestModel = new DataProductOrderAccessRequest.Builder()
      .taskAssigneeUsers(java.util.Arrays.asList("testString"))
      .preApprovedUsers(java.util.Arrays.asList("testString"))
      .customWorkflowDefinition(dataProductCustomWorkflowDefinitionModel)
      .build();

    // Construct an instance of the DataProductWorkflows model
    DataProductWorkflows dataProductWorkflowsModel = new DataProductWorkflows.Builder()
      .orderAccessRequest(dataProductOrderAccessRequestModel)
      .build();

    // Construct an instance of the AssetListAccessControl model
    AssetListAccessControl assetListAccessControlModel = new AssetListAccessControl.Builder()
      .owner("IBMid-696000KYV9")
      .build();

    // Construct an instance of the CreateDataProductDraftOptions model
    CreateDataProductDraftOptions createDataProductDraftOptionsModel = new CreateDataProductDraftOptions.Builder()
      .dataProductId("testString")
      .state("draft")
      .asset(assetPrototypeModel)
      .version("1.2.0")
      .dataProduct(dataProductIdentityModel)
      .name("testString")
      .description("testString")
      .tags(java.util.Arrays.asList("testString"))
      .types(java.util.Arrays.asList("data"))
      .contractTerms(java.util.Arrays.asList(contractTermsModel))
      .domain(domainModel)
      .partsOut(java.util.Arrays.asList(dataProductPartModel))
      .workflows(dataProductWorkflowsModel)
      .dataviewEnabled(true)
      .comments("testString")
      .accessControl(assetListAccessControlModel)
      .lastUpdatedAt(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .createdDate(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .publishedDate(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .subContainer(containerIdentityModel)
      .memberRoles(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .contractTestStatus("testString")
      .contractTestLastRunAt(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .isRestricted(true)
      .build();

    // Invoke createDataProductDraft() with a valid options model and verify the result
    Response<DataProductDraft> response = dphService.createDataProductDraft(createDataProductDraftOptionsModel).execute();
    assertNotNull(response);
    DataProductDraft responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDataProductDraftPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createDataProductDraft operation with and without retries enabled
  @Test
  public void testCreateDataProductDraftWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDataProductDraftWOptions();

    dphService.disableRetries();
    testCreateDataProductDraftWOptions();
  }

  // Test the createDataProductDraft operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDataProductDraftNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDataProductDraft(null).execute();
  }

  // Test the createDraftContractTermsDocument operation with a valid options model parameter
  @Test
  public void testCreateDraftContractTermsDocumentWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}";
    String createDraftContractTermsDocumentPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString/documents";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the CreateDraftContractTermsDocumentOptions model
    CreateDraftContractTermsDocumentOptions createDraftContractTermsDocumentOptionsModel = new CreateDraftContractTermsDocumentOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .type("terms_and_conditions")
      .name("Terms and conditions document")
      .url("testString")
      .build();

    // Invoke createDraftContractTermsDocument() with a valid options model and verify the result
    Response<ContractTermsDocument> response = dphService.createDraftContractTermsDocument(createDraftContractTermsDocumentOptionsModel).execute();
    assertNotNull(response);
    ContractTermsDocument responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDraftContractTermsDocumentPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createDraftContractTermsDocument operation with and without retries enabled
  @Test
  public void testCreateDraftContractTermsDocumentWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDraftContractTermsDocumentWOptions();

    dphService.disableRetries();
    testCreateDraftContractTermsDocumentWOptions();
  }

  // Test the createDraftContractTermsDocument operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDraftContractTermsDocumentNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDraftContractTermsDocument(null).execute();
  }

  // Test the createDataContractTestRun operation with a valid options model parameter
  @Test
  public void testCreateDataContractTestRunWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}";
    String createDataContractTestRunPath = "/data_product_exchange/v1/data_products/testString/drafts/data_quality/test_data_contract";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(202)
      .setBody(mockResponseBody));

    // Construct an instance of the ServerMapping model
    ServerMapping serverMappingModel = new ServerMapping.Builder()
      .serverName("Server name from contract")
      .connectionId("2b0bf220-079c-41ee-be56-0242ac120002")
      .build();

    // Construct an instance of the CreateDataContractTestRunOptions model
    CreateDataContractTestRunOptions createDataContractTestRunOptionsModel = new CreateDataContractTestRunOptions.Builder()
      .dataProductId("testString")
      .projectId("f29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .catalogId("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .assetIds(java.util.Arrays.asList("b50c42eb-7100-4b7a-8257-c196dbcca1cd", "c69c42eb-7100-4b7a-8257-c196dbcca1cd"))
      .serverMapping(java.util.Arrays.asList(serverMappingModel))
      .contractYaml("version: 1.0")
      .dataContractId("58be8340-2844-47ab-9528-c6d0cb235354")
      .contractTermsId("b50c42eb-7100-4b7a-8257-c196dbcca1cd@b50c42eb-7100-4b7a-8257-c196dbcca1cd")
      .draftId("b50c42eb-7100-4b7a-8257-c196dbcca1cd@b50c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();

    // Invoke createDataContractTestRun() with a valid options model and verify the result
    Response<DataContractDQTestResult> response = dphService.createDataContractTestRun(createDataContractTestRunOptionsModel).execute();
    assertNotNull(response);
    DataContractDQTestResult responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDataContractTestRunPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createDataContractTestRun operation with and without retries enabled
  @Test
  public void testCreateDataContractTestRunWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDataContractTestRunWOptions();

    dphService.disableRetries();
    testCreateDataContractTestRunWOptions();
  }

  // Test the createDataContractTestRun operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDataContractTestRunNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDataContractTestRun(null).execute();
  }

  // Test the getDataProductDraft operation with a valid options model parameter
  @Test
  public void testGetDataProductDraftWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String getDataProductDraftPath = "/data_product_exchange/v1/data_products/testString/drafts/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataProductDraftOptions model
    GetDataProductDraftOptions getDataProductDraftOptionsModel = new GetDataProductDraftOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .build();

    // Invoke getDataProductDraft() with a valid options model and verify the result
    Response<DataProductDraft> response = dphService.getDataProductDraft(getDataProductDraftOptionsModel).execute();
    assertNotNull(response);
    DataProductDraft responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataProductDraftPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getDataProductDraft operation with and without retries enabled
  @Test
  public void testGetDataProductDraftWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataProductDraftWOptions();

    dphService.disableRetries();
    testGetDataProductDraftWOptions();
  }

  // Test the getDataProductDraft operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductDraftNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataProductDraft(null).execute();
  }

  // Test the deleteDataProductDraft operation with a valid options model parameter
  @Test
  public void testDeleteDataProductDraftWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String deleteDataProductDraftPath = "/data_product_exchange/v1/data_products/testString/drafts/testString";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteDataProductDraftOptions model
    DeleteDataProductDraftOptions deleteDataProductDraftOptionsModel = new DeleteDataProductDraftOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .build();

    // Invoke deleteDataProductDraft() with a valid options model and verify the result
    Response<Void> response = dphService.deleteDataProductDraft(deleteDataProductDraftOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteDataProductDraftPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteDataProductDraft operation with and without retries enabled
  @Test
  public void testDeleteDataProductDraftWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testDeleteDataProductDraftWOptions();

    dphService.disableRetries();
    testDeleteDataProductDraftWOptions();
  }

  // Test the deleteDataProductDraft operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteDataProductDraftNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.deleteDataProductDraft(null).execute();
  }

  // Test the updateDataProductDraft operation with a valid options model parameter
  @Test
  public void testUpdateDataProductDraftWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String updateDataProductDraftPath = "/data_product_exchange/v1/data_products/testString/drafts/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDataProductDraftOptions model
    UpdateDataProductDraftOptions updateDataProductDraftOptionsModel = new UpdateDataProductDraftOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDataProductDraft() with a valid options model and verify the result
    Response<DataProductDraft> response = dphService.updateDataProductDraft(updateDataProductDraftOptionsModel).execute();
    assertNotNull(response);
    DataProductDraft responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDataProductDraftPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateDataProductDraft operation with and without retries enabled
  @Test
  public void testUpdateDataProductDraftWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDataProductDraftWOptions();

    dphService.disableRetries();
    testUpdateDataProductDraftWOptions();
  }

  // Test the updateDataProductDraft operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDataProductDraftNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDataProductDraft(null).execute();
  }

  // Test the getDraftContractTermsDocument operation with a valid options model parameter
  @Test
  public void testGetDraftContractTermsDocumentWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}";
    String getDraftContractTermsDocumentPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString/documents/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDraftContractTermsDocumentOptions model
    GetDraftContractTermsDocumentOptions getDraftContractTermsDocumentOptionsModel = new GetDraftContractTermsDocumentOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .documentId("testString")
      .build();

    // Invoke getDraftContractTermsDocument() with a valid options model and verify the result
    Response<ContractTermsDocument> response = dphService.getDraftContractTermsDocument(getDraftContractTermsDocumentOptionsModel).execute();
    assertNotNull(response);
    ContractTermsDocument responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDraftContractTermsDocumentPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getDraftContractTermsDocument operation with and without retries enabled
  @Test
  public void testGetDraftContractTermsDocumentWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDraftContractTermsDocumentWOptions();

    dphService.disableRetries();
    testGetDraftContractTermsDocumentWOptions();
  }

  // Test the getDraftContractTermsDocument operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDraftContractTermsDocumentNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDraftContractTermsDocument(null).execute();
  }

  // Test the deleteDraftContractTermsDocument operation with a valid options model parameter
  @Test
  public void testDeleteDraftContractTermsDocumentWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String deleteDraftContractTermsDocumentPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString/documents/testString";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteDraftContractTermsDocumentOptions model
    DeleteDraftContractTermsDocumentOptions deleteDraftContractTermsDocumentOptionsModel = new DeleteDraftContractTermsDocumentOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .documentId("testString")
      .build();

    // Invoke deleteDraftContractTermsDocument() with a valid options model and verify the result
    Response<Void> response = dphService.deleteDraftContractTermsDocument(deleteDraftContractTermsDocumentOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteDraftContractTermsDocumentPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteDraftContractTermsDocument operation with and without retries enabled
  @Test
  public void testDeleteDraftContractTermsDocumentWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testDeleteDraftContractTermsDocumentWOptions();

    dphService.disableRetries();
    testDeleteDraftContractTermsDocumentWOptions();
  }

  // Test the deleteDraftContractTermsDocument operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteDraftContractTermsDocumentNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.deleteDraftContractTermsDocument(null).execute();
  }

  // Test the updateDraftContractTermsDocument operation with a valid options model parameter
  @Test
  public void testUpdateDraftContractTermsDocumentWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}";
    String updateDraftContractTermsDocumentPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString/documents/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDraftContractTermsDocumentOptions model
    UpdateDraftContractTermsDocumentOptions updateDraftContractTermsDocumentOptionsModel = new UpdateDraftContractTermsDocumentOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .documentId("testString")
      .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDraftContractTermsDocument() with a valid options model and verify the result
    Response<ContractTermsDocument> response = dphService.updateDraftContractTermsDocument(updateDraftContractTermsDocumentOptionsModel).execute();
    assertNotNull(response);
    ContractTermsDocument responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDraftContractTermsDocumentPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateDraftContractTermsDocument operation with and without retries enabled
  @Test
  public void testUpdateDraftContractTermsDocumentWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDraftContractTermsDocumentWOptions();

    dphService.disableRetries();
    testUpdateDraftContractTermsDocumentWOptions();
  }

  // Test the updateDraftContractTermsDocument operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDraftContractTermsDocumentNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDraftContractTermsDocument(null).execute();
  }

  // Test the getDataProductDraftContractTerms operation with a valid options model parameter
  @Test
  public void testGetDataProductDraftContractTermsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}";
    String getDataProductDraftContractTermsPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataProductDraftContractTermsOptions model
    GetDataProductDraftContractTermsOptions getDataProductDraftContractTermsOptionsModel = new GetDataProductDraftContractTermsOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .accept("application/json")
      .includeContractDocuments(true)
      .autopopulateServerInformation(false)
      .serverId("testString")
      .triggerDqMigration(false)
      .autopopulateSchemaInformation(true)
      .build();

    // Invoke getDataProductDraftContractTerms() with a valid options model and verify the result
    Response<ContractTerms> response = dphService.getDataProductDraftContractTerms(getDataProductDraftContractTermsOptionsModel).execute();
    assertNotNull(response);
    ContractTerms responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataProductDraftContractTermsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("include_contract_documents")), Boolean.valueOf(true));
    assertEquals(Boolean.valueOf(query.get("autopopulate_server_information")), Boolean.valueOf(false));
    assertEquals(query.get("server_id"), "testString");
    assertEquals(Boolean.valueOf(query.get("trigger_dq_migration")), Boolean.valueOf(false));
    assertEquals(Boolean.valueOf(query.get("autopopulate_schema_information")), Boolean.valueOf(true));
  }

  // Test the getDataProductDraftContractTerms operation with and without retries enabled
  @Test
  public void testGetDataProductDraftContractTermsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataProductDraftContractTermsWOptions();

    dphService.disableRetries();
    testGetDataProductDraftContractTermsWOptions();
  }

  // Test the getDataProductDraftContractTerms operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductDraftContractTermsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataProductDraftContractTerms(null).execute();
  }

  // Test the replaceDataProductDraftContractTerms operation with a valid options model parameter
  @Test
  public void testReplaceDataProductDraftContractTermsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}";
    String replaceDataProductDraftContractTermsPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();

    // Construct an instance of the AssetReference model
    AssetReference assetReferenceModel = new AssetReference.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ContractTermsDocumentAttachment model
    ContractTermsDocumentAttachment contractTermsDocumentAttachmentModel = new ContractTermsDocumentAttachment.Builder()
      .id("testString")
      .build();

    // Construct an instance of the ContractTermsDocument model
    ContractTermsDocument contractTermsDocumentModel = new ContractTermsDocument.Builder()
      .url("https://ibm.com/document")
      .type("terms_and_conditions")
      .name("Terms and Conditions")
      .id("b38df608-d34b-4d58-8136-ed25e6c6684e")
      .attachment(contractTermsDocumentAttachmentModel)
      .uploadUrl("testString")
      .build();

    // Construct an instance of the Domain model
    Domain domainModel = new Domain.Builder()
      .id("c410bd17-a365-482f-8884-f6c08a162597")
      .name("Customer Analytics")
      .container(containerReferenceModel)
      .build();

    // Construct an instance of the ContractAuthoritativeDefinition model
    ContractAuthoritativeDefinition contractAuthoritativeDefinitionModel = new ContractAuthoritativeDefinition.Builder()
      .id("auth-def-001")
      .url("https://example.com/data-governance/policies")
      .type("policy")
      .description("This is the primary authoritative source for customer data")
      .build();

    // Construct an instance of the Overview model
    Overview overviewModel = new Overview.Builder()
      .apiVersion("v3.0.0")
      .kind("DataContract")
      .status("production")
      .name("Customer Analytics Data Contract")
      .version("1.0.0")
      .domain(domainModel)
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .tenant("production")
      .dataProduct("Customer 360 Analytics")
      .contractCreatedTs(DateUtils.parseAsDateTime("2024-01-15T09:30:00.000Z"))
      .tags(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the ContractTemplateCustomProperty model
    ContractTemplateCustomProperty contractTemplateCustomPropertyModel = new ContractTemplateCustomProperty.Builder()
      .id("custom-prop-001")
      .property("The name of the property.")
      .value("The value of the property.")
      .description("This is a custom property for tracking purposes")
      .build();

    // Construct an instance of the Description model
    Description descriptionModel = new Description.Builder()
      .purpose("Provide customer behavioral analytics data for marketing and product teams")
      .limitations("Data is aggregated at daily level. PII is masked. Maximum retention is 2 years.")
      .usage("Recommended for trend analysis, segmentation, and predictive modeling. Not suitable for real-time decisioning.")
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractTemplateMember model
    ContractTemplateMember contractTemplateMemberModel = new ContractTemplateMember.Builder()
      .id("member-001")
      .userId("user ID")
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

    // Construct an instance of the ContractTermsTeam model
    ContractTermsTeam contractTermsTeamModel = new ContractTermsTeam.Builder()
      .id("team-001")
      .name("Data Governance Team")
      .description("Team responsible for data governance and quality")
      .members(java.util.Arrays.asList(contractTemplateMemberModel))
      .tags(java.util.Arrays.asList("governance", "quality"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();

    // Construct an instance of the Roles model
    Roles rolesModel = new Roles.Builder()
      .id("role-001")
      .role("IAM Role")
      .access("read")
      .firstLevelApprovers("manager_user")
      .secondLevelApprovers("director_user")
      .description("Administrator role with full access")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the Pricing model
    Pricing pricingModel = new Pricing.Builder()
      .id("price-001")
      .amount("Amount")
      .currency("Currency")
      .unit("Unit")
      .build();

    // Construct an instance of the ContractTemplateSLAProperty model
    ContractTemplateSLAProperty contractTemplateSlaPropertyModel = new ContractTemplateSLAProperty.Builder()
      .id("sla-prop-001")
      .property("slaproperty")
      .value("slavalue")
      .valueExt("extended_value")
      .unit("d")
      .element("column1,column2")
      .driver("regulatory")
      .description("Guaranteed uptime for the service")
      .scheduler("cron")
      .schedule("0 20 * * *")
      .build();

    // Construct an instance of the ContractTemplateSLA model
    ContractTemplateSLA contractTemplateSlaModel = new ContractTemplateSLA.Builder()
      .defaultElement("sladefaultelement")
      .xProperties(java.util.Arrays.asList(contractTemplateSlaPropertyModel))
      .build();

    // Construct an instance of the ContractTemplateSupportAndCommunication model
    ContractTemplateSupportAndCommunication contractTemplateSupportAndCommunicationModel = new ContractTemplateSupportAndCommunication.Builder()
      .id("support-001")
      .channel("channel")
      .url("https://www.example.coms")
      .description("Primary support channel for technical issues")
      .tool("slack")
      .scope("interactive")
      .invitationUrl("https://slack.com/invite/abc123")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ErrorMessage model
    ErrorMessage errorMessageModel = new ErrorMessage.Builder()
      .code("testString")
      .message("testString")
      .build();

    // Construct an instance of the DQContract model
    DQContract dqContractModel = new DQContract.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("Customer Analytics Data Contract")
      .version("1.0.0")
      .build();

    // Construct an instance of the DQConnection model
    DQConnection dqConnectionModel = new DQConnection.Builder()
      .id("e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9")
      .build();

    // Construct an instance of the DQServerMapping model
    DQServerMapping dqServerMappingModel = new DQServerMapping.Builder()
      .server("prod-postgres-01")
      .connection(dqConnectionModel)
      .build();

    // Construct an instance of the DQLogEntry model
    DQLogEntry dqLogEntryModel = new DQLogEntry.Builder()
      .level("info")
      .message("Data contract test initiated")
      .timestamp(DateUtils.parseAsDateTime("2024-02-05T06:00:00.000Z"))
      .build();

    // Construct an instance of the DQDataset model
    DQDataset dqDatasetModel = new DQDataset.Builder()
      .name("customer_events")
      .assetId("019fd636-3693-453c-b857-ad857ddc9642")
      .field("CLAIM_ID")
      .build();

    // Construct an instance of the DQJobRun model
    DQJobRun dqJobRunModel = new DQJobRun.Builder()
      .id("run-67890")
      .state("completed")
      .build();

    // Construct an instance of the DQJob model
    DQJob dqJobModel = new DQJob.Builder()
      .id("job-12345")
      .run(dqJobRunModel)
      .build();

    // Construct an instance of the DQRule model
    DQRule dqRuleModel = new DQRule.Builder()
      .id("9e1c1ecb-5122-4dab-95ff-cf8c7f45261a")
      .name("Completeness Check")
      .job(dqJobModel)
      .build();

    // Construct an instance of the DQCheckResult model
    DQCheckResult dqCheckResultModel = new DQCheckResult.Builder()
      .dataset(dqDatasetModel)
      .dataQualityRule(dqRuleModel)
      .status("pass")
      .failedRecordCount(Long.valueOf("0"))
      .testedRecordCount(Long.valueOf("1500000"))
      .passedRecordCount(Long.valueOf("1500000"))
      .runBy("testString")
      .logs(java.util.Arrays.asList(dqLogEntryModel))
      .start(DateUtils.parseAsDateTime("2024-02-05T06:00:00.000Z"))
      .end(DateUtils.parseAsDateTime("2024-02-05T06:05:00.000Z"))
      .build();

    // Construct an instance of the DQSchemaValidationResult model
    DQSchemaValidationResult dqSchemaValidationResultModel = new DQSchemaValidationResult.Builder()
      .level("COLUMN")
      .message("Column 'CLAIM_ID' type mismatch.")
      .blocking(false)
      .columnName("CLAIM_ID")
      .actualValue("integer")
      .failureType("COLUMN_TYPE_MISMATCH")
      .expectedValue("string")
      .build();

    // Construct an instance of the DQPhysicalType model
    DQPhysicalType dqPhysicalTypeModel = new DQPhysicalType.Builder()
      .expected("table")
      .actual("table")
      .status("pass")
      .build();

    // Construct an instance of the DQColumnsSummary model
    DQColumnsSummary dqColumnsSummaryModel = new DQColumnsSummary.Builder()
      .expectedCount(Long.valueOf("6"))
      .actualCount(Long.valueOf("6"))
      .matchedCount(Long.valueOf("5"))
      .missingCount(Long.valueOf("1"))
      .unexpectedCount(Long.valueOf("1"))
      .build();

    // Construct an instance of the DQAssetSchemaValidation model
    DQAssetSchemaValidation dqAssetSchemaValidationModel = new DQAssetSchemaValidation.Builder()
      .status("fail")
      .exists(true)
      .physicalType(dqPhysicalTypeModel)
      .columnsSummary(dqColumnsSummaryModel)
      .missingColumns(java.util.Arrays.asList("testString"))
      .unexpectedColumns(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the DQColumnType model
    DQColumnType dqColumnTypeModel = new DQColumnType.Builder()
      .expectedLogicalType("string")
      .actualLogicalType("string")
      .expectedPhysicalType("VARCHAR(36)")
      .actualPhysicalType("VARCHAR(36)")
      .status("pass")
      .build();

    // Construct an instance of the DQColumnRequired model
    DQColumnRequired dqColumnRequiredModel = new DQColumnRequired.Builder()
      .expectedRequired(true)
      .actualNullable(false)
      .nullCount(Long.valueOf("0"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnPrimaryKey model
    DQColumnPrimaryKey dqColumnPrimaryKeyModel = new DQColumnPrimaryKey.Builder()
      .expectedPrimaryKey(true)
      .actualPrimaryKey(true)
      .expectedPosition(Long.valueOf("1"))
      .actualPosition(Long.valueOf("1"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnUnique model
    DQColumnUnique dqColumnUniqueModel = new DQColumnUnique.Builder()
      .expectedUnique(true)
      .duplicateCount(Long.valueOf("0"))
      .status("pass")
      .build();

    // Construct an instance of the DQColumnSchemaValidation model
    DQColumnSchemaValidation dqColumnSchemaValidationModel = new DQColumnSchemaValidation.Builder()
      .status("pass")
      .exists(true)
      .type(dqColumnTypeModel)
      .required(dqColumnRequiredModel)
      .primaryKey(dqColumnPrimaryKeyModel)
      .unique(dqColumnUniqueModel)
      .build();

    // Construct an instance of the DQCheckResultDetails model
    DQCheckResultDetails dqCheckResultDetailsModel = new DQCheckResultDetails.Builder()
      .testedRecordCount(Long.valueOf("1500000"))
      .passedRecordCount(Long.valueOf("1500000"))
      .failedRecordCount(Long.valueOf("0"))
      .failurePercentage(Double.valueOf("0.0"))
      .status("pass")
      .build();

    // Construct an instance of the DQQualityCheck model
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

    // Construct an instance of the DQColumn model
    DQColumn dqColumnModel = new DQColumn.Builder()
      .name("order_id")
      .physicalName("ORDER_ID")
      .status("pass")
      .schemaValidation(dqColumnSchemaValidationModel)
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();

    // Construct an instance of the DQDataAsset model
    DQDataAsset dqDataAssetModel = new DQDataAsset.Builder()
      .id("asset-cams-orders-001")
      .name("orders")
      .physicalName("TBL_ORDERS")
      .status("fail")
      .schemaValidation(dqAssetSchemaValidationModel)
      .columns(java.util.Arrays.asList(dqColumnModel))
      .dataQualityChecks(java.util.Arrays.asList(dqQualityCheckModel))
      .build();

    // Construct an instance of the DQSchemaSummary model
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

    // Construct an instance of the DQQualitySummary model
    DQQualitySummary dqQualitySummaryModel = new DQQualitySummary.Builder()
      .status("fail")
      .totalChecks(Long.valueOf("8"))
      .passedChecks(Long.valueOf("6"))
      .failedChecks(Long.valueOf("2"))
      .errorChecks(Long.valueOf("0"))
      .build();

    // Construct an instance of the DQSummary model
    DQSummary dqSummaryModel = new DQSummary.Builder()
      .status("fail")
      .schemaValidation(dqSchemaSummaryModel)
      .dataQuality(dqQualitySummaryModel)
      .build();

    // Construct an instance of the DataContractDQTestResult model
    DataContractDQTestResult dataContractDqTestResultModel = new DataContractDQTestResult.Builder()
      .id("abcd9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f")
      .status("pass")
      .dataContractId("2b0bf220-079c-41ee-be56-0242ac120002")
      .dataContractName("Customer Analytics Data Contract")
      .dataContractVersion("1.0.0")
      .startTime(DateUtils.parseAsDateTime("2024-02-05T06:00:00Z"))
      .runBy("IBMid-5500085A3F")
      .message("All quality checks passed successfully")
      .errorMessages(java.util.Arrays.asList(errorMessageModel))
      .contract(dqContractModel)
      .serverMappings(java.util.Arrays.asList(dqServerMappingModel))
      .dataProduct("restricted DP")
      .start(DateUtils.parseAsDateTime("2024-02-05T06:00:00.000Z"))
      .end(DateUtils.parseAsDateTime("2024-02-05T06:05:00.000Z"))
      .logs(java.util.Arrays.asList(dqLogEntryModel))
      .checkResults(java.util.Arrays.asList(dqCheckResultModel))
      .projectId("a1b2c3d4-e5f6-4890-abcd-ef1234567890")
      .schemaValidationResults(java.util.Collections.singletonMap("key1", java.util.Arrays.asList(dqSchemaValidationResultModel)))
      .dataAssets(java.util.Arrays.asList(dqDataAssetModel))
      .job(dqJobModel)
      .summary(dqSummaryModel)
      .build();

    // Construct an instance of the ContractAsset model
    ContractAsset contractAssetModel = new ContractAsset.Builder()
      .name("testString")
      .id("testString")
      .build();

    // Construct an instance of the ContractServer model
    ContractServer contractServerModel = new ContractServer.Builder()
      .id("testString")
      .server("prod-postgres-01")
      .asset(contractAssetModel)
      .connectionId("testString")
      .type("PostgreSQL")
      .description("Production PostgreSQL database for customer analytics")
      .environment("production")
      .account("testString")
      .catalog("testString")
      .database("analytics")
      .dataset("testString")
      .delimiter("testString")
      .endpointUrl("testString")
      .format("testString")
      .host("prod-db.example.com")
      .location("testString")
      .path("testString")
      .port("5432")
      .project("testString")
      .region("testString")
      .regionName("testString")
      .schema("public")
      .serviceName("testString")
      .stagingDir("testString")
      .stream("testString")
      .warehouse("testString")
      .roles(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractLogicalTypeOptions model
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

    // Construct an instance of the ContractQualityRule model
    ContractQualityRule contractQualityRuleModel = new ContractQualityRule.Builder()
      .id("quality-rule-001")
      .type("library")
      .description("testString")
      .tags(java.util.Arrays.asList("testString"))
      .metric("testString")
      .threshold("testString")
      .validValues(java.util.Arrays.asList("testString"))
      .dimension("testString")
      .method("testString")
      .severity("critical")
      .businessImpact("testString")
      .scheduler("testString")
      .schedule("testString")
      .rule("not_null")
      .implementation("testString")
      .engine("testString")
      .mustBeLessThan("testString")
      .mustBeLessOrEqualTo("testString")
      .mustBeGreaterThan("testString")
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .mustBeGreaterOrEqualTo("testString")
      .mustBeBetween(java.util.Arrays.asList("testString"))
      .mustNotBeBetween(java.util.Arrays.asList("testString"))
      .mustBe("true")
      .mustNotBe("testString")
      .name("Not Null Check")
      .unit("testString")
      .query("testString")
      .arguments(java.util.Collections.singletonMap("key1", "testString"))
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .build();

    // Construct an instance of the ContractSchemaRelationship model
    ContractSchemaRelationship contractSchemaRelationshipModel = new ContractSchemaRelationship.Builder()
      .type("foreignKey")
      .from(java.util.Arrays.asList("testString"))
      .to(java.util.Arrays.asList("testString"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .build();

    // Construct an instance of the ContractSchemaProperty model
    ContractSchemaProperty contractSchemaPropertyModel = new ContractSchemaProperty.Builder()
      .id("testString")
      .name("customer_id")
      .primaryKey(true)
      .primaryKeyPosition(Long.valueOf("1"))
      .logicalType("string")
      .logicalTypeOptions(contractLogicalTypeOptionsModel)
      .physicalType("VARCHAR(50)")
      .required(true)
      .unique(false)
      .description("Unique customer identifier")
      .businessName("Customer ID")
      .tags(java.util.Arrays.asList("identifier", "customer"))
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

    // Construct an instance of the ContractSchema model
    ContractSchema contractSchemaModel = new ContractSchema.Builder()
      .id("schema-001")
      .assetId("2b0bf220-079c-11ee-be56-0242ac120002")
      .connectionId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
      .name("customer_events")
      .type("table")
      .description("Customer interaction events table")
      .connectionPath("/prod-db.example.com/analytics")
      .physicalType("application/x-ibm-rel-table")
      .businessName("Customer Events")
      .logicalType("object")
      .physicalName("customer_events_v1")
      .dataGranularityDescription("Event-level data, one row per customer interaction")
      .physicalSchema("testString")
      .server("testString")
      .authoritativeDefinitions(java.util.Arrays.asList(contractAuthoritativeDefinitionModel))
      .tags(java.util.Arrays.asList("customer", "events", "analytics"))
      .customProperties(java.util.Arrays.asList(contractTemplateCustomPropertyModel))
      .xProperties(java.util.Arrays.asList(contractSchemaPropertyModel))
      .quality(java.util.Arrays.asList(contractQualityRuleModel))
      .relationships(java.util.Arrays.asList(contractSchemaRelationshipModel))
      .build();

    // Construct an instance of the ReplaceDataProductDraftContractTermsOptions model
    ReplaceDataProductDraftContractTermsOptions replaceDataProductDraftContractTermsOptionsModel = new ReplaceDataProductDraftContractTermsOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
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
      .dataContractId("2b0bf220-079c-41e4-be56-0242ac120002")
      .retainDocuments(true)
      .retainServers(false)
      .retainSchema(false)
      .retainDomain(true)
      .build();

    // Invoke replaceDataProductDraftContractTerms() with a valid options model and verify the result
    Response<ContractTerms> response = dphService.replaceDataProductDraftContractTerms(replaceDataProductDraftContractTermsOptionsModel).execute();
    assertNotNull(response);
    ContractTerms responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, replaceDataProductDraftContractTermsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("retain_documents")), Boolean.valueOf(true));
    assertEquals(Boolean.valueOf(query.get("retain_servers")), Boolean.valueOf(false));
    assertEquals(Boolean.valueOf(query.get("retain_schema")), Boolean.valueOf(false));
    assertEquals(Boolean.valueOf(query.get("retain_domain")), Boolean.valueOf(true));
  }

  // Test the replaceDataProductDraftContractTerms operation with and without retries enabled
  @Test
  public void testReplaceDataProductDraftContractTermsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testReplaceDataProductDraftContractTermsWOptions();

    dphService.disableRetries();
    testReplaceDataProductDraftContractTermsWOptions();
  }

  // Test the replaceDataProductDraftContractTerms operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testReplaceDataProductDraftContractTermsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.replaceDataProductDraftContractTerms(null).execute();
  }

  // Test the updateDataProductDraftContractTerms operation with a valid options model parameter
  @Test
  public void testUpdateDataProductDraftContractTermsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}";
    String updateDataProductDraftContractTermsPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDataProductDraftContractTermsOptions model
    UpdateDataProductDraftContractTermsOptions updateDataProductDraftContractTermsOptionsModel = new UpdateDataProductDraftContractTermsOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDataProductDraftContractTerms() with a valid options model and verify the result
    Response<ContractTerms> response = dphService.updateDataProductDraftContractTerms(updateDataProductDraftContractTermsOptionsModel).execute();
    assertNotNull(response);
    ContractTerms responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDataProductDraftContractTermsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateDataProductDraftContractTerms operation with and without retries enabled
  @Test
  public void testUpdateDataProductDraftContractTermsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDataProductDraftContractTermsWOptions();

    dphService.disableRetries();
    testUpdateDataProductDraftContractTermsWOptions();
  }

  // Test the updateDataProductDraftContractTerms operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDataProductDraftContractTermsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDataProductDraftContractTerms(null).execute();
  }

  // Test the getContractTermsInSpecifiedFormat operation with a valid options model parameter
  @Test
  public void testGetContractTermsInSpecifiedFormatWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "This is a mock binary response.";
    String getContractTermsInSpecifiedFormatPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/contract_terms/testString/format";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/odcs+yaml")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetContractTermsInSpecifiedFormatOptions model
    GetContractTermsInSpecifiedFormatOptions getContractTermsInSpecifiedFormatOptionsModel = new GetContractTermsInSpecifiedFormatOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .format("testString")
      .formatVersion("testString")
      .accept("application/odcs+yaml")
      .build();

    // Invoke getContractTermsInSpecifiedFormat() with a valid options model and verify the result
    Response<InputStream> response = dphService.getContractTermsInSpecifiedFormat(getContractTermsInSpecifiedFormatOptionsModel).execute();
    assertNotNull(response);
    try (InputStream responseObj = response.getResult();) {
      assertNotNull(responseObj);
    }

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getContractTermsInSpecifiedFormatPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("format"), "testString");
    assertEquals(query.get("format_version"), "testString");
  }

  // Test the getContractTermsInSpecifiedFormat operation with and without retries enabled
  @Test
  public void testGetContractTermsInSpecifiedFormatWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetContractTermsInSpecifiedFormatWOptions();

    dphService.disableRetries();
    testGetContractTermsInSpecifiedFormatWOptions();
  }

  // Test the getContractTermsInSpecifiedFormat operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetContractTermsInSpecifiedFormatNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getContractTermsInSpecifiedFormat(null).execute();
  }

  // Test the getDataContractTestResults operation with a valid options model parameter
  @Test
  public void testGetDataContractTestResultsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}";
    String getDataContractTestResultsPath = "/data_product_exchange/v1/data_products/testString/drafts/data_quality/test_data_contract/testString/test_results/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataContractTestResultsOptions model
    GetDataContractTestResultsOptions getDataContractTestResultsOptionsModel = new GetDataContractTestResultsOptions.Builder()
      .dataProductId("testString")
      .dataContractId("testString")
      .testRunId("testString")
      .projectId("testString")
      .build();

    // Invoke getDataContractTestResults() with a valid options model and verify the result
    Response<DataContractDQTestResult> response = dphService.getDataContractTestResults(getDataContractTestResultsOptionsModel).execute();
    assertNotNull(response);
    DataContractDQTestResult responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataContractTestResultsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("project_id"), "testString");
  }

  // Test the getDataContractTestResults operation with and without retries enabled
  @Test
  public void testGetDataContractTestResultsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataContractTestResultsWOptions();

    dphService.disableRetries();
    testGetDataContractTestResultsWOptions();
  }

  // Test the getDataContractTestResults operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataContractTestResultsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataContractTestResults(null).execute();
  }

  // Test the publishDataProductDraft operation with a valid options model parameter
  @Test
  public void testPublishDataProductDraftWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String publishDataProductDraftPath = "/data_product_exchange/v1/data_products/testString/drafts/testString/publish";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the PublishDataProductDraftOptions model
    PublishDataProductDraftOptions publishDataProductDraftOptionsModel = new PublishDataProductDraftOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .build();

    // Invoke publishDataProductDraft() with a valid options model and verify the result
    Response<DataProductRelease> response = dphService.publishDataProductDraft(publishDataProductDraftOptionsModel).execute();
    assertNotNull(response);
    DataProductRelease responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, publishDataProductDraftPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the publishDataProductDraft operation with and without retries enabled
  @Test
  public void testPublishDataProductDraftWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testPublishDataProductDraftWOptions();

    dphService.disableRetries();
    testPublishDataProductDraftWOptions();
  }

  // Test the publishDataProductDraft operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testPublishDataProductDraftNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.publishDataProductDraft(null).execute();
  }

  // Test the getDataProductRelease operation with a valid options model parameter
  @Test
  public void testGetDataProductReleaseWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String getDataProductReleasePath = "/data_product_exchange/v1/data_products/testString/releases/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataProductReleaseOptions model
    GetDataProductReleaseOptions getDataProductReleaseOptionsModel = new GetDataProductReleaseOptions.Builder()
      .dataProductId("testString")
      .releaseId("testString")
      .checkCallerApproval(false)
      .build();

    // Invoke getDataProductRelease() with a valid options model and verify the result
    Response<DataProductRelease> response = dphService.getDataProductRelease(getDataProductReleaseOptionsModel).execute();
    assertNotNull(response);
    DataProductRelease responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataProductReleasePath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("check_caller_approval")), Boolean.valueOf(false));
  }

  // Test the getDataProductRelease operation with and without retries enabled
  @Test
  public void testGetDataProductReleaseWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataProductReleaseWOptions();

    dphService.disableRetries();
    testGetDataProductReleaseWOptions();
  }

  // Test the getDataProductRelease operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductReleaseNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataProductRelease(null).execute();
  }

  // Test the updateDataProductRelease operation with a valid options model parameter
  @Test
  public void testUpdateDataProductReleaseWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String updateDataProductReleasePath = "/data_product_exchange/v1/data_products/testString/releases/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDataProductReleaseOptions model
    UpdateDataProductReleaseOptions updateDataProductReleaseOptionsModel = new UpdateDataProductReleaseOptions.Builder()
      .dataProductId("testString")
      .releaseId("testString")
      .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDataProductRelease() with a valid options model and verify the result
    Response<DataProductRelease> response = dphService.updateDataProductRelease(updateDataProductReleaseOptionsModel).execute();
    assertNotNull(response);
    DataProductRelease responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDataProductReleasePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateDataProductRelease operation with and without retries enabled
  @Test
  public void testUpdateDataProductReleaseWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDataProductReleaseWOptions();

    dphService.disableRetries();
    testUpdateDataProductReleaseWOptions();
  }

  // Test the updateDataProductRelease operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDataProductReleaseNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDataProductRelease(null).execute();
  }

  // Test the getReleaseContractTermsDocument operation with a valid options model parameter
  @Test
  public void testGetReleaseContractTermsDocumentWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}";
    String getReleaseContractTermsDocumentPath = "/data_product_exchange/v1/data_products/testString/releases/testString/contract_terms/testString/documents/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetReleaseContractTermsDocumentOptions model
    GetReleaseContractTermsDocumentOptions getReleaseContractTermsDocumentOptionsModel = new GetReleaseContractTermsDocumentOptions.Builder()
      .dataProductId("testString")
      .releaseId("testString")
      .contractTermsId("testString")
      .documentId("testString")
      .build();

    // Invoke getReleaseContractTermsDocument() with a valid options model and verify the result
    Response<ContractTermsDocument> response = dphService.getReleaseContractTermsDocument(getReleaseContractTermsDocumentOptionsModel).execute();
    assertNotNull(response);
    ContractTermsDocument responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getReleaseContractTermsDocumentPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getReleaseContractTermsDocument operation with and without retries enabled
  @Test
  public void testGetReleaseContractTermsDocumentWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetReleaseContractTermsDocumentWOptions();

    dphService.disableRetries();
    testGetReleaseContractTermsDocumentWOptions();
  }

  // Test the getReleaseContractTermsDocument operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetReleaseContractTermsDocumentNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getReleaseContractTermsDocument(null).execute();
  }

  // Test the getPublishedDataProductDraftContractTerms operation with a valid options model parameter
  @Test
  public void testGetPublishedDataProductDraftContractTermsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "This is a mock binary response.";
    String getPublishedDataProductDraftContractTermsPath = "/data_product_exchange/v1/data_products/testString/releases/testString/contract_terms/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/odcs+yaml")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetPublishedDataProductDraftContractTermsOptions model
    GetPublishedDataProductDraftContractTermsOptions getPublishedDataProductDraftContractTermsOptionsModel = new GetPublishedDataProductDraftContractTermsOptions.Builder()
      .dataProductId("testString")
      .releaseId("testString")
      .contractTermsId("testString")
      .accept("application/odcs+yaml")
      .includeContractDocuments(true)
      .build();

    // Invoke getPublishedDataProductDraftContractTerms() with a valid options model and verify the result
    Response<InputStream> response = dphService.getPublishedDataProductDraftContractTerms(getPublishedDataProductDraftContractTermsOptionsModel).execute();
    assertNotNull(response);
    try (InputStream responseObj = response.getResult();) {
      assertNotNull(responseObj);
    }

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getPublishedDataProductDraftContractTermsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("include_contract_documents")), Boolean.valueOf(true));
  }

  // Test the getPublishedDataProductDraftContractTerms operation with and without retries enabled
  @Test
  public void testGetPublishedDataProductDraftContractTermsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetPublishedDataProductDraftContractTermsWOptions();

    dphService.disableRetries();
    testGetPublishedDataProductDraftContractTermsWOptions();
  }

  // Test the getPublishedDataProductDraftContractTerms operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetPublishedDataProductDraftContractTermsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getPublishedDataProductDraftContractTerms(null).execute();
  }

  // Test the listDataProductReleases operation with a valid options model parameter
  @Test
  public void testListDataProductReleasesWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"releases\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String listDataProductReleasesPath = "/data_product_exchange/v1/data_products/testString/releases";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListDataProductReleasesOptions model
    ListDataProductReleasesOptions listDataProductReleasesOptionsModel = new ListDataProductReleasesOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .state(java.util.Arrays.asList("available"))
      .version("testString")
      .limit(Long.valueOf("10"))
      .start("testString")
      .page(Long.valueOf("1"))
      .build();

    // Invoke listDataProductReleases() with a valid options model and verify the result
    Response<DataProductReleaseCollection> response = dphService.listDataProductReleases(listDataProductReleasesOptionsModel).execute();
    assertNotNull(response);
    DataProductReleaseCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listDataProductReleasesPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("asset.container.id"), "testString");
    assertEquals(query.get("state"), RequestUtils.join(java.util.Arrays.asList("available"), ","));
    assertEquals(query.get("version"), "testString");
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("10"));
    assertEquals(query.get("start"), "testString");
    assertEquals(Long.valueOf(query.get("page")), Long.valueOf("1"));
  }

  // Test the listDataProductReleases operation with and without retries enabled
  @Test
  public void testListDataProductReleasesWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListDataProductReleasesWOptions();

    dphService.disableRetries();
    testListDataProductReleasesWOptions();
  }

  // Test the listDataProductReleases operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testListDataProductReleasesNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.listDataProductReleases(null).execute();
  }

  // Test the listDataProductReleases operation using the DataProductReleasesPager.getNext() method
  @Test
  public void testListDataProductReleasesWithPagerGetNext() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListDataProductReleasesOptions listDataProductReleasesOptions = new ListDataProductReleasesOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .state(java.util.Arrays.asList("available"))
      .version("testString")
      .limit(Long.valueOf("10"))
      .page(Long.valueOf("1"))
      .build();

    List<DataProductReleaseSummary> allResults = new ArrayList<>();
    DataProductReleasesPager pager = new DataProductReleasesPager(dphService, listDataProductReleasesOptions);
    while (pager.hasNext()) {
      List<DataProductReleaseSummary> nextPage = pager.getNext();
      assertNotNull(nextPage);
      allResults.addAll(nextPage);
    }
    assertEquals(allResults.size(), 2);
  }
  
  // Test the listDataProductReleases operation using the DataProductReleasesPager.getAll() method
  @Test
  public void testListDataProductReleasesWithPagerGetAll() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListDataProductReleasesOptions listDataProductReleasesOptions = new ListDataProductReleasesOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .state(java.util.Arrays.asList("available"))
      .version("testString")
      .limit(Long.valueOf("10"))
      .page(Long.valueOf("1"))
      .build();

    DataProductReleasesPager pager = new DataProductReleasesPager(dphService, listDataProductReleasesOptions);
    List<DataProductReleaseSummary> allResults = pager.getAll();
    assertNotNull(allResults);
    assertEquals(allResults.size(), 2);
  }
  
  // Test the listRetiredDataProductReleasesLatest operation with a valid options model parameter
  @Test
  public void testListRetiredDataProductReleasesLatestWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"releases\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String listRetiredDataProductReleasesLatestPath = "/data_product_exchange/v1/data_products/testString/releases/state/retired";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListRetiredDataProductReleasesLatestOptions model
    ListRetiredDataProductReleasesLatestOptions listRetiredDataProductReleasesLatestOptionsModel = new ListRetiredDataProductReleasesLatestOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .limit(Long.valueOf("10"))
      .start("testString")
      .page(Long.valueOf("1"))
      .build();

    // Invoke listRetiredDataProductReleasesLatest() with a valid options model and verify the result
    Response<DataProductReleaseCollection> response = dphService.listRetiredDataProductReleasesLatest(listRetiredDataProductReleasesLatestOptionsModel).execute();
    assertNotNull(response);
    DataProductReleaseCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listRetiredDataProductReleasesLatestPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("asset.container.id"), "testString");
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("10"));
    assertEquals(query.get("start"), "testString");
    assertEquals(Long.valueOf(query.get("page")), Long.valueOf("1"));
  }

  // Test the listRetiredDataProductReleasesLatest operation with and without retries enabled
  @Test
  public void testListRetiredDataProductReleasesLatestWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListRetiredDataProductReleasesLatestWOptions();

    dphService.disableRetries();
    testListRetiredDataProductReleasesLatestWOptions();
  }

  // Test the listRetiredDataProductReleasesLatest operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testListRetiredDataProductReleasesLatestNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.listRetiredDataProductReleasesLatest(null).execute();
  }

  // Test the listRetiredDataProductReleasesLatest operation using the RetiredDataProductReleasesLatestPager.getNext() method
  @Test
  public void testListRetiredDataProductReleasesLatestWithPagerGetNext() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListRetiredDataProductReleasesLatestOptions listRetiredDataProductReleasesLatestOptions = new ListRetiredDataProductReleasesLatestOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .limit(Long.valueOf("10"))
      .page(Long.valueOf("1"))
      .build();

    List<DataProductReleaseSummary> allResults = new ArrayList<>();
    RetiredDataProductReleasesLatestPager pager = new RetiredDataProductReleasesLatestPager(dphService, listRetiredDataProductReleasesLatestOptions);
    while (pager.hasNext()) {
      List<DataProductReleaseSummary> nextPage = pager.getNext();
      assertNotNull(nextPage);
      allResults.addAll(nextPage);
    }
    assertEquals(allResults.size(), 2);
  }
  
  // Test the listRetiredDataProductReleasesLatest operation using the RetiredDataProductReleasesLatestPager.getAll() method
  @Test
  public void testListRetiredDataProductReleasesLatestWithPagerGetAll() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"releases\":[{\"version\":\"1.0.0\",\"state\":\"draft\",\"data_product\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"release\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"},\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"name\":\"My Data Product\",\"description\":\"This is a description of My Data Product.\",\"tags\":[\"tags\"],\"types\":[\"data\"],\"contract_terms\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"id\":\"id\",\"documents\":[{\"url\":\"url\",\"type\":\"terms_and_conditions\",\"name\":\"name\",\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"attachment\":{\"id\":\"id\"},\"upload_url\":\"uploadUrl\"}],\"error_msg\":\"errorMsg\",\"overview\":{\"api_version\":\"v3.1.0\",\"kind\":\"DataContract\",\"status\":\"proposed\",\"name\":\"Sample Data Contract\",\"version\":\"0.0.0\",\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"tenant\":\"tenant1\",\"data_product\":\"Customer Data Product\",\"contract_created_ts\":\"2024-01-15T09:30:00.000Z\",\"tags\":[\"tags\"]},\"description\":{\"purpose\":\"Used for customer behavior analysis.\",\"limitations\":\"Data cannot be used for marketing.\",\"usage\":\"Data should be used only for analytics.\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]},\"team\":{\"id\":\"team-001\",\"name\":\"Data Governance Team\",\"description\":\"Team responsible for data governance and quality\",\"members\":[{\"id\":\"member-001\",\"user_id\":\"IBMid-691000IN4G\",\"name\":\"John Doe\",\"role\":\"owner\",\"description\":\"Responsible for data quality and governance\",\"date_in\":\"2024-01-15\",\"date_out\":\"2024-12-31\",\"replaced_by_username\":\"jane_smith\",\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]},\"roles\":[{\"id\":\"role-001\",\"role\":\"owner\",\"access\":\"read\",\"first_level_approvers\":\"manager_user\",\"second_level_approvers\":\"director_user\",\"description\":\"Administrator role with full access\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"price\":{\"id\":\"price-001\",\"amount\":\"100.0\",\"currency\":\"USD\",\"unit\":\"megabyte\"},\"sla\":{\"default_element\":\"Standard SLA Policy\",\"properties\":[{\"id\":\"sla-prop-001\",\"property\":\"Uptime Guarantee\",\"value\":\"99.9\",\"value_ext\":\"extended_value\",\"unit\":\"d\",\"element\":\"column1,column2\",\"driver\":\"regulatory\",\"description\":\"Guaranteed uptime for the service\",\"scheduler\":\"cron\",\"schedule\":\"0 20 * * *\"}]},\"support\":[{\"id\":\"support-001\",\"channel\":\"Email Support\",\"url\":\"https://support.example.com\",\"description\":\"Primary support channel for technical issues\",\"tool\":\"slack\",\"scope\":\"interactive\",\"invitation_url\":\"https://slack.com/invite/abc123\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"contract_test\":[{\"id\":\"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\",\"status\":\"failed\",\"data_contract_id\":\"58be8340-2844-47ab-9528-c6d0cb235354\",\"data_contract_name\":\"my contract\",\"data_contract_version\":\"1.2.3\",\"start_time\":\"2026-01-15T09:18:26.923Z\",\"run_by\":\"runBy\",\"message\":\"Data contract test completed with errors\",\"error_messages\":[{\"code\":\"code\",\"message\":\"message\"}],\"contract\":{\"id\":\"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\",\"name\":\"my contract\",\"version\":\"1.2.3\"},\"server_mappings\":[{\"server\":\"snowflake_1\",\"connection\":{\"id\":\"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}],\"data_product\":\"restricted DP\",\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.697Z\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"check_results\":[{\"dataset\":{\"name\":\"BNFT_PKG_PRCP\",\"asset_id\":\"019fd636-3693-453c-b857-ad857ddc9642\",\"field\":\"CLAIM_ID\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}},\"status\":\"error\",\"failed_record_count\":42,\"tested_record_count\":10000,\"passed_record_count\":10000,\"run_by\":\"runBy\",\"logs\":[{\"level\":\"error\",\"message\":\"CDIWC6540E: Unexpected response from external service call\",\"timestamp\":\"2026-01-18T16:18:15.155Z\"}],\"start\":\"2026-01-15T09:18:26.923Z\",\"end\":\"2026-01-15T09:18:27.161Z\"}],\"project_id\":\"16e54701-ec4e-4619-85c4-736ef434dd75\",\"schema_validation_results\":{\"mapKey\":[{\"level\":\"COLUMN\",\"message\":\"Column 'CLAIM_ID' type mismatch.\",\"blocking\":false,\"column_name\":\"CLAIM_ID\",\"actual_value\":\"integer\",\"failure_type\":\"COLUMN_TYPE_MISMATCH\",\"expected_value\":\"string\"}]},\"data_assets\":[{\"id\":\"asset-cams-orders-001\",\"name\":\"orders\",\"physical_name\":\"TBL_ORDERS\",\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"exists\":true,\"physical_type\":{\"expected\":\"table\",\"actual\":\"table\",\"status\":\"pass\"},\"columns_summary\":{\"expected_count\":6,\"actual_count\":6,\"matched_count\":5,\"missing_count\":1,\"unexpected_count\":1},\"missing_columns\":[\"missingColumns\"],\"unexpected_columns\":[\"unexpectedColumns\"]},\"columns\":[{\"name\":\"order_id\",\"physical_name\":\"ORDER_ID\",\"status\":\"pass\",\"schema_validation\":{\"status\":\"pass\",\"exists\":true,\"type\":{\"expected_logical_type\":\"string\",\"actual_logical_type\":\"string\",\"expected_physical_type\":\"VARCHAR(36)\",\"actual_physical_type\":\"VARCHAR(36)\",\"status\":\"pass\"},\"required\":{\"expected_required\":true,\"actual_nullable\":false,\"null_count\":0,\"status\":\"pass\"},\"primary_key\":{\"expected_primary_key\":true,\"actual_primary_key\":true,\"expected_position\":1,\"actual_position\":1,\"status\":\"pass\"},\"unique\":{\"expected_unique\":true,\"duplicate_count\":0,\"status\":\"pass\"}},\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"data_quality_checks\":[{\"id\":\"chk-ord-id-not-empty\",\"name\":\"Order ID cannot be blank\",\"type\":\"library\",\"dimension\":\"completeness\",\"metric\":\"nullValues\",\"query\":\"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\",\"must_be\":0,\"must_not_be\":9,\"must_be_greater_than\":1000000,\"must_be_greater_or_equal_to\":22,\"must_be_less_than\":14,\"must_be_less_or_equal_to\":19,\"must_be_between\":[13],\"must_not_be_between\":[16],\"business_impact\":\"High\",\"severity\":\"critical\",\"unit\":\"rows\",\"results\":{\"tested_record_count\":1500000,\"passed_record_count\":1500000,\"failed_record_count\":0,\"failure_percentage\":0.0,\"status\":\"pass\"},\"data_quality_rule\":{\"id\":\"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\",\"name\":\"test sql id 2\",\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}}}}]}],\"job\":{\"id\":\"job-12345\",\"run\":{\"id\":\"run-67890\",\"state\":\"completed\"}},\"summary\":{\"status\":\"fail\",\"schema_validation\":{\"status\":\"fail\",\"total_assets\":2,\"passed_assets\":1,\"failed_assets\":1,\"missing_assets_count\":0,\"total_columns\":12,\"passed_columns\":10,\"failed_columns\":2,\"missing_columns_count\":1,\"type_mismatch_count\":1,\"unexpected_columns_count\":1},\"data_quality\":{\"status\":\"fail\",\"total_checks\":8,\"passed_checks\":6,\"failed_checks\":2,\"error_checks\":0}}}],\"servers\":[{\"id\":\"id\",\"server\":\"server\",\"asset\":{\"name\":\"name\",\"id\":\"id\"},\"connection_id\":\"connectionId\",\"type\":\"type\",\"description\":\"description\",\"environment\":\"environment\",\"account\":\"account\",\"catalog\":\"catalog\",\"database\":\"database\",\"dataset\":\"dataset\",\"delimiter\":\"delimiter\",\"endpoint_url\":\"endpointUrl\",\"format\":\"format\",\"host\":\"host\",\"location\":\"location\",\"path\":\"path\",\"port\":\"port\",\"project\":\"project\",\"region\":\"region\",\"region_name\":\"regionName\",\"schema\":\"schema\",\"service_name\":\"serviceName\",\"staging_dir\":\"stagingDir\",\"stream\":\"stream\",\"warehouse\":\"warehouse\",\"roles\":[\"roles\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}],\"schema\":[{\"id\":\"schema-001\",\"asset_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"connection_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"type\":\"table\",\"description\":\"description\",\"connection_path\":\"connectionPath\",\"physical_type\":\"physicalType\",\"business_name\":\"businessName\",\"logical_type\":\"logicalType\",\"physical_name\":\"physicalName\",\"data_granularity_description\":\"dataGranularityDescription\",\"physical_schema\":\"physicalSchema\",\"server\":\"server\",\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"tags\":[\"tags\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"properties\":[{\"id\":\"id\",\"name\":\"name\",\"primary_key\":true,\"primary_key_position\":0,\"logical_type\":\"logicalType\",\"logical_type_options\":{\"format\":\"date-time\",\"minimum\":\"0\",\"maximum\":\"100\",\"min_length\":1,\"max_length\":255,\"pattern\":\"^[A-Z][a-z]+$\",\"exclusive_maximum\":\"exclusiveMaximum\",\"exclusive_minimum\":\"exclusiveMinimum\",\"timezone\":true,\"default_timezone\":\"UTC\",\"multiple_of\":10,\"max_properties\":0,\"min_properties\":0,\"required\":[\"required\"],\"max_items\":0,\"min_items\":0,\"unique_items\":false},\"physical_type\":\"physicalType\",\"required\":true,\"unique\":true,\"description\":\"description\",\"business_name\":\"businessName\",\"tags\":[\"tags\"],\"examples\":[\"examples\"],\"partitioned\":false,\"partition_key_position\":0,\"classification\":\"classification\",\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"physical_name\":\"physicalName\",\"encrypted_name\":\"encryptedName\",\"transform_source_objects\":[\"transformSourceObjects\"],\"transform_logic\":\"transformLogic\",\"transform_description\":\"transformDescription\",\"critical_data_element\":false,\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"quality\":[{\"id\":\"quality-rule-001\",\"type\":\"sql\",\"description\":\"description\",\"tags\":[\"tags\"],\"metric\":\"metric\",\"threshold\":\"threshold\",\"valid_values\":[\"validValues\"],\"dimension\":\"dimension\",\"method\":\"method\",\"severity\":\"severity\",\"business_impact\":\"businessImpact\",\"scheduler\":\"scheduler\",\"schedule\":\"schedule\",\"rule\":\"rule\",\"implementation\":\"implementation\",\"engine\":\"engine\",\"must_be_less_than\":\"mustBeLessThan\",\"must_be_less_or_equal_to\":\"mustBeLessOrEqualTo\",\"must_be_greater_than\":\"mustBeGreaterThan\",\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}],\"must_be_greater_or_equal_to\":\"mustBeGreaterOrEqualTo\",\"must_be_between\":[\"mustBeBetween\"],\"must_not_be_between\":[\"mustNotBeBetween\"],\"must_be\":\"mustBe\",\"must_not_be\":\"mustNotBe\",\"name\":\"name\",\"unit\":\"unit\",\"query\":\"query\",\"arguments\":{\"mapKey\":\"inner\"},\"authoritative_definitions\":[{\"id\":\"auth-def-001\",\"url\":\"https://data.example.com/authoritative-source\",\"type\":\"database\",\"description\":\"This is the primary authoritative source for customer data\"}]}],\"relationships\":[{\"type\":\"foreignKey\",\"from\":[\"from\"],\"to\":[\"to\"],\"custom_properties\":[{\"id\":\"custom-prop-001\",\"property\":\"customPropertyKey\",\"value\":\"customPropertyValue\",\"description\":\"This is a custom property for tracking purposes\"}]}]}],\"data_contract_id\":\"2b0bf220-079c-41ee-be56-0242ac120002\"}],\"domain\":{\"id\":\"id\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}},\"parts_out\":[{\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"type\":\"data_asset\"},\"delivery_methods\":[{\"id\":\"09cf5fcc-cb9d-4995-a8e4-16517b25229f\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"},\"getproperties\":{\"producer_input\":{\"engine_details\":{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]},\"engines\":[{\"display_name\":\"Iceberg Engine\",\"engine_id\":\"presto767\",\"engine_port\":\"34567\",\"engine_host\":\"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\",\"engine_type\":\"spark\",\"associated_catalogs\":[\"associatedCatalogs\"]}],\"access_token_ids\":[\"accessTokenIds\"]}}}]}],\"workflows\":{\"order_access_request\":{\"task_assignee_users\":[\"taskAssigneeUsers\"],\"pre_approved_users\":[\"preApprovedUsers\"],\"custom_workflow_definition\":{\"id\":\"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}},\"dataview_enabled\":false,\"comments\":\"Comments by a producer that are provided either at the time of data product version creation or retiring\",\"access_control\":{\"owner\":\"IBMid-696000KYV9\"},\"last_updated_at\":\"2019-01-01T12:00:00.000Z\",\"created_date\":\"2019-01-01T12:00:00.000Z\",\"published_date\":\"2019-01-01T12:00:00.000Z\",\"sub_container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"},\"member_roles\":{\"anyKey\":\"anyValue\"},\"contract_test_status\":\"contractTestStatus\",\"contract_test_last_run_at\":\"2019-01-01T12:00:00.000Z\",\"is_restricted\":true,\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"asset\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"name\":\"name\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListRetiredDataProductReleasesLatestOptions listRetiredDataProductReleasesLatestOptions = new ListRetiredDataProductReleasesLatestOptions.Builder()
      .dataProductId("testString")
      .assetContainerId("testString")
      .limit(Long.valueOf("10"))
      .page(Long.valueOf("1"))
      .build();

    RetiredDataProductReleasesLatestPager pager = new RetiredDataProductReleasesLatestPager(dphService, listRetiredDataProductReleasesLatestOptions);
    List<DataProductReleaseSummary> allResults = pager.getAll();
    assertNotNull(allResults);
    assertEquals(allResults.size(), 2);
  }
  
  // Test the retireDataProductRelease operation with a valid options model parameter
  @Test
  public void testRetireDataProductReleaseWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"published_by\": \"publishedBy\", \"published_at\": \"2019-01-01T12:00:00.000Z\", \"created_by\": \"createdBy\", \"created_at\": \"2019-01-01T12:00:00.000Z\", \"properties\": {\"anyKey\": \"anyValue\"}, \"visualization_errors\": [{\"visualization\": {\"id\": \"id\", \"name\": \"name\"}, \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"related_asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"error\": {\"code\": \"code\", \"message\": \"message\"}}]}";
    String retireDataProductReleasePath = "/data_product_exchange/v1/data_products/testString/releases/testString/retire";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the RetireDataProductReleaseOptions model
    RetireDataProductReleaseOptions retireDataProductReleaseOptionsModel = new RetireDataProductReleaseOptions.Builder()
      .dataProductId("testString")
      .releaseId("testString")
      .revokeAccess(false)
      .build();

    // Invoke retireDataProductRelease() with a valid options model and verify the result
    Response<DataProductRelease> response = dphService.retireDataProductRelease(retireDataProductReleaseOptionsModel).execute();
    assertNotNull(response);
    DataProductRelease responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, retireDataProductReleasePath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("revoke_access")), Boolean.valueOf(false));
  }

  // Test the retireDataProductRelease operation with and without retries enabled
  @Test
  public void testRetireDataProductReleaseWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testRetireDataProductReleaseWOptions();

    dphService.disableRetries();
    testRetireDataProductReleaseWOptions();
  }

  // Test the retireDataProductRelease operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testRetireDataProductReleaseNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.retireDataProductRelease(null).execute();
  }

  // Test the createRevokeAccessProcess operation with a valid options model parameter
  @Test
  public void testCreateRevokeAccessProcessWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"message\": \"message\"}";
    String createRevokeAccessProcessPath = "/data_product_exchange/v1/data_products/testString/releases/testString/revoke_access";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(202)
      .setBody(mockResponseBody));

    // Construct an instance of the CreateRevokeAccessProcessOptions model
    CreateRevokeAccessProcessOptions createRevokeAccessProcessOptionsModel = new CreateRevokeAccessProcessOptions.Builder()
      .dataProductId("testString")
      .releaseId("testString")
      .ownerIds(java.util.Arrays.asList("IBMid-123456", "IBMid-789012"))
      .expandAccessGroups(true)
      .reason("testString")
      .build();

    // Invoke createRevokeAccessProcess() with a valid options model and verify the result
    Response<RevokeAccessResponse> response = dphService.createRevokeAccessProcess(createRevokeAccessProcessOptionsModel).execute();
    assertNotNull(response);
    RevokeAccessResponse responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createRevokeAccessProcessPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createRevokeAccessProcess operation with and without retries enabled
  @Test
  public void testCreateRevokeAccessProcessWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateRevokeAccessProcessWOptions();

    dphService.disableRetries();
    testCreateRevokeAccessProcessWOptions();
  }

  // Test the createRevokeAccessProcess operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateRevokeAccessProcessNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createRevokeAccessProcess(null).execute();
  }

  // Test the listWorkflowDefinitions operation with a valid options model parameter
  @Test
  public void testListWorkflowDefinitionsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"workflow_definitions\": [{\"name\": \"Financial Approval Flow\", \"description\": \"This is a custom workflow\", \"workflow_configuration\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"workflow_type\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}}, \"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}]}";
    String listWorkflowDefinitionsPath = "/data_product_exchange/v1/workflow_definitions";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListWorkflowDefinitionsOptions model
    ListWorkflowDefinitionsOptions listWorkflowDefinitionsOptionsModel = new ListWorkflowDefinitionsOptions.Builder()
      .limit(Long.valueOf("10"))
      .start("testString")
      .build();

    // Invoke listWorkflowDefinitions() with a valid options model and verify the result
    Response<WorkflowDefinitionCollection> response = dphService.listWorkflowDefinitions(listWorkflowDefinitionsOptionsModel).execute();
    assertNotNull(response);
    WorkflowDefinitionCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listWorkflowDefinitionsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("10"));
    assertEquals(query.get("start"), "testString");
  }

  // Test the listWorkflowDefinitions operation with and without retries enabled
  @Test
  public void testListWorkflowDefinitionsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListWorkflowDefinitionsWOptions();

    dphService.disableRetries();
    testListWorkflowDefinitionsWOptions();
  }

  // Test the listWorkflowDefinitions operation using the WorkflowDefinitionsPager.getNext() method
  @Test
  public void testListWorkflowDefinitionsWithPagerGetNext() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"workflow_definitions\":[{\"name\":\"Financial Approval Flow\",\"description\":\"This is a custom workflow\",\"workflow_configuration\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"workflow_type\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}},\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"workflow_definitions\":[{\"name\":\"Financial Approval Flow\",\"description\":\"This is a custom workflow\",\"workflow_configuration\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"workflow_type\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}},\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListWorkflowDefinitionsOptions listWorkflowDefinitionsOptions = new ListWorkflowDefinitionsOptions.Builder()
      .limit(Long.valueOf("10"))
      .build();

    List<WorkflowDefinition> allResults = new ArrayList<>();
    WorkflowDefinitionsPager pager = new WorkflowDefinitionsPager(dphService, listWorkflowDefinitionsOptions);
    while (pager.hasNext()) {
      List<WorkflowDefinition> nextPage = pager.getNext();
      assertNotNull(nextPage);
      allResults.addAll(nextPage);
    }
    assertEquals(allResults.size(), 2);
  }
  
  // Test the listWorkflowDefinitions operation using the WorkflowDefinitionsPager.getAll() method
  @Test
  public void testListWorkflowDefinitionsWithPagerGetAll() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"workflow_definitions\":[{\"name\":\"Financial Approval Flow\",\"description\":\"This is a custom workflow\",\"workflow_configuration\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"workflow_type\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}},\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"workflow_definitions\":[{\"name\":\"Financial Approval Flow\",\"description\":\"This is a custom workflow\",\"workflow_configuration\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\",\"workflow_type\":{\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}},\"id\":\"b38df608-d34b-4d58-8136-ed25e6c6684e\"}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    ListWorkflowDefinitionsOptions listWorkflowDefinitionsOptions = new ListWorkflowDefinitionsOptions.Builder()
      .limit(Long.valueOf("10"))
      .build();

    WorkflowDefinitionsPager pager = new WorkflowDefinitionsPager(dphService, listWorkflowDefinitionsOptions);
    List<WorkflowDefinition> allResults = pager.getAll();
    assertNotNull(allResults);
    assertEquals(allResults.size(), 2);
  }
  
  // Test the createWorkflowDefinition operation with a valid options model parameter
  @Test
  public void testCreateWorkflowDefinitionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"Financial Approval Flow\", \"description\": \"This is a custom workflow\", \"workflow_configuration\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"workflow_type\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}}, \"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}";
    String createWorkflowDefinitionPath = "/data_product_exchange/v1/workflow_definitions";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the WorkflowDefinitionConfigurationIdentity model
    WorkflowDefinitionConfigurationIdentity workflowDefinitionConfigurationIdentityModel = new WorkflowDefinitionConfigurationIdentity.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();

    // Construct an instance of the CreateWorkflowDefinitionOptions model
    CreateWorkflowDefinitionOptions createWorkflowDefinitionOptionsModel = new CreateWorkflowDefinitionOptions.Builder()
      .name("Financial Approval Flow")
      .workflowConfiguration(workflowDefinitionConfigurationIdentityModel)
      .description("The description of this custom workflow")
      .limit(Long.valueOf("200"))
      .start("testString")
      .build();

    // Invoke createWorkflowDefinition() with a valid options model and verify the result
    Response<WorkflowDefinition> response = dphService.createWorkflowDefinition(createWorkflowDefinitionOptionsModel).execute();
    assertNotNull(response);
    WorkflowDefinition responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createWorkflowDefinitionPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("200"));
    assertEquals(query.get("start"), "testString");
  }

  // Test the createWorkflowDefinition operation with and without retries enabled
  @Test
  public void testCreateWorkflowDefinitionWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateWorkflowDefinitionWOptions();

    dphService.disableRetries();
    testCreateWorkflowDefinitionWOptions();
  }

  // Test the createWorkflowDefinition operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateWorkflowDefinitionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createWorkflowDefinition(null).execute();
  }

  // Test the getWorkflowDefinition operation with a valid options model parameter
  @Test
  public void testGetWorkflowDefinitionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"Financial Approval Flow\", \"description\": \"This is a custom workflow\", \"workflow_configuration\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"workflow_type\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}}, \"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}";
    String getWorkflowDefinitionPath = "/data_product_exchange/v1/workflow_definitions/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetWorkflowDefinitionOptions model
    GetWorkflowDefinitionOptions getWorkflowDefinitionOptionsModel = new GetWorkflowDefinitionOptions.Builder()
      .workflowDefinitionId("testString")
      .build();

    // Invoke getWorkflowDefinition() with a valid options model and verify the result
    Response<WorkflowDefinition> response = dphService.getWorkflowDefinition(getWorkflowDefinitionOptionsModel).execute();
    assertNotNull(response);
    WorkflowDefinition responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getWorkflowDefinitionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getWorkflowDefinition operation with and without retries enabled
  @Test
  public void testGetWorkflowDefinitionWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetWorkflowDefinitionWOptions();

    dphService.disableRetries();
    testGetWorkflowDefinitionWOptions();
  }

  // Test the getWorkflowDefinition operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetWorkflowDefinitionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getWorkflowDefinition(null).execute();
  }

  // Test the deleteWorkflowDefinition operation with a valid options model parameter
  @Test
  public void testDeleteWorkflowDefinitionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String deleteWorkflowDefinitionPath = "/data_product_exchange/v1/workflow_definitions/testString";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteWorkflowDefinitionOptions model
    DeleteWorkflowDefinitionOptions deleteWorkflowDefinitionOptionsModel = new DeleteWorkflowDefinitionOptions.Builder()
      .workflowDefinitionId("testString")
      .build();

    // Invoke deleteWorkflowDefinition() with a valid options model and verify the result
    Response<Void> response = dphService.deleteWorkflowDefinition(deleteWorkflowDefinitionOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteWorkflowDefinitionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteWorkflowDefinition operation with and without retries enabled
  @Test
  public void testDeleteWorkflowDefinitionWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testDeleteWorkflowDefinitionWOptions();

    dphService.disableRetries();
    testDeleteWorkflowDefinitionWOptions();
  }

  // Test the deleteWorkflowDefinition operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteWorkflowDefinitionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.deleteWorkflowDefinition(null).execute();
  }

  // Test the updateWorkflowDefinition operation with a valid options model parameter
  @Test
  public void testUpdateWorkflowDefinitionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"Financial Approval Flow\", \"description\": \"This is a custom workflow\", \"workflow_configuration\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"workflow_type\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}}, \"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\"}";
    String updateWorkflowDefinitionPath = "/data_product_exchange/v1/workflow_definitions/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateWorkflowDefinitionOptions model
    UpdateWorkflowDefinitionOptions updateWorkflowDefinitionOptionsModel = new UpdateWorkflowDefinitionOptions.Builder()
      .workflowDefinitionId("testString")
      .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateWorkflowDefinition() with a valid options model and verify the result
    Response<WorkflowDefinition> response = dphService.updateWorkflowDefinition(updateWorkflowDefinitionOptionsModel).execute();
    assertNotNull(response);
    WorkflowDefinition responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateWorkflowDefinitionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateWorkflowDefinition operation with and without retries enabled
  @Test
  public void testUpdateWorkflowDefinitionWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateWorkflowDefinitionWOptions();

    dphService.disableRetries();
    testUpdateWorkflowDefinitionWOptions();
  }

  // Test the updateWorkflowDefinition operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateWorkflowDefinitionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateWorkflowDefinition(null).execute();
  }

  // Test the getWorkflowSettings operation with a valid options model parameter
  @Test
  public void testGetWorkflowSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"data_access\": {\"default_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"workflow_definitions\": [{\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}]}, \"request_new_product\": {\"default_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"workflow_definitions\": [{\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}]}}";
    String getWorkflowSettingsPath = "/data_product_exchange/v1/workflow_settings";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetWorkflowSettingsOptions model
    GetWorkflowSettingsOptions getWorkflowSettingsOptionsModel = new GetWorkflowSettingsOptions();

    // Invoke getWorkflowSettings() with a valid options model and verify the result
    Response<CatalogWorkflowSettings> response = dphService.getWorkflowSettings(getWorkflowSettingsOptionsModel).execute();
    assertNotNull(response);
    CatalogWorkflowSettings responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getWorkflowSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getWorkflowSettings operation with and without retries enabled
  @Test
  public void testGetWorkflowSettingsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetWorkflowSettingsWOptions();

    dphService.disableRetries();
    testGetWorkflowSettingsWOptions();
  }

  // Test the updateWorkflowSettings operation with a valid options model parameter
  @Test
  public void testUpdateWorkflowSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"data_access\": {\"default_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"workflow_definitions\": [{\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}]}, \"request_new_product\": {\"default_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"workflow_definitions\": [{\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}]}}";
    String updateWorkflowSettingsPath = "/data_product_exchange/v1/workflow_settings";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateWorkflowSettingsOptions model
    UpdateWorkflowSettingsOptions updateWorkflowSettingsOptionsModel = new UpdateWorkflowSettingsOptions.Builder()
      .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateWorkflowSettings() with a valid options model and verify the result
    Response<CatalogWorkflowSettings> response = dphService.updateWorkflowSettings(updateWorkflowSettingsOptionsModel).execute();
    assertNotNull(response);
    CatalogWorkflowSettings responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateWorkflowSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateWorkflowSettings operation with and without retries enabled
  @Test
  public void testUpdateWorkflowSettingsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateWorkflowSettingsWOptions();

    dphService.disableRetries();
    testUpdateWorkflowSettingsWOptions();
  }

  // Test the updateWorkflowSettings operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateWorkflowSettingsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateWorkflowSettings(null).execute();
  }

  // Test the getDataProductStatistics operation with a valid options model parameter
  @Test
  public void testGetDataProductStatisticsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"statistics\": {\"total_count_draft\": 1, \"total_count_available\": 27, \"total_count_retired\": 9}}";
    String getDataProductStatisticsPath = "/data_product_exchange/v1/workstats/data_products";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataProductStatisticsOptions model
    GetDataProductStatisticsOptions getDataProductStatisticsOptionsModel = new GetDataProductStatisticsOptions.Builder()
      .containerId("testString")
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .onlyMyWork(false)
      .build();

    // Invoke getDataProductStatistics() with a valid options model and verify the result
    Response<DataProductStatisticsModel> response = dphService.getDataProductStatistics(getDataProductStatisticsOptionsModel).execute();
    assertNotNull(response);
    DataProductStatisticsModel responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataProductStatisticsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
    assertEquals(Boolean.valueOf(query.get("only_my_work")), Boolean.valueOf(false));
  }

  // Test the getDataProductStatistics operation with and without retries enabled
  @Test
  public void testGetDataProductStatisticsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataProductStatisticsWOptions();

    dphService.disableRetries();
    testGetDataProductStatisticsWOptions();
  }

  // Test the getDataProductStatistics operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductStatisticsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataProductStatistics(null).execute();
  }

  // Test the getDataSharesOverTimeStatistics operation with a valid options model parameter
  @Test
  public void testGetDataSharesOverTimeStatisticsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"statistics\": [{\"group_by\": {\"type\": \"type\", \"value\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"type\": \"data_asset\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}, \"resolution\": \"month\", \"from\": \"2024-01\", \"to\": \"2024-02\", \"periods\": [{\"start_date\": \"2019-01-01T12:00:00.000Z\", \"end_date\": \"2019-01-01T12:00:00.000Z\", \"total_count\": 10, \"subscriptions\": [{\"subscriber_id\": \"subscriberId\", \"delivery_methods\": [\"deliveryMethods\"], \"subscription_id\": \"subscriptionId\", \"creation_time\": \"2019-01-01T12:00:00.000Z\", \"state\": \"state\"}]}]}]}";
    String getDataSharesOverTimeStatisticsPath = "/data_product_exchange/v1/workstats/shares_over_time";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataSharesOverTimeStatisticsOptions model
    GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptionsModel = new GetDataSharesOverTimeStatisticsOptions.Builder()
      .containerId("testString")
      .deliveryMethodId("aaff9159-8ba4-4ae5-a9d7-3e59d5903d72")
      .ownerId("IBMid-6930005O66")
      .includeSubscriptions(false)
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .resolution("hour")
      .onlyMyWork(false)
      .start("testString")
      .build();

    // Invoke getDataSharesOverTimeStatistics() with a valid options model and verify the result
    Response<SharesOverTimeStatisticsModel> response = dphService.getDataSharesOverTimeStatistics(getDataSharesOverTimeStatisticsOptionsModel).execute();
    assertNotNull(response);
    SharesOverTimeStatisticsModel responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataSharesOverTimeStatisticsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
    assertEquals(query.get("delivery_method_id"), "aaff9159-8ba4-4ae5-a9d7-3e59d5903d72");
    assertEquals(query.get("owner_id"), "IBMid-6930005O66");
    assertEquals(Boolean.valueOf(query.get("include_subscriptions")), Boolean.valueOf(false));
    assertEquals(query.get("resolution"), "hour");
    assertEquals(Boolean.valueOf(query.get("only_my_work")), Boolean.valueOf(false));
    assertEquals(query.get("start"), "testString");
  }

  // Test the getDataSharesOverTimeStatistics operation with and without retries enabled
  @Test
  public void testGetDataSharesOverTimeStatisticsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataSharesOverTimeStatisticsWOptions();

    dphService.disableRetries();
    testGetDataSharesOverTimeStatisticsWOptions();
  }

  // Test the getDataSharesOverTimeStatistics operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataSharesOverTimeStatisticsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataSharesOverTimeStatistics(null).execute();
  }

  // Test the getDataSharesOverTimeStatistics operation using the GetDataSharesOverTimeStatisticsPager.getNext() method
  @Test
  public void testGetDataSharesOverTimeStatisticsWithPagerGetNext() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"statistics\":[{\"group_by\":{\"type\":\"type\",\"value\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"type\":\"data_asset\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}},\"resolution\":\"month\",\"from\":\"2024-01\",\"to\":\"2024-02\",\"periods\":[{\"start_date\":\"2019-01-01T12:00:00.000Z\",\"end_date\":\"2019-01-01T12:00:00.000Z\",\"total_count\":10,\"subscriptions\":[{\"subscriber_id\":\"subscriberId\",\"delivery_methods\":[\"deliveryMethods\"],\"subscription_id\":\"subscriptionId\",\"creation_time\":\"2019-01-01T12:00:00.000Z\",\"state\":\"state\"}]}]}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"statistics\":[{\"group_by\":{\"type\":\"type\",\"value\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"type\":\"data_asset\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}},\"resolution\":\"month\",\"from\":\"2024-01\",\"to\":\"2024-02\",\"periods\":[{\"start_date\":\"2019-01-01T12:00:00.000Z\",\"end_date\":\"2019-01-01T12:00:00.000Z\",\"total_count\":10,\"subscriptions\":[{\"subscriber_id\":\"subscriberId\",\"delivery_methods\":[\"deliveryMethods\"],\"subscription_id\":\"subscriptionId\",\"creation_time\":\"2019-01-01T12:00:00.000Z\",\"state\":\"state\"}]}]}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptions = new GetDataSharesOverTimeStatisticsOptions.Builder()
      .containerId("testString")
      .deliveryMethodId("aaff9159-8ba4-4ae5-a9d7-3e59d5903d72")
      .ownerId("IBMid-6930005O66")
      .includeSubscriptions(false)
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .resolution("hour")
      .onlyMyWork(false)
      .build();

    List<AssetListAggregation> allResults = new ArrayList<>();
    GetDataSharesOverTimeStatisticsPager pager = new GetDataSharesOverTimeStatisticsPager(dphService, getDataSharesOverTimeStatisticsOptions);
    while (pager.hasNext()) {
      List<AssetListAggregation> nextPage = pager.getNext();
      assertNotNull(nextPage);
      allResults.addAll(nextPage);
    }
    assertEquals(allResults.size(), 2);
  }
  
  // Test the getDataSharesOverTimeStatistics operation using the GetDataSharesOverTimeStatisticsPager.getAll() method
  @Test
  public void testGetDataSharesOverTimeStatisticsWithPagerGetAll() throws Throwable {
    // Set up the two-page mock response.
    String mockResponsePage1 = "{\"next\":{\"start\":\"1\"},\"total_count\":2,\"limit\":1,\"statistics\":[{\"group_by\":{\"type\":\"type\",\"value\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"type\":\"data_asset\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}},\"resolution\":\"month\",\"from\":\"2024-01\",\"to\":\"2024-02\",\"periods\":[{\"start_date\":\"2019-01-01T12:00:00.000Z\",\"end_date\":\"2019-01-01T12:00:00.000Z\",\"total_count\":10,\"subscriptions\":[{\"subscriber_id\":\"subscriberId\",\"delivery_methods\":[\"deliveryMethods\"],\"subscription_id\":\"subscriptionId\",\"creation_time\":\"2019-01-01T12:00:00.000Z\",\"state\":\"state\"}]}]}]}";
    String mockResponsePage2 = "{\"total_count\":2,\"limit\":1,\"statistics\":[{\"group_by\":{\"type\":\"type\",\"value\":{\"id\":\"2b0bf220-079c-41ee-be56-0242ac120002\",\"type\":\"data_asset\",\"container\":{\"id\":\"d29c42eb-7100-4b7a-8257-c196dbcca1cd\",\"type\":\"catalog\"}}},\"resolution\":\"month\",\"from\":\"2024-01\",\"to\":\"2024-02\",\"periods\":[{\"start_date\":\"2019-01-01T12:00:00.000Z\",\"end_date\":\"2019-01-01T12:00:00.000Z\",\"total_count\":10,\"subscriptions\":[{\"subscriber_id\":\"subscriberId\",\"delivery_methods\":[\"deliveryMethods\"],\"subscription_id\":\"subscriptionId\",\"creation_time\":\"2019-01-01T12:00:00.000Z\",\"state\":\"state\"}]}]}]}";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage1));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponsePage2));
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(400)
      .setBody("{\"message\": \"No more results available!\"}"));

    GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptions = new GetDataSharesOverTimeStatisticsOptions.Builder()
      .containerId("testString")
      .deliveryMethodId("aaff9159-8ba4-4ae5-a9d7-3e59d5903d72")
      .ownerId("IBMid-6930005O66")
      .includeSubscriptions(false)
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .resolution("hour")
      .onlyMyWork(false)
      .build();

    GetDataSharesOverTimeStatisticsPager pager = new GetDataSharesOverTimeStatisticsPager(dphService, getDataSharesOverTimeStatisticsOptions);
    List<AssetListAggregation> allResults = pager.getAll();
    assertNotNull(allResults);
    assertEquals(allResults.size(), 2);
  }
  
  // Test the getSubscriptionList operation with a valid options model parameter
  @Test
  public void testGetSubscriptionListWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"statistics\": [{\"asset_lists\": [{\"id\": \"id\", \"created_at\": \"2025-01-14T18:27:25.000Z\", \"name\": \"name\", \"archived\": true, \"owner\": \"owner\", \"product_id\": \"productId\", \"asset_list_items\": [{\"id\": \"id\", \"asset\": {\"id\": \"id\", \"name\": \"name\"}}]}], \"total_count\": 3.0, \"state\": \"succeeded\"}]}";
    String getSubscriptionListPath = "/data_product_exchange/v1/workstats/list_subscriptions";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetSubscriptionListOptions model
    GetSubscriptionListOptions getSubscriptionListOptionsModel = new GetSubscriptionListOptions.Builder()
      .containerId("testString")
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .onlyMyWork(false)
      .includeItemProperties(false)
      .build();

    // Invoke getSubscriptionList() with a valid options model and verify the result
    Response<SubscriptionsListStatisticsModel> response = dphService.getSubscriptionList(getSubscriptionListOptionsModel).execute();
    assertNotNull(response);
    SubscriptionsListStatisticsModel responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getSubscriptionListPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
    assertEquals(Boolean.valueOf(query.get("only_my_work")), Boolean.valueOf(false));
    assertEquals(Boolean.valueOf(query.get("include_item_properties")), Boolean.valueOf(false));
  }

  // Test the getSubscriptionList operation with and without retries enabled
  @Test
  public void testGetSubscriptionListWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetSubscriptionListWOptions();

    dphService.disableRetries();
    testGetSubscriptionListWOptions();
  }

  // Test the getSubscriptionList operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetSubscriptionListNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getSubscriptionList(null).execute();
  }

  // Test the getSubscriptionStatistics operation with a valid options model parameter
  @Test
  public void testGetSubscriptionStatisticsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"statistics\": {\"total_subscriptions_default_state\": 0, \"total_subscriptions_draft\": 0, \"total_subscriptions_submitted\": 0, \"total_subscriptions_not_started\": 0, \"total_subscriptions_ready_to_deliver\": 1, \"total_subscriptions_redeliver\": 0, \"total_subscriptions_reattempt\": 0, \"total_subscriptions_received\": 1, \"total_subscriptions_in_progress\": 5, \"total_subscriptions_delivered\": 100, \"total_subscriptions_partially_delivered\": 36, \"total_subscriptions_succeeded\": 1000, \"total_subscriptions_failed\": 0, \"total_subscriptions_under_review\": 16, \"total_subscriptions_rerequest\": 0, \"total_subscriptions_cancelled\": 0, \"total_subscriptions_rejected\": 2, \"total_subscriptions_workflow_exception\": 0, \"total_subscriptions_access_revoked\": 0}}";
    String getSubscriptionStatisticsPath = "/data_product_exchange/v1/workstats/subscriptions";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetSubscriptionStatisticsOptions model
    GetSubscriptionStatisticsOptions getSubscriptionStatisticsOptionsModel = new GetSubscriptionStatisticsOptions.Builder()
      .containerId("testString")
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .onlyMyWork(false)
      .build();

    // Invoke getSubscriptionStatistics() with a valid options model and verify the result
    Response<SubscriptionStatisticsModel> response = dphService.getSubscriptionStatistics(getSubscriptionStatisticsOptionsModel).execute();
    assertNotNull(response);
    SubscriptionStatisticsModel responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getSubscriptionStatisticsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
    assertEquals(Boolean.valueOf(query.get("only_my_work")), Boolean.valueOf(false));
  }

  // Test the getSubscriptionStatistics operation with and without retries enabled
  @Test
  public void testGetSubscriptionStatisticsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetSubscriptionStatisticsWOptions();

    dphService.disableRetries();
    testGetSubscriptionStatisticsWOptions();
  }

  // Test the getSubscriptionStatistics operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetSubscriptionStatisticsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getSubscriptionStatistics(null).execute();
  }

  // Test the getTopDataProductStatistics operation with a valid options model parameter
  @Test
  public void testGetTopDataProductStatisticsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"statistics\": [{\"name\": \"name\", \"description\": \"description\", \"rating\": 0, \"size\": 0, \"version\": 0, \"tags\": [\"tags\"], \"subscriptions\": 0, \"is_linked_with_sub_container\": true, \"asset_type\": \"assetType\", \"origin_country\": \"originCountry\", \"total_ratings\": 0, \"catalog_id\": \"catalogId\", \"created_at\": \"2025-01-14T17:11:35.000Z\", \"owner_id\": \"ownerId\", \"asset_state\": \"assetState\", \"asset_attributes\": [\"assetAttributes\"], \"asset_id\": \"assetId\", \"asset_category\": \"assetCategory\", \"creator_id\": \"creatorId\", \"product_id\": \"productId\", \"is_managed_asset\": true}]}";
    String getTopDataProductStatisticsPath = "/data_product_exchange/v1/workstats/top_data_products";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetTopDataProductStatisticsOptions model
    GetTopDataProductStatisticsOptions getTopDataProductStatisticsOptionsModel = new GetTopDataProductStatisticsOptions.Builder()
      .containerId("testString")
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .resolution("hour")
      .onlyMyWork(false)
      .sort("testString")
      .build();

    // Invoke getTopDataProductStatistics() with a valid options model and verify the result
    Response<TopDataProductsStatisticsModel> response = dphService.getTopDataProductStatistics(getTopDataProductStatisticsOptionsModel).execute();
    assertNotNull(response);
    TopDataProductsStatisticsModel responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getTopDataProductStatisticsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
    assertEquals(query.get("resolution"), "hour");
    assertEquals(Boolean.valueOf(query.get("only_my_work")), Boolean.valueOf(false));
    assertEquals(query.get("sort"), "testString");
  }

  // Test the getTopDataProductStatistics operation with and without retries enabled
  @Test
  public void testGetTopDataProductStatisticsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetTopDataProductStatisticsWOptions();

    dphService.disableRetries();
    testGetTopDataProductStatisticsWOptions();
  }

  // Test the getTopDataProductStatistics operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetTopDataProductStatisticsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getTopDataProductStatistics(null).execute();
  }

  // Test the listDataProductDomains operation with a valid options model parameter
  @Test
  public void testListDataProductDomainsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"domains\": [{\"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"trace\": \"trace\", \"errors\": [{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}], \"name\": \"Operations\", \"description\": \"This is a description of the data product domain.\", \"id\": \"id\", \"created_by\": \"createdBy\", \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"last_updated_by\": \"lastUpdatedBy\", \"member_roles\": {\"user_iam_id\": \"userIamId\", \"roles\": [\"roles\"]}, \"properties\": {\"value\": \"value\"}, \"sub_domains\": [{\"name\": \"Operations\", \"id\": \"id\", \"description\": \"description\"}], \"workflow_settings\": {\"request_new_product\": {\"is_customized\": true, \"form_input\": {\"form_sections\": [{\"name\": \"name\", \"fields\": [{\"label\": \"label\", \"type\": \"short_text\", \"required\": true, \"description\": \"description\", \"options\": [\"options\"], \"validation\": {\"min_value\": 0, \"max_value\": 0, \"min_date\": \"2019-01-01T12:00:00.000Z\", \"max_date\": \"2019-01-01T12:00:00.000Z\"}}]}]}}}, \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}}]}";
    String listDataProductDomainsPath = "/data_product_exchange/v1/domains";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListDataProductDomainsOptions model
    ListDataProductDomainsOptions listDataProductDomainsOptionsModel = new ListDataProductDomainsOptions.Builder()
      .containerId("testString")
      .includeSubdomains(true)
      .build();

    // Invoke listDataProductDomains() with a valid options model and verify the result
    Response<DataProductDomainCollection> response = dphService.listDataProductDomains(listDataProductDomainsOptionsModel).execute();
    assertNotNull(response);
    DataProductDomainCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listDataProductDomainsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
    assertEquals(Boolean.valueOf(query.get("include_subdomains")), Boolean.valueOf(true));
  }

  // Test the listDataProductDomains operation with and without retries enabled
  @Test
  public void testListDataProductDomainsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListDataProductDomainsWOptions();

    dphService.disableRetries();
    testListDataProductDomainsWOptions();
  }

  // Test the createDataProductDomain operation with a valid options model parameter
  @Test
  public void testCreateDataProductDomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"trace\": \"trace\", \"errors\": [{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}], \"name\": \"Operations\", \"description\": \"This is a description of the data product domain.\", \"id\": \"id\", \"created_by\": \"createdBy\", \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"last_updated_by\": \"lastUpdatedBy\", \"member_roles\": {\"user_iam_id\": \"userIamId\", \"roles\": [\"roles\"]}, \"properties\": {\"value\": \"value\"}, \"sub_domains\": [{\"name\": \"Operations\", \"id\": \"id\", \"description\": \"description\"}], \"workflow_settings\": {\"request_new_product\": {\"is_customized\": true, \"form_input\": {\"form_sections\": [{\"name\": \"name\", \"fields\": [{\"label\": \"label\", \"type\": \"short_text\", \"required\": true, \"description\": \"description\", \"options\": [\"options\"], \"validation\": {\"min_value\": 0, \"max_value\": 0, \"min_date\": \"2019-01-01T12:00:00.000Z\", \"max_date\": \"2019-01-01T12:00:00.000Z\"}}]}]}}}, \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}}";
    String createDataProductDomainPath = "/data_product_exchange/v1/domains";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("ed580171-a6e4-4b93-973f-ae2f2f62991b")
      .type("catalog")
      .build();

    // Construct an instance of the ErrorExtraResource model
    ErrorExtraResource errorExtraResourceModel = new ErrorExtraResource.Builder()
      .id("testString")
      .timestamp(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .environmentName("testString")
      .httpStatus(Long.valueOf("0"))
      .sourceCluster(Long.valueOf("0"))
      .sourceComponent(Long.valueOf("0"))
      .transactionId(Long.valueOf("0"))
      .build();

    // Construct an instance of the ErrorModelResource model
    ErrorModelResource errorModelResourceModel = new ErrorModelResource.Builder()
      .code("request_body_error")
      .message("testString")
      .extra(errorExtraResourceModel)
      .moreInfo("testString")
      .build();

    // Construct an instance of the MemberRolesSchema model
    MemberRolesSchema memberRolesSchemaModel = new MemberRolesSchema.Builder()
      .userIamId("testString")
      .roles(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the PropertiesSchema model
    PropertiesSchema propertiesSchemaModel = new PropertiesSchema.Builder()
      .value("testString")
      .build();

    // Construct an instance of the InitializeSubDomain model
    InitializeSubDomain initializeSubDomainModel = new InitializeSubDomain.Builder()
      .name("Sub domain 1")
      .id("testString")
      .description("New sub domain 1")
      .build();

    // Construct an instance of the ContainerIdentity model
    ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();

    // Construct an instance of the CreateDataProductDomainOptions model
    CreateDataProductDomainOptions createDataProductDomainOptionsModel = new CreateDataProductDomainOptions.Builder()
      .container(containerReferenceModel)
      .trace("testString")
      .errors(java.util.Arrays.asList(errorModelResourceModel))
      .name("Test domain")
      .description("The sample description for new domain")
      .id("testString")
      .createdBy("testString")
      .lastUpdatedAt(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .lastUpdatedBy("testString")
      .memberRoles(memberRolesSchemaModel)
      .xProperties(propertiesSchemaModel)
      .subDomains(java.util.Arrays.asList(initializeSubDomainModel))
      .subContainer(containerIdentityModel)
      .linkToSubcontainers(false)
      .build();

    // Invoke createDataProductDomain() with a valid options model and verify the result
    Response<DataProductDomain> response = dphService.createDataProductDomain(createDataProductDomainOptionsModel).execute();
    assertNotNull(response);
    DataProductDomain responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDataProductDomainPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("link_to_subcontainers")), Boolean.valueOf(false));
  }

  // Test the createDataProductDomain operation with and without retries enabled
  @Test
  public void testCreateDataProductDomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDataProductDomainWOptions();

    dphService.disableRetries();
    testCreateDataProductDomainWOptions();
  }

  // Test the createDataProductDomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDataProductDomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDataProductDomain(null).execute();
  }

  // Test the createDataProductSubdomain operation with a valid options model parameter
  @Test
  public void testCreateDataProductSubdomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"Operations\", \"id\": \"id\", \"description\": \"description\"}";
    String createDataProductSubdomainPath = "/data_product_exchange/v1/domains/testString/subdomains";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the CreateDataProductSubdomainOptions model
    CreateDataProductSubdomainOptions createDataProductSubdomainOptionsModel = new CreateDataProductSubdomainOptions.Builder()
      .domainId("testString")
      .containerId("testString")
      .name("Sub domain 1")
      .id("testString")
      .description("New sub domain 1")
      .build();

    // Invoke createDataProductSubdomain() with a valid options model and verify the result
    Response<InitializeSubDomain> response = dphService.createDataProductSubdomain(createDataProductSubdomainOptionsModel).execute();
    assertNotNull(response);
    InitializeSubDomain responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDataProductSubdomainPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the createDataProductSubdomain operation with and without retries enabled
  @Test
  public void testCreateDataProductSubdomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDataProductSubdomainWOptions();

    dphService.disableRetries();
    testCreateDataProductSubdomainWOptions();
  }

  // Test the createDataProductSubdomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDataProductSubdomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDataProductSubdomain(null).execute();
  }

  // Test the getDomain operation with a valid options model parameter
  @Test
  public void testGetDomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"trace\": \"trace\", \"errors\": [{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}], \"name\": \"Operations\", \"description\": \"This is a description of the data product domain.\", \"id\": \"id\", \"created_by\": \"createdBy\", \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"last_updated_by\": \"lastUpdatedBy\", \"member_roles\": {\"user_iam_id\": \"userIamId\", \"roles\": [\"roles\"]}, \"properties\": {\"value\": \"value\"}, \"sub_domains\": [{\"name\": \"Operations\", \"id\": \"id\", \"description\": \"description\"}], \"workflow_settings\": {\"request_new_product\": {\"is_customized\": true, \"form_input\": {\"form_sections\": [{\"name\": \"name\", \"fields\": [{\"label\": \"label\", \"type\": \"short_text\", \"required\": true, \"description\": \"description\", \"options\": [\"options\"], \"validation\": {\"min_value\": 0, \"max_value\": 0, \"min_date\": \"2019-01-01T12:00:00.000Z\", \"max_date\": \"2019-01-01T12:00:00.000Z\"}}]}]}}}, \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}}";
    String getDomainPath = "/data_product_exchange/v1/domains/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDomainOptions model
    GetDomainOptions getDomainOptionsModel = new GetDomainOptions.Builder()
      .domainId("testString")
      .build();

    // Invoke getDomain() with a valid options model and verify the result
    Response<DataProductDomain> response = dphService.getDomain(getDomainOptionsModel).execute();
    assertNotNull(response);
    DataProductDomain responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDomainPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getDomain operation with and without retries enabled
  @Test
  public void testGetDomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDomainWOptions();

    dphService.disableRetries();
    testGetDomainWOptions();
  }

  // Test the getDomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDomain(null).execute();
  }

  // Test the deleteDomain operation with a valid options model parameter
  @Test
  public void testDeleteDomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String deleteDomainPath = "/data_product_exchange/v1/domains/testString";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteDomainOptions model
    DeleteDomainOptions deleteDomainOptionsModel = new DeleteDomainOptions.Builder()
      .domainId("testString")
      .build();

    // Invoke deleteDomain() with a valid options model and verify the result
    Response<Void> response = dphService.deleteDomain(deleteDomainOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteDomainPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteDomain operation with and without retries enabled
  @Test
  public void testDeleteDomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testDeleteDomainWOptions();

    dphService.disableRetries();
    testDeleteDomainWOptions();
  }

  // Test the deleteDomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteDomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.deleteDomain(null).execute();
  }

  // Test the updateDataProductDomain operation with a valid options model parameter
  @Test
  public void testUpdateDataProductDomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"trace\": \"trace\", \"errors\": [{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}], \"name\": \"Operations\", \"description\": \"This is a description of the data product domain.\", \"id\": \"id\", \"created_by\": \"createdBy\", \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"last_updated_by\": \"lastUpdatedBy\", \"member_roles\": {\"user_iam_id\": \"userIamId\", \"roles\": [\"roles\"]}, \"properties\": {\"value\": \"value\"}, \"sub_domains\": [{\"name\": \"Operations\", \"id\": \"id\", \"description\": \"description\"}], \"workflow_settings\": {\"request_new_product\": {\"is_customized\": true, \"form_input\": {\"form_sections\": [{\"name\": \"name\", \"fields\": [{\"label\": \"label\", \"type\": \"short_text\", \"required\": true, \"description\": \"description\", \"options\": [\"options\"], \"validation\": {\"min_value\": 0, \"max_value\": 0, \"min_date\": \"2019-01-01T12:00:00.000Z\", \"max_date\": \"2019-01-01T12:00:00.000Z\"}}]}]}}}, \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}}";
    String updateDataProductDomainPath = "/data_product_exchange/v1/domains/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDataProductDomainOptions model
    UpdateDataProductDomainOptions updateDataProductDomainOptionsModel = new UpdateDataProductDomainOptions.Builder()
      .domainId("testString")
      .containerId("testString")
      .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDataProductDomain() with a valid options model and verify the result
    Response<DataProductDomain> response = dphService.updateDataProductDomain(updateDataProductDomainOptionsModel).execute();
    assertNotNull(response);
    DataProductDomain responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDataProductDomainPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the updateDataProductDomain operation with and without retries enabled
  @Test
  public void testUpdateDataProductDomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDataProductDomainWOptions();

    dphService.disableRetries();
    testUpdateDataProductDomainWOptions();
  }

  // Test the updateDataProductDomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDataProductDomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDataProductDomain(null).execute();
  }

  // Test the getContractTemplatesByDomain operation with a valid options model parameter
  @Test
  public void testGetContractTemplatesByDomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"data_product_versions\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String getContractTemplatesByDomainPath = "/data_product_exchange/v1/domains/testString/contract_templates";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetContractTemplatesByDomainOptions model
    GetContractTemplatesByDomainOptions getContractTemplatesByDomainOptionsModel = new GetContractTemplatesByDomainOptions.Builder()
      .domainId("testString")
      .containerId("testString")
      .build();

    // Invoke getContractTemplatesByDomain() with a valid options model and verify the result
    Response<DataProductVersionCollection> response = dphService.getContractTemplatesByDomain(getContractTemplatesByDomainOptionsModel).execute();
    assertNotNull(response);
    DataProductVersionCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getContractTemplatesByDomainPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the getContractTemplatesByDomain operation with and without retries enabled
  @Test
  public void testGetContractTemplatesByDomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetContractTemplatesByDomainWOptions();

    dphService.disableRetries();
    testGetContractTemplatesByDomainWOptions();
  }

  // Test the getContractTemplatesByDomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetContractTemplatesByDomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getContractTemplatesByDomain(null).execute();
  }

  // Test the getDataProductByDomain operation with a valid options model parameter
  @Test
  public void testGetDataProductByDomainWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"data_product_versions\": [{\"version\": \"1.0.0\", \"state\": \"draft\", \"data_product\": {\"id\": \"b38df608-d34b-4d58-8136-ed25e6c6684e\", \"release\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}, \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"name\": \"My Data Product\", \"description\": \"This is a description of My Data Product.\", \"tags\": [\"tags\"], \"types\": [\"data\"], \"contract_terms\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"id\": \"id\", \"documents\": [{\"url\": \"url\", \"type\": \"terms_and_conditions\", \"name\": \"name\", \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"attachment\": {\"id\": \"id\"}, \"upload_url\": \"uploadUrl\"}], \"error_msg\": \"errorMsg\", \"overview\": {\"api_version\": \"v3.1.0\", \"kind\": \"DataContract\", \"status\": \"proposed\", \"name\": \"Sample Data Contract\", \"version\": \"0.0.0\", \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"tenant\": \"tenant1\", \"data_product\": \"Customer Data Product\", \"contract_created_ts\": \"2024-01-15T09:30:00.000Z\", \"tags\": [\"tags\"]}, \"description\": {\"purpose\": \"Used for customer behavior analysis.\", \"limitations\": \"Data cannot be used for marketing.\", \"usage\": \"Data should be used only for analytics.\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}, \"team\": {\"id\": \"team-001\", \"name\": \"Data Governance Team\", \"description\": \"Team responsible for data governance and quality\", \"members\": [{\"id\": \"member-001\", \"user_id\": \"IBMid-691000IN4G\", \"name\": \"John Doe\", \"role\": \"owner\", \"description\": \"Responsible for data quality and governance\", \"date_in\": \"2024-01-15\", \"date_out\": \"2024-12-31\", \"replaced_by_username\": \"jane_smith\", \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}, \"roles\": [{\"id\": \"role-001\", \"role\": \"owner\", \"access\": \"read\", \"first_level_approvers\": \"manager_user\", \"second_level_approvers\": \"director_user\", \"description\": \"Administrator role with full access\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"price\": {\"id\": \"price-001\", \"amount\": \"100.0\", \"currency\": \"USD\", \"unit\": \"megabyte\"}, \"sla\": {\"default_element\": \"Standard SLA Policy\", \"properties\": [{\"id\": \"sla-prop-001\", \"property\": \"Uptime Guarantee\", \"value\": \"99.9\", \"value_ext\": \"extended_value\", \"unit\": \"d\", \"element\": \"column1,column2\", \"driver\": \"regulatory\", \"description\": \"Guaranteed uptime for the service\", \"scheduler\": \"cron\", \"schedule\": \"0 20 * * *\"}]}, \"support\": [{\"id\": \"support-001\", \"channel\": \"Email Support\", \"url\": \"https://support.example.com\", \"description\": \"Primary support channel for technical issues\", \"tool\": \"slack\", \"scope\": \"interactive\", \"invitation_url\": \"https://slack.com/invite/abc123\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"contract_test\": [{\"id\": \"7c8d9e0f-1a2b-4c4d-8e6f-7a8b9c0d1e2f\", \"status\": \"failed\", \"data_contract_id\": \"58be8340-2844-47ab-9528-c6d0cb235354\", \"data_contract_name\": \"my contract\", \"data_contract_version\": \"1.2.3\", \"start_time\": \"2026-01-15T09:18:26.923Z\", \"run_by\": \"runBy\", \"message\": \"Data contract test completed with errors\", \"error_messages\": [{\"code\": \"code\", \"message\": \"message\"}], \"contract\": {\"id\": \"0ea9cf16-542f-4f3d-baf6-9e20da1939f8\", \"name\": \"my contract\", \"version\": \"1.2.3\"}, \"server_mappings\": [{\"server\": \"snowflake_1\", \"connection\": {\"id\": \"e4f6f8d8-7d38-43a5-b5e2-93edf7e65ac9\"}}], \"data_product\": \"restricted DP\", \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.697Z\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"check_results\": [{\"dataset\": {\"name\": \"BNFT_PKG_PRCP\", \"asset_id\": \"019fd636-3693-453c-b857-ad857ddc9642\", \"field\": \"CLAIM_ID\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}, \"status\": \"error\", \"failed_record_count\": 42, \"tested_record_count\": 10000, \"passed_record_count\": 10000, \"run_by\": \"runBy\", \"logs\": [{\"level\": \"error\", \"message\": \"CDIWC6540E: Unexpected response from external service call\", \"timestamp\": \"2026-01-18T16:18:15.155Z\"}], \"start\": \"2026-01-15T09:18:26.923Z\", \"end\": \"2026-01-15T09:18:27.161Z\"}], \"project_id\": \"16e54701-ec4e-4619-85c4-736ef434dd75\", \"schema_validation_results\": {\"mapKey\": [{\"level\": \"COLUMN\", \"message\": \"Column 'CLAIM_ID' type mismatch.\", \"blocking\": false, \"column_name\": \"CLAIM_ID\", \"actual_value\": \"integer\", \"failure_type\": \"COLUMN_TYPE_MISMATCH\", \"expected_value\": \"string\"}]}, \"data_assets\": [{\"id\": \"asset-cams-orders-001\", \"name\": \"orders\", \"physical_name\": \"TBL_ORDERS\", \"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"exists\": true, \"physical_type\": {\"expected\": \"table\", \"actual\": \"table\", \"status\": \"pass\"}, \"columns_summary\": {\"expected_count\": 6, \"actual_count\": 6, \"matched_count\": 5, \"missing_count\": 1, \"unexpected_count\": 1}, \"missing_columns\": [\"missingColumns\"], \"unexpected_columns\": [\"unexpectedColumns\"]}, \"columns\": [{\"name\": \"order_id\", \"physical_name\": \"ORDER_ID\", \"status\": \"pass\", \"schema_validation\": {\"status\": \"pass\", \"exists\": true, \"type\": {\"expected_logical_type\": \"string\", \"actual_logical_type\": \"string\", \"expected_physical_type\": \"VARCHAR(36)\", \"actual_physical_type\": \"VARCHAR(36)\", \"status\": \"pass\"}, \"required\": {\"expected_required\": true, \"actual_nullable\": false, \"null_count\": 0, \"status\": \"pass\"}, \"primary_key\": {\"expected_primary_key\": true, \"actual_primary_key\": true, \"expected_position\": 1, \"actual_position\": 1, \"status\": \"pass\"}, \"unique\": {\"expected_unique\": true, \"duplicate_count\": 0, \"status\": \"pass\"}}, \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"data_quality_checks\": [{\"id\": \"chk-ord-id-not-empty\", \"name\": \"Order ID cannot be blank\", \"type\": \"library\", \"dimension\": \"completeness\", \"metric\": \"nullValues\", \"query\": \"SELECT COUNT(*) FROM ${table} WHERE ${column} <= 0\", \"must_be\": 0, \"must_not_be\": 9, \"must_be_greater_than\": 1000000, \"must_be_greater_or_equal_to\": 22, \"must_be_less_than\": 14, \"must_be_less_or_equal_to\": 19, \"must_be_between\": [13], \"must_not_be_between\": [16], \"business_impact\": \"High\", \"severity\": \"critical\", \"unit\": \"rows\", \"results\": {\"tested_record_count\": 1500000, \"passed_record_count\": 1500000, \"failed_record_count\": 0, \"failure_percentage\": 0.0, \"status\": \"pass\"}, \"data_quality_rule\": {\"id\": \"9e1c1ecb-5122-4dab-95ff-cf8c7f45261a\", \"name\": \"test sql id 2\", \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}}}]}], \"job\": {\"id\": \"job-12345\", \"run\": {\"id\": \"run-67890\", \"state\": \"completed\"}}, \"summary\": {\"status\": \"fail\", \"schema_validation\": {\"status\": \"fail\", \"total_assets\": 2, \"passed_assets\": 1, \"failed_assets\": 1, \"missing_assets_count\": 0, \"total_columns\": 12, \"passed_columns\": 10, \"failed_columns\": 2, \"missing_columns_count\": 1, \"type_mismatch_count\": 1, \"unexpected_columns_count\": 1}, \"data_quality\": {\"status\": \"fail\", \"total_checks\": 8, \"passed_checks\": 6, \"failed_checks\": 2, \"error_checks\": 0}}}], \"servers\": [{\"id\": \"id\", \"server\": \"server\", \"asset\": {\"name\": \"name\", \"id\": \"id\"}, \"connection_id\": \"connectionId\", \"type\": \"type\", \"description\": \"description\", \"environment\": \"environment\", \"account\": \"account\", \"catalog\": \"catalog\", \"database\": \"database\", \"dataset\": \"dataset\", \"delimiter\": \"delimiter\", \"endpoint_url\": \"endpointUrl\", \"format\": \"format\", \"host\": \"host\", \"location\": \"location\", \"path\": \"path\", \"port\": \"port\", \"project\": \"project\", \"region\": \"region\", \"region_name\": \"regionName\", \"schema\": \"schema\", \"service_name\": \"serviceName\", \"staging_dir\": \"stagingDir\", \"stream\": \"stream\", \"warehouse\": \"warehouse\", \"roles\": [\"roles\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}], \"schema\": [{\"id\": \"schema-001\", \"asset_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"connection_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"type\": \"table\", \"description\": \"description\", \"connection_path\": \"connectionPath\", \"physical_type\": \"physicalType\", \"business_name\": \"businessName\", \"logical_type\": \"logicalType\", \"physical_name\": \"physicalName\", \"data_granularity_description\": \"dataGranularityDescription\", \"physical_schema\": \"physicalSchema\", \"server\": \"server\", \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"tags\": [\"tags\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"properties\": [{\"id\": \"id\", \"name\": \"name\", \"primary_key\": true, \"primary_key_position\": 0, \"logical_type\": \"logicalType\", \"logical_type_options\": {\"format\": \"date-time\", \"minimum\": \"0\", \"maximum\": \"100\", \"min_length\": 1, \"max_length\": 255, \"pattern\": \"^[A-Z][a-z]+$\", \"exclusive_maximum\": \"exclusiveMaximum\", \"exclusive_minimum\": \"exclusiveMinimum\", \"timezone\": true, \"default_timezone\": \"UTC\", \"multiple_of\": 10, \"max_properties\": 0, \"min_properties\": 0, \"required\": [\"required\"], \"max_items\": 0, \"min_items\": 0, \"unique_items\": false}, \"physical_type\": \"physicalType\", \"required\": true, \"unique\": true, \"description\": \"description\", \"business_name\": \"businessName\", \"tags\": [\"tags\"], \"examples\": [\"examples\"], \"partitioned\": false, \"partition_key_position\": 0, \"classification\": \"classification\", \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"physical_name\": \"physicalName\", \"encrypted_name\": \"encryptedName\", \"transform_source_objects\": [\"transformSourceObjects\"], \"transform_logic\": \"transformLogic\", \"transform_description\": \"transformDescription\", \"critical_data_element\": false, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"quality\": [{\"id\": \"quality-rule-001\", \"type\": \"sql\", \"description\": \"description\", \"tags\": [\"tags\"], \"metric\": \"metric\", \"threshold\": \"threshold\", \"valid_values\": [\"validValues\"], \"dimension\": \"dimension\", \"method\": \"method\", \"severity\": \"severity\", \"business_impact\": \"businessImpact\", \"scheduler\": \"scheduler\", \"schedule\": \"schedule\", \"rule\": \"rule\", \"implementation\": \"implementation\", \"engine\": \"engine\", \"must_be_less_than\": \"mustBeLessThan\", \"must_be_less_or_equal_to\": \"mustBeLessOrEqualTo\", \"must_be_greater_than\": \"mustBeGreaterThan\", \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}], \"must_be_greater_or_equal_to\": \"mustBeGreaterOrEqualTo\", \"must_be_between\": [\"mustBeBetween\"], \"must_not_be_between\": [\"mustNotBeBetween\"], \"must_be\": \"mustBe\", \"must_not_be\": \"mustNotBe\", \"name\": \"name\", \"unit\": \"unit\", \"query\": \"query\", \"arguments\": {\"mapKey\": \"inner\"}, \"authoritative_definitions\": [{\"id\": \"auth-def-001\", \"url\": \"https://data.example.com/authoritative-source\", \"type\": \"database\", \"description\": \"This is the primary authoritative source for customer data\"}]}], \"relationships\": [{\"type\": \"foreignKey\", \"from\": [\"from\"], \"to\": [\"to\"], \"custom_properties\": [{\"id\": \"custom-prop-001\", \"property\": \"customPropertyKey\", \"value\": \"customPropertyValue\", \"description\": \"This is a custom property for tracking purposes\"}]}]}], \"data_contract_id\": \"2b0bf220-079c-41ee-be56-0242ac120002\"}], \"domain\": {\"id\": \"id\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}, \"parts_out\": [{\"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"type\": \"data_asset\"}, \"delivery_methods\": [{\"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"getproperties\": {\"producer_input\": {\"engine_details\": {\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"access_token_ids\": [\"accessTokenIds\"]}}}]}], \"workflows\": {\"order_access_request\": {\"task_assignee_users\": [\"taskAssigneeUsers\"], \"pre_approved_users\": [\"preApprovedUsers\"], \"custom_workflow_definition\": {\"id\": \"18bdbde1-918e-4ecf-aa23-6727bf319e14\"}}}, \"dataview_enabled\": false, \"comments\": \"Comments by a producer that are provided either at the time of data product version creation or retiring\", \"access_control\": {\"owner\": \"IBMid-696000KYV9\"}, \"last_updated_at\": \"2019-01-01T12:00:00.000Z\", \"created_date\": \"2019-01-01T12:00:00.000Z\", \"published_date\": \"2019-01-01T12:00:00.000Z\", \"sub_container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\"}, \"member_roles\": {\"anyKey\": \"anyValue\"}, \"contract_test_status\": \"contractTestStatus\", \"contract_test_last_run_at\": \"2019-01-01T12:00:00.000Z\", \"is_restricted\": true, \"id\": \"2b0bf220-079c-41ee-be56-0242ac120002@d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"asset\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}}}]}";
    String getDataProductByDomainPath = "/data_product_exchange/v1/domains/testString/data_products";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDataProductByDomainOptions model
    GetDataProductByDomainOptions getDataProductByDomainOptionsModel = new GetDataProductByDomainOptions.Builder()
      .domainId("testString")
      .containerId("testString")
      .build();

    // Invoke getDataProductByDomain() with a valid options model and verify the result
    Response<DataProductVersionCollection> response = dphService.getDataProductByDomain(getDataProductByDomainOptionsModel).execute();
    assertNotNull(response);
    DataProductVersionCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDataProductByDomainPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("container.id"), "testString");
  }

  // Test the getDataProductByDomain operation with and without retries enabled
  @Test
  public void testGetDataProductByDomainWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDataProductByDomainWOptions();

    dphService.disableRetries();
    testGetDataProductByDomainWOptions();
  }

  // Test the getDataProductByDomain operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductByDomainNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDataProductByDomain(null).execute();
  }

  // Test the createS3Bucket operation with a valid options model parameter
  @Test
  public void testCreateS3BucketWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"bucket_name\": \"bucketName\", \"bucket_location\": \"bucketLocation\", \"role_arn\": \"roleArn\", \"bucket_type\": \"bucketType\", \"shared\": true}";
    String createS3BucketPath = "/data_product_exchange/v1/bucket";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the CreateS3BucketOptions model
    CreateS3BucketOptions createS3BucketOptionsModel = new CreateS3BucketOptions.Builder()
      .isShared(true)
      .build();

    // Invoke createS3Bucket() with a valid options model and verify the result
    Response<BucketResponse> response = dphService.createS3Bucket(createS3BucketOptionsModel).execute();
    assertNotNull(response);
    BucketResponse responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createS3BucketPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Boolean.valueOf(query.get("is_shared")), Boolean.valueOf(true));
  }

  // Test the createS3Bucket operation with and without retries enabled
  @Test
  public void testCreateS3BucketWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateS3BucketWOptions();

    dphService.disableRetries();
    testCreateS3BucketWOptions();
  }

  // Test the createS3Bucket operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateS3BucketNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createS3Bucket(null).execute();
  }

  // Test the getS3BucketValidation operation with a valid options model parameter
  @Test
  public void testGetS3BucketValidationWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"bucket_exists\": true}";
    String getS3BucketValidationPath = "/data_product_exchange/v1/bucket/validate/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetS3BucketValidationOptions model
    GetS3BucketValidationOptions getS3BucketValidationOptionsModel = new GetS3BucketValidationOptions.Builder()
      .bucketName("testString")
      .build();

    // Invoke getS3BucketValidation() with a valid options model and verify the result
    Response<BucketValidationResponse> response = dphService.getS3BucketValidation(getS3BucketValidationOptionsModel).execute();
    assertNotNull(response);
    BucketValidationResponse responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getS3BucketValidationPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getS3BucketValidation operation with and without retries enabled
  @Test
  public void testGetS3BucketValidationWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetS3BucketValidationWOptions();

    dphService.disableRetries();
    testGetS3BucketValidationWOptions();
  }

  // Test the getS3BucketValidation operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetS3BucketValidationNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getS3BucketValidation(null).execute();
  }

  // Test the createSubscription operation with a valid options model parameter
  @Test
  public void testCreateSubscriptionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"name\", \"description\": \"description\", \"data_product_version_id\": \"dataProductVersionId\", \"business_justification\": \"businessJustification\", \"item_properties\": [{\"data_product_part_id\": \"dataProductPartId\", \"delivery_method\": {\"id\": \"a1b2c3d4-e5f6-7890-abcd-ef1234567890\", \"resource_key\": \"delivery_method_resource_key\"}, \"consumer_input\": {\"query_values\": [{\"name\": \"name\", \"type\": \"type\", \"value\": \"value\"}], \"format\": \"avro\", \"catalog\": \"catalog\", \"schema\": \"schema\", \"table\": \"table\", \"target_connection\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"connection_properties\": {\"anyKey\": \"anyValue\"}}, \"source_connection\": {\"id\": \"2b0bf220-079c-41ee-be56-0242ac120002\", \"name\": \"name\", \"container\": {\"id\": \"d29c42eb-7100-4b7a-8257-c196dbcca1cd\", \"type\": \"catalog\"}, \"connection_properties\": {\"anyKey\": \"anyValue\"}}, \"engines\": [{\"display_name\": \"Iceberg Engine\", \"engine_id\": \"presto767\", \"engine_port\": \"34567\", \"engine_host\": \"a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud\", \"engine_type\": \"spark\", \"associated_catalogs\": [\"associatedCatalogs\"]}], \"columns_input\": [{\"name\": \"name\", \"type\": \"type\"}], \"dynamic_properties\": {\"anyKey\": \"anyValue\"}}, \"auto_mark_delivered\": \"autoMarkDelivered\"}], \"id\": \"id\", \"state\": \"received\"}";
    String createSubscriptionPath = "/data_product_exchange/v1/subscriptions";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the DeliveryMethodReference model
    DeliveryMethodReference deliveryMethodReferenceModel = new DeliveryMethodReference.Builder()
      .id("a1b2c3d4-e5f6-7890-abcd-ef1234567890")
      .resourceKey("delivery_method_resource_key")
      .build();

    // Construct an instance of the QueryValue model
    QueryValue queryValueModel = new QueryValue.Builder()
      .name("testString")
      .type("testString")
      .value("testString")
      .build();

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();

    // Construct an instance of the SubscriptionConnection model
    SubscriptionConnection subscriptionConnectionModel = new SubscriptionConnection.Builder()
      .id("2b0bf220-079c-41ee-be56-0242ac120002")
      .name("testString")
      .container(containerReferenceModel)
      .connectionProperties(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .build();

    // Construct an instance of the EngineDetailsModel model
    EngineDetailsModel engineDetailsModelModel = new EngineDetailsModel.Builder()
      .displayName("Iceberg Engine")
      .engineId("presto767")
      .enginePort("34567")
      .engineHost("a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud")
      .engineType("spark")
      .associatedCatalogs(java.util.Arrays.asList("testString"))
      .build();

    // Construct an instance of the ColumnInput model
    ColumnInput columnInputModel = new ColumnInput.Builder()
      .name("testString")
      .type("testString")
      .build();

    // Construct an instance of the SubscriptionItemPropertiesConsumerInput model
    SubscriptionItemPropertiesConsumerInput subscriptionItemPropertiesConsumerInputModel = new SubscriptionItemPropertiesConsumerInput.Builder()
      .queryValues(java.util.Arrays.asList(queryValueModel))
      .format("avro")
      .catalog("testString")
      .schema("testString")
      .table("testString")
      .targetConnection(subscriptionConnectionModel)
      .sourceConnection(subscriptionConnectionModel)
      .engines(java.util.Arrays.asList(engineDetailsModelModel))
      .columnsInput(java.util.Arrays.asList(columnInputModel))
      .dynamicProperties(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .build();

    // Construct an instance of the SubscriptionItemProperties model
    SubscriptionItemProperties subscriptionItemPropertiesModel = new SubscriptionItemProperties.Builder()
      .dataProductPartId("testString")
      .deliveryMethod(deliveryMethodReferenceModel)
      .consumerInput(subscriptionItemPropertiesConsumerInputModel)
      .autoMarkDelivered("testString")
      .build();

    // Construct an instance of the CreateSubscriptionOptions model
    CreateSubscriptionOptions createSubscriptionOptionsModel = new CreateSubscriptionOptions.Builder()
      .name("My CSV Data Extract Subscription")
      .description("Subscribe to data product with CSV extract delivery")
      .dataProductVersionId("testString")
      .businessJustification("testString")
      .itemProperties(java.util.Arrays.asList(subscriptionItemPropertiesModel))
      .state("submitted")
      .build();

    // Invoke createSubscription() with a valid options model and verify the result
    Response<SubscriptionResponse> response = dphService.createSubscription(createSubscriptionOptionsModel).execute();
    assertNotNull(response);
    SubscriptionResponse responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createSubscriptionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createSubscription operation with and without retries enabled
  @Test
  public void testCreateSubscriptionWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateSubscriptionWOptions();

    dphService.disableRetries();
    testCreateSubscriptionWOptions();
  }

  // Test the updateSubscriptionItem operation with a valid options model parameter
  @Test
  public void testUpdateSubscriptionItemWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"code\": \"request_body_error\", \"message\": \"message\", \"extra\": {\"id\": \"id\", \"timestamp\": \"2019-01-01T12:00:00.000Z\", \"environment_name\": \"environmentName\", \"http_status\": 0, \"source_cluster\": 0, \"source_component\": 0, \"transaction_id\": 0}, \"more_info\": \"moreInfo\"}";
    String updateSubscriptionItemPath = "/data_product_exchange/v1/subscriptions/testString/items/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateSubscriptionItemOptions model
    UpdateSubscriptionItemOptions updateSubscriptionItemOptionsModel = new UpdateSubscriptionItemOptions.Builder()
      .subscriptionId("testString")
      .itemId("testString")
      .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateSubscriptionItem() with a valid options model and verify the result
    Response<ErrorModelResource> response = dphService.updateSubscriptionItem(updateSubscriptionItemOptionsModel).execute();
    assertNotNull(response);
    ErrorModelResource responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateSubscriptionItemPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateSubscriptionItem operation with and without retries enabled
  @Test
  public void testUpdateSubscriptionItemWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateSubscriptionItemWOptions();

    dphService.disableRetries();
    testUpdateSubscriptionItemWOptions();
  }

  // Test the updateSubscriptionItem operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateSubscriptionItemNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateSubscriptionItem(null).execute();
  }

  // Test the getRevokeAccessProcessState operation with a valid options model parameter
  @Test
  public void testGetRevokeAccessProcessStateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"results\": [{\"metadata\": {\"anyKey\": \"anyValue\"}, \"entity\": {\"anyKey\": \"anyValue\"}}], \"total_count\": 42, \"next\": {\"query\": \"ibm_data_product_revoke_access.state:(SCHEDULED OR FAILED)\", \"limit\": 1, \"bookmark\": \"MQ==\", \"include\": \"entity\", \"skip\": 0}}";
    String getRevokeAccessProcessStatePath = "/data_product_exchange/v1/data_product_revoke_access/job_runs";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetRevokeAccessProcessStateOptions model
    GetRevokeAccessProcessStateOptions getRevokeAccessProcessStateOptionsModel = new GetRevokeAccessProcessStateOptions.Builder()
      .releaseId("testString")
      .limit(Long.valueOf("200"))
      .start("testString")
      .build();

    // Invoke getRevokeAccessProcessState() with a valid options model and verify the result
    Response<RevokeAccessStateResponse> response = dphService.getRevokeAccessProcessState(getRevokeAccessProcessStateOptionsModel).execute();
    assertNotNull(response);
    RevokeAccessStateResponse responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getRevokeAccessProcessStatePath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("release_id"), "testString");
    assertEquals(Long.valueOf(query.get("limit")), Long.valueOf("200"));
    assertEquals(query.get("start"), "testString");
  }

  // Test the getRevokeAccessProcessState operation with and without retries enabled
  @Test
  public void testGetRevokeAccessProcessStateWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetRevokeAccessProcessStateWOptions();

    dphService.disableRetries();
    testGetRevokeAccessProcessStateWOptions();
  }

  // Test the getRevokeAccessProcessState operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetRevokeAccessProcessStateNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getRevokeAccessProcessState(null).execute();
  }

  // Test the listDeliveryMethods operation with a valid options model parameter
  @Test
  public void testListDeliveryMethodsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"limit\": 200, \"first\": {\"href\": \"https://api.example.com/collection\"}, \"next\": {\"href\": \"https://api.example.com/collection?start=eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\", \"start\": \"eyJvZmZzZXQiOjAsImRvbmUiOnRydWV9\"}, \"total_results\": 200, \"delivery_methods\": [{\"name\": \"New delivery method\", \"resource_key\": \"data_product_hub/delivery_method/new-delivery-method\", \"description\": \"Created new delivery method\", \"status\": \"enabled\", \"supported_asset_types\": [\"supportedAssetTypes\"], \"supported_auth_methods\": [\"supportedAuthMethods\"], \"supported_auth_methods_cpd\": [\"supportedAuthMethodsCpd\"], \"supported_data_sources\": [\"supportedDataSources\"], \"supports_redelivery\": false, \"is_restricted\": false, \"supports_retry_on_failure\": false, \"supports_revoke_access\": false, \"supports_column_selection\": true, \"supports_add_to_project\": false, \"producer_input\": [{\"anyKey\": \"anyValue\"}], \"consumer_input\": [{\"anyKey\": \"anyValue\"}], \"output_format\": [{\"anyKey\": \"anyValue\"}], \"auto_mark_delivered\": false, \"delivery_uses_functional_credentials\": false, \"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"type\": \"ibm_data_product_delivery_method\", \"delivery_mode\": \"external\", \"delivery_type\": \"custom\", \"origin_country\": \"US\", \"creator_id\": \"IBMid-1234567890\", \"catalog_id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"asset_state\": \"available\", \"version\": \"1.0.0\", \"rov\": {\"anyKey\": \"anyValue\"}, \"localized_name\": {\"anyKey\": \"anyValue\"}, \"localized_description\": {\"anyKey\": \"anyValue\"}, \"delivery_method_config\": {\"delivery_methods\": [{\"name\": \"Snowflake-DirectAccess\", \"enabled\": true, \"resource_key\": \"data_product_hub_delivery_method_snowflake-direct-access\"}], \"persist_consumer_connection\": false}}]}";
    String listDeliveryMethodsPath = "/data_product_exchange/v1/delivery_method";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListDeliveryMethodsOptions model
    ListDeliveryMethodsOptions listDeliveryMethodsOptionsModel = new ListDeliveryMethodsOptions.Builder()
      .catalogId("testString")
      .build();

    // Invoke listDeliveryMethods() with a valid options model and verify the result
    Response<DeliveryMethodResCollection> response = dphService.listDeliveryMethods(listDeliveryMethodsOptionsModel).execute();
    assertNotNull(response);
    DeliveryMethodResCollection responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listDeliveryMethodsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("catalog_id"), "testString");
  }

  // Test the listDeliveryMethods operation with and without retries enabled
  @Test
  public void testListDeliveryMethodsWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testListDeliveryMethodsWOptions();

    dphService.disableRetries();
    testListDeliveryMethodsWOptions();
  }

  // Test the listDeliveryMethods operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testListDeliveryMethodsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.listDeliveryMethods(null).execute();
  }

  // Test the createDeliveryMethod operation with a valid options model parameter
  @Test
  public void testCreateDeliveryMethodWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"New delivery method\", \"resource_key\": \"data_product_hub/delivery_method/new-delivery-method\", \"description\": \"Created new delivery method\", \"status\": \"enabled\", \"supported_asset_types\": [\"supportedAssetTypes\"], \"supported_auth_methods\": [\"supportedAuthMethods\"], \"supported_auth_methods_cpd\": [\"supportedAuthMethodsCpd\"], \"supported_data_sources\": [\"supportedDataSources\"], \"supports_redelivery\": false, \"is_restricted\": false, \"supports_retry_on_failure\": false, \"supports_revoke_access\": false, \"supports_column_selection\": true, \"supports_add_to_project\": false, \"producer_input\": [{\"anyKey\": \"anyValue\"}], \"consumer_input\": [{\"anyKey\": \"anyValue\"}], \"output_format\": [{\"anyKey\": \"anyValue\"}], \"auto_mark_delivered\": false, \"delivery_uses_functional_credentials\": false, \"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"type\": \"ibm_data_product_delivery_method\", \"delivery_mode\": \"external\", \"delivery_type\": \"custom\", \"origin_country\": \"US\", \"creator_id\": \"IBMid-1234567890\", \"catalog_id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"asset_state\": \"available\", \"version\": \"1.0.0\", \"rov\": {\"anyKey\": \"anyValue\"}, \"localized_name\": {\"anyKey\": \"anyValue\"}, \"localized_description\": {\"anyKey\": \"anyValue\"}, \"delivery_method_config\": {\"delivery_methods\": [{\"name\": \"Snowflake-DirectAccess\", \"enabled\": true, \"resource_key\": \"data_product_hub_delivery_method_snowflake-direct-access\"}], \"persist_consumer_connection\": false}}";
    String createDeliveryMethodPath = "/data_product_exchange/v1/delivery_method";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(201)
      .setBody(mockResponseBody));

    // Construct an instance of the ContainerReference model
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();

    // Construct an instance of the CreateDeliveryMethodOptions model
    CreateDeliveryMethodOptions createDeliveryMethodOptionsModel = new CreateDeliveryMethodOptions.Builder()
      .catalogId("testString")
      .name("New delivery method")
      .resourceKey("new-delivery-method")
      .description("Description of the new delivery method")
      .status("true")
      .container(containerReferenceModel)
      .supportedAssetTypes(java.util.Arrays.asList("data_asset"))
      .supportedAuthMethods(java.util.Arrays.asList("testString"))
      .supportedAuthMethodsCpd(java.util.Arrays.asList("testString"))
      .supportedDataSources(java.util.Arrays.asList("DATA_SOURCE_ID_1", "DATA_SOURCE_ID_2"))
      .supportsRedelivery(false)
      .isRestricted(true)
      .supportsRetryOnFailure(true)
      .supportsRevokeAccess(true)
      .supportsColumnSelection(true)
      .supportsAddToProject(false)
      .producerInput(java.util.Arrays.asList(java.util.Collections.singletonMap("anyKey", "anyValue")))
      .consumerInput(java.util.Arrays.asList(java.util.Collections.singletonMap("anyKey", "anyValue")))
      .outputFormat(java.util.Arrays.asList(java.util.Collections.singletonMap("anyKey", "anyValue")))
      .autoMarkDelivered(true)
      .deliveryUsesFunctionalCredentials(true)
      .dataSourceProperties(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .deliveryOutput(java.util.Collections.singletonMap("anyKey", "anyValue"))
      .build();

    // Invoke createDeliveryMethod() with a valid options model and verify the result
    Response<DeliveryMethodRes> response = dphService.createDeliveryMethod(createDeliveryMethodOptionsModel).execute();
    assertNotNull(response);
    DeliveryMethodRes responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createDeliveryMethodPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("catalog_id"), "testString");
  }

  // Test the createDeliveryMethod operation with and without retries enabled
  @Test
  public void testCreateDeliveryMethodWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testCreateDeliveryMethodWOptions();

    dphService.disableRetries();
    testCreateDeliveryMethodWOptions();
  }

  // Test the createDeliveryMethod operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDeliveryMethodNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.createDeliveryMethod(null).execute();
  }

  // Test the getDeliveryMethod operation with a valid options model parameter
  @Test
  public void testGetDeliveryMethodWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"New delivery method\", \"resource_key\": \"data_product_hub/delivery_method/new-delivery-method\", \"description\": \"Created new delivery method\", \"status\": \"enabled\", \"supported_asset_types\": [\"supportedAssetTypes\"], \"supported_auth_methods\": [\"supportedAuthMethods\"], \"supported_auth_methods_cpd\": [\"supportedAuthMethodsCpd\"], \"supported_data_sources\": [\"supportedDataSources\"], \"supports_redelivery\": false, \"is_restricted\": false, \"supports_retry_on_failure\": false, \"supports_revoke_access\": false, \"supports_column_selection\": true, \"supports_add_to_project\": false, \"producer_input\": [{\"anyKey\": \"anyValue\"}], \"consumer_input\": [{\"anyKey\": \"anyValue\"}], \"output_format\": [{\"anyKey\": \"anyValue\"}], \"auto_mark_delivered\": false, \"delivery_uses_functional_credentials\": false, \"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"type\": \"ibm_data_product_delivery_method\", \"delivery_mode\": \"external\", \"delivery_type\": \"custom\", \"origin_country\": \"US\", \"creator_id\": \"IBMid-1234567890\", \"catalog_id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"asset_state\": \"available\", \"version\": \"1.0.0\", \"rov\": {\"anyKey\": \"anyValue\"}, \"localized_name\": {\"anyKey\": \"anyValue\"}, \"localized_description\": {\"anyKey\": \"anyValue\"}, \"delivery_method_config\": {\"delivery_methods\": [{\"name\": \"Snowflake-DirectAccess\", \"enabled\": true, \"resource_key\": \"data_product_hub_delivery_method_snowflake-direct-access\"}], \"persist_consumer_connection\": false}}";
    String getDeliveryMethodPath = "/data_product_exchange/v1/delivery_method/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetDeliveryMethodOptions model
    GetDeliveryMethodOptions getDeliveryMethodOptionsModel = new GetDeliveryMethodOptions.Builder()
      .catalogId("testString")
      .deliveryMethodId("testString")
      .build();

    // Invoke getDeliveryMethod() with a valid options model and verify the result
    Response<DeliveryMethodRes> response = dphService.getDeliveryMethod(getDeliveryMethodOptionsModel).execute();
    assertNotNull(response);
    DeliveryMethodRes responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getDeliveryMethodPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("catalog_id"), "testString");
  }

  // Test the getDeliveryMethod operation with and without retries enabled
  @Test
  public void testGetDeliveryMethodWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testGetDeliveryMethodWOptions();

    dphService.disableRetries();
    testGetDeliveryMethodWOptions();
  }

  // Test the getDeliveryMethod operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDeliveryMethodNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.getDeliveryMethod(null).execute();
  }

  // Test the deleteDeliveryMethod operation with a valid options model parameter
  @Test
  public void testDeleteDeliveryMethodWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "";
    String deleteDeliveryMethodPath = "/data_product_exchange/v1/delivery_method/testString";
    server.enqueue(new MockResponse()
      .setResponseCode(204)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteDeliveryMethodOptions model
    DeleteDeliveryMethodOptions deleteDeliveryMethodOptionsModel = new DeleteDeliveryMethodOptions.Builder()
      .catalogId("testString")
      .deliveryMethodId("testString")
      .build();

    // Invoke deleteDeliveryMethod() with a valid options model and verify the result
    Response<Void> response = dphService.deleteDeliveryMethod(deleteDeliveryMethodOptionsModel).execute();
    assertNotNull(response);
    Void responseObj = response.getResult();
    assertNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteDeliveryMethodPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("catalog_id"), "testString");
  }

  // Test the deleteDeliveryMethod operation with and without retries enabled
  @Test
  public void testDeleteDeliveryMethodWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testDeleteDeliveryMethodWOptions();

    dphService.disableRetries();
    testDeleteDeliveryMethodWOptions();
  }

  // Test the deleteDeliveryMethod operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteDeliveryMethodNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.deleteDeliveryMethod(null).execute();
  }

  // Test the updateDeliveryMethod operation with a valid options model parameter
  @Test
  public void testUpdateDeliveryMethodWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"name\": \"New delivery method\", \"resource_key\": \"data_product_hub/delivery_method/new-delivery-method\", \"description\": \"Created new delivery method\", \"status\": \"enabled\", \"supported_asset_types\": [\"supportedAssetTypes\"], \"supported_auth_methods\": [\"supportedAuthMethods\"], \"supported_auth_methods_cpd\": [\"supportedAuthMethodsCpd\"], \"supported_data_sources\": [\"supportedDataSources\"], \"supports_redelivery\": false, \"is_restricted\": false, \"supports_retry_on_failure\": false, \"supports_revoke_access\": false, \"supports_column_selection\": true, \"supports_add_to_project\": false, \"producer_input\": [{\"anyKey\": \"anyValue\"}], \"consumer_input\": [{\"anyKey\": \"anyValue\"}], \"output_format\": [{\"anyKey\": \"anyValue\"}], \"auto_mark_delivered\": false, \"delivery_uses_functional_credentials\": false, \"id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"type\": \"ibm_data_product_delivery_method\", \"delivery_mode\": \"external\", \"delivery_type\": \"custom\", \"origin_country\": \"US\", \"creator_id\": \"IBMid-1234567890\", \"catalog_id\": \"09cf5fcc-cb9d-4995-a8e4-16517b25229f\", \"asset_state\": \"available\", \"version\": \"1.0.0\", \"rov\": {\"anyKey\": \"anyValue\"}, \"localized_name\": {\"anyKey\": \"anyValue\"}, \"localized_description\": {\"anyKey\": \"anyValue\"}, \"delivery_method_config\": {\"delivery_methods\": [{\"name\": \"Snowflake-DirectAccess\", \"enabled\": true, \"resource_key\": \"data_product_hub_delivery_method_snowflake-direct-access\"}], \"persist_consumer_connection\": false}}";
    String updateDeliveryMethodPath = "/data_product_exchange/v1/delivery_method/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the JsonPatchOperation model
    JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
      .op("add")
      .path("testString")
      .from("testString")
      .value("testString")
      .build();

    // Construct an instance of the UpdateDeliveryMethodOptions model
    UpdateDeliveryMethodOptions updateDeliveryMethodOptionsModel = new UpdateDeliveryMethodOptions.Builder()
      .catalogId("testString")
      .deliveryMethodId("testString")
      .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
      .build();

    // Invoke updateDeliveryMethod() with a valid options model and verify the result
    Response<DeliveryMethodRes> response = dphService.updateDeliveryMethod(updateDeliveryMethodOptionsModel).execute();
    assertNotNull(response);
    DeliveryMethodRes responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateDeliveryMethodPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(query.get("catalog_id"), "testString");
  }

  // Test the updateDeliveryMethod operation with and without retries enabled
  @Test
  public void testUpdateDeliveryMethodWRetries() throws Throwable {
    dphService.enableRetries(4, 30);
    testUpdateDeliveryMethodWOptions();

    dphService.disableRetries();
    testUpdateDeliveryMethodWOptions();
  }

  // Test the updateDeliveryMethod operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateDeliveryMethodNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    dphService.updateDeliveryMethod(null).execute();
  }

  // Perform setup needed before each test method
  @BeforeMethod
  public void beforeEachTest() {
    // Start the mock server.
    try {
      server = new MockWebServer();
      server.start();
    } catch (IOException err) {
      fail("Failed to instantiate mock web server");
    }

    // Construct an instance of the service
    constructClientService();
  }

  // Perform tear down after each test method
  @AfterMethod
  public void afterEachTest() throws IOException {
    server.shutdown();
    dphService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";

    dphService = Dph.newInstance(serviceName);
    String url = server.url("/").toString();
    dphService.setServiceUrl(url);
  }
}