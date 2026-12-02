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
import com.ibm.cloud.dph_services.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.CredentialUtils;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Integration test class for the Dph service.
 */
public class DphIT extends SdkIntegrationTestBase {
  public Dph service = null;
  public static Map<String, String> config = null;
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  // Variables to hold link values
  String completeADraftByContractTermsIdLink = null;
  String completeADraftByDraftIdLink = null;
  String completeContractTermsDocumentByDocumentIdLink = null;
  String completeDraftContractTermsByDataProductIdLink = null;
  String createAContractTermsDocByContractTermsIdLink = null;
  String createAContractTermsDocByDraftIdLink = null;
  String createDataProductByCatalogIdLink = null;
  String createDraftByContainerIdLink = null;
  String createNewDraftByDataProductIdLink = null;
  String deleteAContractDocumentByDraftIdLink = null;
  String deleteADraftByContractTermsIdLink = null;
  String deleteADraftByDraftIdLink = null;
  String deleteContractDocumentByDataProductIdLink = null;
  String deleteContractTermsDocumentByDocumentIdLink = null;
  String deleteDraftOfDataProductByDataProductIdLink = null;
  String deleteWorkflowDefinitionByIdLink = null;
  String getADraftByContractTermsIdLink = null;
  String getADraftContractDocumentByDraftIdLink = null;
  String getADraftOfDataProductByDataProductIdLink = null;
  String getAReleaseByReleaseIdLink = null;
  String getAReleaseContractTermsByContractTermsIdLink = null;
  String getAReleaseContractTermsByReleaseIdLink = null;
  String getAReleaseOfDataProductByDataProductIdLink = null;
  String getContractDocumentByDataProductIdLink = null;
  String getContractTermsDocumentByIdDocumentIdLink = null;
  String getDataProductByDataProductIdLink = null;
  String getDraftByDraftIdLink = null;
  String getListOfDataProductDraftsByDataProductIdLink = null;
  String getListOfReleasesOfDataProductByDataProductIdLink = null;
  String getReleaseContractDocumentByDataProductIdLink = null;
  String getReleaseContractDocumentByDocumentIdLink = null;
  String getStatusByCatalogIdLink = null;
  String getWorkflowDefinitionByWorkflowDefinitionIdLink = null;
  String publishADraftByDraftIdLink = null;
  String publishADraftOfDataProductByDataProductIdLink = null;
  String retireAReleaseContractTermsByReleaseIdLink = null;
  String retireAReleasesOfDataProductByDataProductIdLink = null;
  String updateADraftByContractTermsIdLink = null;
  String updateADraftByDraftIdLink = null;
  String updateAReleaseByReleaseIdLink = null;
  String updateContractDocumentByDataProductIdLink = null;
  String updateContractDocumentByDraftIdLink = null;
  String updateContractTermsDocumentByDocumentIdLink = null;
  String updateDraftOfDataProductByDataProductIdLink = null;
  String updateReleaseOfDataProductByDataProductIdLink = null;
  String updateWorkflowDefinitionByIdLink = null;
  String uploadContractTermsDocByDataProductIdLink = null;
  String dataAssetIdLink = null;
  String firstDraftIdLink = null;
  String firstReleaseIdLink = null;
  String attachmentIdLink = null;
  String dataContractIdLink = null;
  String testRunIdLink = null;
  String domainIdLink = null;
  String subdomainIdLink = null;
  String bucketNameLink = null;
  String subscriptionIdLink = null;
  String deliveryMethodIdLink = null;

  /**
   * This method provides our config filename to the base class.
   */

  public String getConfigFilename() {
    return "../../dph_v1.env";
  }

  @BeforeClass
  public void constructService() {
    // Ask super if we should skip the tests.
    if (skipTests()) {
      return;
    }

    service = Dph.newInstance();
    assertNotNull(service);
    assertNotNull(service.getServiceUrl());

    // Load up our test-specific config properties.
    config = CredentialUtils.getServiceProperties(Dph.DEFAULT_SERVICE_NAME);
    assertNotNull(config);
    assertFalse(config.isEmpty());
    assertEquals(service.getServiceUrl(), config.get("URL"));

    service.enableRetries(4, 30);

    System.out.println("Setup complete.");
  }

  /**
   * Finds a part (public asset + delivery methods) on an already published release in the catalog,
   * so a draft can be published without hardcoding asset or delivery method ids.
   */
  private DataProductPart findPublishedPart() throws Exception {
    DataProductReleaseCollection releases = service.listDataProductReleases(
        new ListDataProductReleasesOptions.Builder()
          .dataProductId("-")
          .assetContainerId(getStatusByCatalogIdLink)
          .limit(Long.valueOf("50"))
          .build())
      .execute().getResult();
    for (DataProductReleaseSummary summary : releases.getReleases()) {
      DataProductRelease release = service.getDataProductRelease(
          new GetDataProductReleaseOptions.Builder()
            .dataProductId(summary.getDataProduct().getId())
            .releaseId(summary.getId())
            .build())
        .execute().getResult();
      if (release.getPartsOut() != null && !release.getPartsOut().isEmpty()) {
        return release.getPartsOut().get(0);
      }
    }
    fail("No published data product with parts found in the catalog to reuse.");
    return null;
  }

  @Test
  public void testInitialize() throws Exception {
    try {
      ContainerReference containerReferenceModel = new ContainerReference.Builder()
        .id("34a01ae5-9b01-47c5-9e63-6d906c50c374")
        .type("catalog")
        .build();

      InitializeOptions initializeOptions = new InitializeOptions.Builder()
        .container(containerReferenceModel)
        .include(java.util.Arrays.asList("delivery_methods", "domains_multi_industry", "data_product_samples", "workflows", "project", "catalog_configurations"))
        .build();

      // Invoke operation
      Response<InitializeResource> response = service.initialize(initializeOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 202);

      InitializeResource initializeResourceResult = response.getResult();
      assertNotNull(initializeResourceResult);

      createDraftByContainerIdLink = initializeResourceResult.getContainer().id();
      createDataProductByCatalogIdLink = initializeResourceResult.getContainer().id();
      getStatusByCatalogIdLink = initializeResourceResult.getContainer().id();
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testInitialize" })
  public void testCreateDataProduct() throws Exception {
    try {
      ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
        .id("34a01ae5-9b01-47c5-9e63-6d906c50c374")
        .build();

      AssetPrototype assetPrototypeModel = new AssetPrototype.Builder()
        .container(containerIdentityModel)
        .build();

      // Use an existing domain from the catalog (created by initialize) instead of a hardcoded id.
      DataProductDomain existingDomain = service.listDataProductDomains(
          new ListDataProductDomainsOptions.Builder().containerId(getStatusByCatalogIdLink).build())
        .execute().getResult().getDomains().get(0);

      Domain domainModel = new Domain.Builder()
        .id(existingDomain.id())
        .name(existingDomain.name())
        .build();

      DataProductDraftPrototype dataProductDraftPrototypeModel = new DataProductDraftPrototype.Builder()
        .state("draft")
        .name("Integration Test Data Product " + System.currentTimeMillis())
        .asset(assetPrototypeModel)
        .domain(domainModel)
        .build();

      CreateDataProductOptions createDataProductOptions = new CreateDataProductOptions.Builder()
        .drafts(java.util.Arrays.asList(dataProductDraftPrototypeModel))
        .build();

      // Invoke operation
      Response<DataProduct> response = service.createDataProduct(createDataProductOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      DataProduct dataProductResult = response.getResult();
      assertNotNull(dataProductResult);

      createNewDraftByDataProductIdLink = dataProductResult.getId();
      getContractDocumentByDataProductIdLink = dataProductResult.getId();
      retireAReleasesOfDataProductByDataProductIdLink = dataProductResult.getId();
      getDataProductByDataProductIdLink = dataProductResult.getId();
      updateDraftOfDataProductByDataProductIdLink = dataProductResult.getId();
      updateContractDocumentByDataProductIdLink = dataProductResult.getId();
      deleteDraftOfDataProductByDataProductIdLink = dataProductResult.getId();
      getAReleaseOfDataProductByDataProductIdLink = dataProductResult.getId();
      completeDraftContractTermsByDataProductIdLink = dataProductResult.getId();
      deleteContractDocumentByDataProductIdLink = dataProductResult.getId();
      getListOfDataProductDraftsByDataProductIdLink = dataProductResult.getId();
      getADraftOfDataProductByDataProductIdLink = dataProductResult.getId();
      getReleaseContractDocumentByDataProductIdLink = dataProductResult.getId();
      publishADraftOfDataProductByDataProductIdLink = dataProductResult.getId();
      getListOfReleasesOfDataProductByDataProductIdLink = dataProductResult.getId();
      updateReleaseOfDataProductByDataProductIdLink = dataProductResult.getId();
      uploadContractTermsDocByDataProductIdLink = dataProductResult.getId();
      dataAssetIdLink = dataProductResult.getDrafts().get(0).getAsset().id();
      firstDraftIdLink = dataProductResult.getDrafts().get(0).getId();
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDataProduct" })
  public void testCreateDataProductDraft() throws Exception {
    try {
      // A new draft can only be created once the data product has a published release,
      // and publishing requires a terms and conditions document on the first draft.
      DataProductDraft firstDraft = service.getDataProductDraft(
          new GetDataProductDraftOptions.Builder()
            .dataProductId(createNewDraftByDataProductIdLink)
            .draftId(firstDraftIdLink)
            .build())
        .execute().getResult();
      service.createDraftContractTermsDocument(
          new CreateDraftContractTermsDocumentOptions.Builder()
            .dataProductId(createNewDraftByDataProductIdLink)
            .draftId(firstDraftIdLink)
            .contractTermsId(firstDraft.getContractTerms().get(0).id())
            .type("terms_and_conditions")
            .name("Terms and conditions document")
            .url("https://www.example.com/terms")
            .build())
        .execute();
      service.updateDataProductDraft(
          new UpdateDataProductDraftOptions.Builder()
            .dataProductId(createNewDraftByDataProductIdLink)
            .draftId(firstDraftIdLink)
            .jsonPatchInstructions(java.util.Arrays.asList(
              new JsonPatchOperation.Builder()
                .op("add")
                .path("/parts_out")
                .value(java.util.Arrays.asList(findPublishedPart()))
                .build()))
            .build())
        .execute();

      DataProductRelease firstRelease = service.publishDataProductDraft(
          new PublishDataProductDraftOptions.Builder()
            .dataProductId(createNewDraftByDataProductIdLink)
            .draftId(firstDraftIdLink)
            .build())
        .execute().getResult();
      firstReleaseIdLink = firstRelease.getId();

      ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
        .id("34a01ae5-9b01-47c5-9e63-6d906c50c374")
        .build();

      AssetPrototype assetPrototypeModel = new AssetPrototype.Builder()
        .container(containerIdentityModel)
        .build();

      DataProductDraftVersionRelease dataProductDraftVersionReleaseModel = new DataProductDraftVersionRelease.Builder()
        .id(firstReleaseIdLink)
        .build();

      DataProductIdentity dataProductIdentityModel = new DataProductIdentity.Builder()
        .id(createNewDraftByDataProductIdLink)
        .release(dataProductDraftVersionReleaseModel)
        .build();

      CreateDataProductDraftOptions createDataProductDraftOptions = new CreateDataProductDraftOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .state("draft")
        .asset(assetPrototypeModel)
        .version("1.2.0")
        .dataProduct(dataProductIdentityModel)
        .name("Integration Test Data Product Draft")
        .build();

      // Invoke operation
      Response<DataProductDraft> response = service.createDataProductDraft(createDataProductDraftOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      DataProductDraft dataProductDraftResult = response.getResult();
      assertNotNull(dataProductDraftResult);

      getADraftContractDocumentByDraftIdLink = dataProductDraftResult.getId();
      updateADraftByContractTermsIdLink = dataProductDraftResult.getContractTerms().get(0).id();
      createAContractTermsDocByContractTermsIdLink = dataProductDraftResult.getContractTerms().get(0).id();
      updateContractDocumentByDraftIdLink = dataProductDraftResult.getId();
      getAReleaseContractTermsByContractTermsIdLink = dataProductDraftResult.getContractTerms().get(0).id();
      completeADraftByContractTermsIdLink = dataProductDraftResult.getContractTerms().get(0).id();
      getDraftByDraftIdLink = dataProductDraftResult.getId();
      dataContractIdLink = dataProductDraftResult.getContractTerms().get(0).dataContractId();
      publishADraftByDraftIdLink = dataProductDraftResult.getId();
      updateADraftByDraftIdLink = dataProductDraftResult.getId();
      createAContractTermsDocByDraftIdLink = dataProductDraftResult.getId();
      deleteAContractDocumentByDraftIdLink = dataProductDraftResult.getId();
      deleteADraftByContractTermsIdLink = dataProductDraftResult.getContractTerms().get(0).id();
      deleteADraftByDraftIdLink = dataProductDraftResult.getId();
      completeADraftByDraftIdLink = dataProductDraftResult.getId();
      getADraftByContractTermsIdLink = dataProductDraftResult.getContractTerms().get(0).id();
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDataProductDraft" })
  public void testCreateDraftContractTermsDocument() throws Exception {
    try {
      CreateDraftContractTermsDocumentOptions createDraftContractTermsDocumentOptions = new CreateDraftContractTermsDocumentOptions.Builder()
        .dataProductId(uploadContractTermsDocByDataProductIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .contractTermsId(createAContractTermsDocByContractTermsIdLink)
        .type("terms_and_conditions")
        .name("Terms and conditions document")
        .url("https://www.example.com/terms")
        .build();

      // Invoke operation
      Response<ContractTermsDocument> response = service.createDraftContractTermsDocument(createDraftContractTermsDocumentOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      ContractTermsDocument contractTermsDocumentResult = response.getResult();
      assertNotNull(contractTermsDocumentResult);

      getReleaseContractDocumentByDocumentIdLink = contractTermsDocumentResult.id();
      attachmentIdLink = contractTermsDocumentResult.attachment() != null ? contractTermsDocumentResult.attachment().id() : null;
      deleteContractTermsDocumentByDocumentIdLink = contractTermsDocumentResult.id();
      getContractTermsDocumentByIdDocumentIdLink = contractTermsDocumentResult.id();
      updateContractTermsDocumentByDocumentIdLink = contractTermsDocumentResult.id();
      completeContractTermsDocumentByDocumentIdLink = contractTermsDocumentResult.id();
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDraftContractTermsDocument" })
  public void testPublishDataProductDraft() throws Exception {
    try {
      // Only one version of a data product can be available, so retire the first release before publishing the new draft.
      service.retireDataProductRelease(
          new RetireDataProductReleaseOptions.Builder()
            .dataProductId(publishADraftOfDataProductByDataProductIdLink)
            .releaseId(firstReleaseIdLink)
            .revokeAccess(false)
            .build())
        .execute();

      PublishDataProductDraftOptions publishDataProductDraftOptions = new PublishDataProductDraftOptions.Builder()
        .dataProductId(publishADraftOfDataProductByDataProductIdLink)
        .draftId(publishADraftByDraftIdLink)
        .build();

      // Invoke operation
      Response<DataProductRelease> response = service.publishDataProductDraft(publishDataProductDraftOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductRelease dataProductReleaseResult = response.getResult();
      assertNotNull(dataProductReleaseResult);

      updateAReleaseByReleaseIdLink = dataProductReleaseResult.getId();
      getAReleaseContractTermsByReleaseIdLink = dataProductReleaseResult.getId();
      retireAReleaseContractTermsByReleaseIdLink = dataProductReleaseResult.getId();
      getAReleaseByReleaseIdLink = dataProductReleaseResult.getId();
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testPublishDataProductDraft" })
  public void testCreateWorkflowDefinition() throws Exception {
    try {
      // Reuse the configuration of an existing workflow definition. Some configurations are inactive,
      // so try each distinct one until the service accepts it.
      java.util.Set<String> triedConfigurationIds = new java.util.HashSet<>();
      Response<WorkflowDefinition> response = null;
      ServiceResponseException lastError = null;
      for (WorkflowDefinition existing : service.listWorkflowDefinitions(new ListWorkflowDefinitionsOptions.Builder().build())
          .execute().getResult().getWorkflowDefinitions()) {
        String configurationId = existing.getWorkflowConfiguration().getId();
        if (!triedConfigurationIds.add(configurationId)) {
          continue;
        }
        try {
          response = service.createWorkflowDefinition(new CreateWorkflowDefinitionOptions.Builder()
              .name("Financial Approval Flow " + System.currentTimeMillis())
              .workflowConfiguration(new WorkflowDefinitionConfigurationIdentity.Builder().id(configurationId).build())
              .description("The description of this custom workflow")
              .build())
            .execute();
          break;
        } catch (ServiceResponseException e) {
          lastError = e;
        }
      }
      if (response == null) {
        throw lastError;
      }

      // Invoke operation
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      WorkflowDefinition workflowDefinitionResult = response.getResult();
      assertNotNull(workflowDefinitionResult);

      getWorkflowDefinitionByWorkflowDefinitionIdLink = workflowDefinitionResult.getId();
      updateWorkflowDefinitionByIdLink = workflowDefinitionResult.getId();
      deleteWorkflowDefinitionByIdLink = workflowDefinitionResult.getId();
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateWorkflowDefinition" })
  public void testGetInitializeStatus() throws Exception {
    try {
      GetInitializeStatusOptions getInitializeStatusOptions = new GetInitializeStatusOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .build();

      // Invoke operation
      Response<InitializeResource> response = service.getInitializeStatus(getInitializeStatusOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      InitializeResource initializeResourceResult = response.getResult();
      assertNotNull(initializeResourceResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetInitializeStatus" })
  public void testGetServiceIdCredentials() throws Exception {
    try {
      GetServiceIdCredentialsOptions getServiceIdCredentialsOptions = new GetServiceIdCredentialsOptions();

      // Invoke operation
      Response<ServiceIdCredentials> response = service.getServiceIdCredentials(getServiceIdCredentialsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ServiceIdCredentials serviceIdCredentialsResult = response.getResult();
      assertNotNull(serviceIdCredentialsResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetServiceIdCredentials" })
  public void testGetDeliveryConfiguration() throws Exception {
    try {
      GetDeliveryConfigurationOptions getDeliveryConfigurationOptions = new GetDeliveryConfigurationOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .build();

      // Invoke operation
      Response<DeliveryMethodConfig> response = service.getDeliveryConfiguration(getDeliveryConfigurationOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DeliveryMethodConfig deliveryMethodConfigResult = response.getResult();
      assertNotNull(deliveryMethodConfigResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDeliveryConfiguration" })
  public void testUpdateDeliveryConfiguration() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("add")
        .path("testString")
        .from("testString")
        .value("testString")
        .build();

      UpdateDeliveryConfigurationOptions updateDeliveryConfigurationOptions = new UpdateDeliveryConfigurationOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<DeliveryMethodConfig> response = service.updateDeliveryConfiguration(updateDeliveryConfigurationOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DeliveryMethodConfig deliveryMethodConfigResult = response.getResult();
      assertNotNull(deliveryMethodConfigResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDeliveryConfiguration" })
  public void testManageApiKeys() throws Exception {
    try {
      ManageApiKeysOptions manageApiKeysOptions = new ManageApiKeysOptions();

      // Invoke operation
      Response<Void> response = service.manageApiKeys(manageApiKeysOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testManageApiKeys" })
  public void testCreateDataAssetVisualization() throws Exception {
    try {
      Visualization visualizationModel = new Visualization.Builder()
        .id("testString")
        .name("testString")
        .build();

      ContainerReference containerReferenceModel = new ContainerReference.Builder()
        .id(getStatusByCatalogIdLink)
        .type("catalog")
        .build();

      AssetReference assetReferenceModel = new AssetReference.Builder()
        .id(dataAssetIdLink)
        .name("testString")
        .container(containerReferenceModel)
        .build();

      ErrorMessage errorMessageModel = new ErrorMessage.Builder()
        .code("testString")
        .message("testString")
        .build();

      DataAssetRelationship dataAssetRelationshipModel = new DataAssetRelationship.Builder()
        .visualization(visualizationModel)
        .asset(assetReferenceModel)
        .relatedAsset(assetReferenceModel)
        .error(errorMessageModel)
        .build();

      CreateDataAssetVisualizationOptions createDataAssetVisualizationOptions = new CreateDataAssetVisualizationOptions.Builder()
        .assets(java.util.Arrays.asList(dataAssetRelationshipModel))
        .build();

      // Invoke operation
      Response<DataAssetVisualizationRes> response = service.createDataAssetVisualization(createDataAssetVisualizationOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      DataAssetVisualizationRes dataAssetVisualizationResResult = response.getResult();
      assertNotNull(dataAssetVisualizationResResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDataAssetVisualization" })
  public void testReinitiateDataAssetVisualization() throws Exception {
    try {
      Visualization visualizationModel = new Visualization.Builder()
        .id("testString")
        .name("testString")
        .build();

      ContainerReference containerReferenceModel = new ContainerReference.Builder()
        .id(getStatusByCatalogIdLink)
        .type("catalog")
        .build();

      AssetReference assetReferenceModel = new AssetReference.Builder()
        .id(dataAssetIdLink)
        .name("testString")
        .container(containerReferenceModel)
        .build();

      ErrorMessage errorMessageModel = new ErrorMessage.Builder()
        .code("testString")
        .message("testString")
        .build();

      DataAssetRelationship dataAssetRelationshipModel = new DataAssetRelationship.Builder()
        .visualization(visualizationModel)
        .asset(assetReferenceModel)
        .relatedAsset(assetReferenceModel)
        .error(errorMessageModel)
        .build();

      ReinitiateDataAssetVisualizationOptions reinitiateDataAssetVisualizationOptions = new ReinitiateDataAssetVisualizationOptions.Builder()
        .assets(java.util.Arrays.asList(dataAssetRelationshipModel))
        .build();

      // Invoke operation
      Response<DataAssetVisualizationRes> response = service.reinitiateDataAssetVisualization(reinitiateDataAssetVisualizationOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataAssetVisualizationRes dataAssetVisualizationResResult = response.getResult();
      assertNotNull(dataAssetVisualizationResResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testReinitiateDataAssetVisualization" })
  public void testListDataProducts() throws Exception {
    try {
      ListDataProductsOptions listDataProductsOptions = new ListDataProductsOptions.Builder()
        .limit(Long.valueOf("10"))
        .build();

      // Invoke operation
      Response<DataProductCollection> response = service.listDataProducts(listDataProductsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductCollection dataProductCollectionResult = response.getResult();
      assertNotNull(dataProductCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProducts" })
  public void testListDataProductsWithPager() throws Exception {
    try {
      ListDataProductsOptions options = new ListDataProductsOptions.Builder()
        .limit(Long.valueOf("10"))
        .build();

      // Test getNext().
      List<DataProductSummary> allResults = new ArrayList<>();
      DataProductsPager pager = new DataProductsPager(service, options);
      while (pager.hasNext()) {
        List<DataProductSummary> nextPage = pager.getNext();
        assertNotNull(nextPage);
        allResults.addAll(nextPage);
      }
      assertFalse(allResults.isEmpty());

      // Test getAll();
      pager = new DataProductsPager(service, options);
      List<DataProductSummary> allItems = pager.getAll();
      assertNotNull(allItems);
      assertFalse(allItems.isEmpty());

      assertEquals(allItems.size(), allResults.size());
      System.out.println(String.format("Retrieved a total of %d item(s) with pagination.", allResults.size()));
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProducts" })
  public void testGetDataProduct() throws Exception {
    try {
      GetDataProductOptions getDataProductOptions = new GetDataProductOptions.Builder()
        .dataProductId(getDataProductByDataProductIdLink)
        .build();

      // Invoke operation
      Response<DataProduct> response = service.getDataProduct(getDataProductOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProduct dataProductResult = response.getResult();
      assertNotNull(dataProductResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataProduct" })
  public void testCompleteDraftContractTermsDocument() throws Exception {
    try {
      CompleteDraftContractTermsDocumentOptions completeDraftContractTermsDocumentOptions = new CompleteDraftContractTermsDocumentOptions.Builder()
        .dataProductId(completeDraftContractTermsByDataProductIdLink)
        .draftId(completeADraftByDraftIdLink)
        .contractTermsId(completeADraftByContractTermsIdLink)
        .documentId(completeContractTermsDocumentByDocumentIdLink)
        .build();

      // Invoke operation
      Response<ContractTermsDocument> response = service.completeDraftContractTermsDocument(completeDraftContractTermsDocumentOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTermsDocument contractTermsDocumentResult = response.getResult();
      assertNotNull(contractTermsDocumentResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCompleteDraftContractTermsDocument" })
  public void testCompleteDraftUploadFile() throws Exception {
    try {
      CompleteDraftUploadFileOptions completeDraftUploadFileOptions = new CompleteDraftUploadFileOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .attachmentId(attachmentIdLink)
        .build();

      // Invoke operation
      Response<DataProductVersion> response = service.completeDraftUploadFile(completeDraftUploadFileOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductVersion dataProductVersionResult = response.getResult();
      assertNotNull(dataProductVersionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCompleteDraftUploadFile" })
  public void testListDataProductDrafts() throws Exception {
    try {
      ListDataProductDraftsOptions listDataProductDraftsOptions = new ListDataProductDraftsOptions.Builder()
        .dataProductId(getListOfDataProductDraftsByDataProductIdLink)
        .assetContainerId(getStatusByCatalogIdLink)
        .limit(Long.valueOf("10"))
        .page(Long.valueOf("1"))
        .build();

      // Invoke operation
      Response<DataProductDraftCollection> response = service.listDataProductDrafts(listDataProductDraftsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductDraftCollection dataProductDraftCollectionResult = response.getResult();
      assertNotNull(dataProductDraftCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProductDrafts" })
  public void testListDataProductDraftsWithPager() throws Exception {
    try {
      ListDataProductDraftsOptions options = new ListDataProductDraftsOptions.Builder()
        .dataProductId(getListOfDataProductDraftsByDataProductIdLink)
        .assetContainerId(getStatusByCatalogIdLink)
        .limit(Long.valueOf("10"))
        .page(Long.valueOf("1"))
        .build();

      // Test getNext().
      List<DataProductDraftSummary> allResults = new ArrayList<>();
      DataProductDraftsPager pager = new DataProductDraftsPager(service, options);
      while (pager.hasNext()) {
        List<DataProductDraftSummary> nextPage = pager.getNext();
        assertNotNull(nextPage);
        allResults.addAll(nextPage);
      }
      assertFalse(allResults.isEmpty());

      // Test getAll();
      pager = new DataProductDraftsPager(service, options);
      List<DataProductDraftSummary> allItems = pager.getAll();
      assertNotNull(allItems);
      assertFalse(allItems.isEmpty());

      assertEquals(allItems.size(), allResults.size());
      System.out.println(String.format("Retrieved a total of %d item(s) with pagination.", allResults.size()));
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProductDrafts" })
  public void testCreateDataContractTestRun() throws Exception {
    try {
      ServerMapping serverMappingModel = new ServerMapping.Builder()
        .serverName("Server name from contract")
        .connectionId("2b0bf220-079c-41ee-be56-0242ac120002")
        .build();

      CreateDataContractTestRunOptions createDataContractTestRunOptions = new CreateDataContractTestRunOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .projectId("f29c42eb-7100-4b7a-8257-c196dbcca1cd")
        .catalogId(getStatusByCatalogIdLink)
        .assetIds(java.util.Arrays.asList(dataAssetIdLink))
        .serverMapping(java.util.Arrays.asList(serverMappingModel))
        .contractYaml("version: 1.0")
        .dataContractId(dataContractIdLink)
        .contractTermsId(createAContractTermsDocByContractTermsIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .build();

      // Invoke operation
      Response<DataContractDQTestResult> response = service.createDataContractTestRun(createDataContractTestRunOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 202);

      DataContractDQTestResult dataContractDqTestResultResult = response.getResult();
      assertNotNull(dataContractDqTestResultResult);

      testRunIdLink = dataContractDqTestResultResult.id();

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDataContractTestRun" })
  public void testGetDataProductDraft() throws Exception {
    try {
      GetDataProductDraftOptions getDataProductDraftOptions = new GetDataProductDraftOptions.Builder()
        .dataProductId(getADraftOfDataProductByDataProductIdLink)
        .draftId(getDraftByDraftIdLink)
        .build();

      // Invoke operation
      Response<DataProductDraft> response = service.getDataProductDraft(getDataProductDraftOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductDraft dataProductDraftResult = response.getResult();
      assertNotNull(dataProductDraftResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataProductDraft" })
  public void testUpdateDataProductDraft() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/description")
        .value("Updated by integration test")
        .build();

      UpdateDataProductDraftOptions updateDataProductDraftOptions = new UpdateDataProductDraftOptions.Builder()
        .dataProductId(updateDraftOfDataProductByDataProductIdLink)
        .draftId(updateADraftByDraftIdLink)
        .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<DataProductDraft> response = service.updateDataProductDraft(updateDataProductDraftOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductDraft dataProductDraftResult = response.getResult();
      assertNotNull(dataProductDraftResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDataProductDraft" })
  public void testGetDraftContractTermsDocument() throws Exception {
    try {
      GetDraftContractTermsDocumentOptions getDraftContractTermsDocumentOptions = new GetDraftContractTermsDocumentOptions.Builder()
        .dataProductId(getContractDocumentByDataProductIdLink)
        .draftId(getADraftContractDocumentByDraftIdLink)
        .contractTermsId(getADraftByContractTermsIdLink)
        .documentId(getContractTermsDocumentByIdDocumentIdLink)
        .build();

      // Invoke operation
      Response<ContractTermsDocument> response = service.getDraftContractTermsDocument(getDraftContractTermsDocumentOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTermsDocument contractTermsDocumentResult = response.getResult();
      assertNotNull(contractTermsDocumentResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDraftContractTermsDocument" })
  public void testUpdateDraftContractTermsDocument() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/name")
        .value("Updated document name")
        .build();

      UpdateDraftContractTermsDocumentOptions updateDraftContractTermsDocumentOptions = new UpdateDraftContractTermsDocumentOptions.Builder()
        .dataProductId(updateContractDocumentByDataProductIdLink)
        .draftId(updateContractDocumentByDraftIdLink)
        .contractTermsId(updateADraftByContractTermsIdLink)
        .documentId(updateContractTermsDocumentByDocumentIdLink)
        .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<ContractTermsDocument> response = service.updateDraftContractTermsDocument(updateDraftContractTermsDocumentOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTermsDocument contractTermsDocumentResult = response.getResult();
      assertNotNull(contractTermsDocumentResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDraftContractTermsDocument" })
  public void testGetDataProductDraftContractTerms() throws Exception {
    try {
      GetDataProductDraftContractTermsOptions getDataProductDraftContractTermsOptions = new GetDataProductDraftContractTermsOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .contractTermsId(getADraftByContractTermsIdLink)
        .accept("application/json")
        .includeContractDocuments(true)
        .autopopulateServerInformation(false)
        .triggerDqMigration(false)
        .autopopulateSchemaInformation(true)
        .build();

      // Invoke operation
      Response<ContractTerms> response = service.getDataProductDraftContractTerms(getDataProductDraftContractTermsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTerms contractTermsResult = response.getResult();
      assertNotNull(contractTermsResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataProductDraftContractTerms" })
  public void testReplaceDataProductDraftContractTerms() throws Exception {
    try {
      Overview overviewModel = new Overview.Builder()
        .apiVersion("v3.1.0")
        .kind("DataContract")
        .status("proposed")
        .name("Sample Data Contract")
        .version("0.0.0")
        .build();

      ReplaceDataProductDraftContractTermsOptions replaceDataProductDraftContractTermsOptions = new ReplaceDataProductDraftContractTermsOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .contractTermsId(getADraftByContractTermsIdLink)
        .overview(overviewModel)
        .build();

      // Invoke operation
      Response<ContractTerms> response = service.replaceDataProductDraftContractTerms(replaceDataProductDraftContractTermsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTerms contractTermsResult = response.getResult();
      assertNotNull(contractTermsResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testReplaceDataProductDraftContractTerms" })
  public void testUpdateDataProductDraftContractTerms() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/overview/name")
        .value("Updated contract name")
        .build();

      UpdateDataProductDraftContractTermsOptions updateDataProductDraftContractTermsOptions = new UpdateDataProductDraftContractTermsOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .contractTermsId(getADraftByContractTermsIdLink)
        .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<ContractTerms> response = service.updateDataProductDraftContractTerms(updateDataProductDraftContractTermsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTerms contractTermsResult = response.getResult();
      assertNotNull(contractTermsResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDataProductDraftContractTerms" })
  public void testGetContractTermsInSpecifiedFormat() throws Exception {
    try {
      GetContractTermsInSpecifiedFormatOptions getContractTermsInSpecifiedFormatOptions = new GetContractTermsInSpecifiedFormatOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .draftId(createAContractTermsDocByDraftIdLink)
        .contractTermsId(getADraftByContractTermsIdLink)
        .format("odcs")
        .formatVersion("v3.1.0")
        .accept("application/odcs+yaml")
        .build();

      // Invoke operation
      Response<InputStream> response = service.getContractTermsInSpecifiedFormat(getContractTermsInSpecifiedFormatOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      try (InputStream inputStreamResult = response.getResult();) {
          assertNotNull(inputStreamResult);
      }

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetContractTermsInSpecifiedFormat" })
  public void testGetDataContractTestResults() throws Exception {
    try {
      GetDataContractTestResultsOptions getDataContractTestResultsOptions = new GetDataContractTestResultsOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .dataContractId(dataContractIdLink)
        .testRunId(testRunIdLink)
        .projectId("testString")
        .build();

      // Invoke operation
      Response<DataContractDQTestResult> response = service.getDataContractTestResults(getDataContractTestResultsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataContractDQTestResult dataContractDqTestResultResult = response.getResult();
      assertNotNull(dataContractDqTestResultResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataContractTestResults" })
  public void testGetDataProductRelease() throws Exception {
    try {
      GetDataProductReleaseOptions getDataProductReleaseOptions = new GetDataProductReleaseOptions.Builder()
        .dataProductId(getAReleaseOfDataProductByDataProductIdLink)
        .releaseId(getAReleaseByReleaseIdLink)
        .checkCallerApproval(false)
        .build();

      // Invoke operation
      Response<DataProductRelease> response = service.getDataProductRelease(getDataProductReleaseOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductRelease dataProductReleaseResult = response.getResult();
      assertNotNull(dataProductReleaseResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataProductRelease" })
  public void testUpdateDataProductRelease() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/description")
        .value("Updated by integration test")
        .build();

      UpdateDataProductReleaseOptions updateDataProductReleaseOptions = new UpdateDataProductReleaseOptions.Builder()
        .dataProductId(updateReleaseOfDataProductByDataProductIdLink)
        .releaseId(updateAReleaseByReleaseIdLink)
        .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<DataProductRelease> response = service.updateDataProductRelease(updateDataProductReleaseOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductRelease dataProductReleaseResult = response.getResult();
      assertNotNull(dataProductReleaseResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDataProductRelease" })
  public void testGetReleaseContractTermsDocument() throws Exception {
    try {
      GetReleaseContractTermsDocumentOptions getReleaseContractTermsDocumentOptions = new GetReleaseContractTermsDocumentOptions.Builder()
        .dataProductId(getReleaseContractDocumentByDataProductIdLink)
        .releaseId(getAReleaseContractTermsByReleaseIdLink)
        .contractTermsId(getAReleaseContractTermsByContractTermsIdLink)
        .documentId(getReleaseContractDocumentByDocumentIdLink)
        .build();

      // Invoke operation
      Response<ContractTermsDocument> response = service.getReleaseContractTermsDocument(getReleaseContractTermsDocumentOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ContractTermsDocument contractTermsDocumentResult = response.getResult();
      assertNotNull(contractTermsDocumentResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetReleaseContractTermsDocument" })
  public void testGetPublishedDataProductDraftContractTerms() throws Exception {
    try {
      GetPublishedDataProductDraftContractTermsOptions getPublishedDataProductDraftContractTermsOptions = new GetPublishedDataProductDraftContractTermsOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .releaseId(getAReleaseByReleaseIdLink)
        .contractTermsId(getAReleaseContractTermsByContractTermsIdLink)
        .accept("application/odcs+yaml")
        .includeContractDocuments(true)
        .build();

      // Invoke operation
      Response<InputStream> response = service.getPublishedDataProductDraftContractTerms(getPublishedDataProductDraftContractTermsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      try (InputStream inputStreamResult = response.getResult();) {
          assertNotNull(inputStreamResult);
      }

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetPublishedDataProductDraftContractTerms" })
  public void testListDataProductReleases() throws Exception {
    try {
      ListDataProductReleasesOptions listDataProductReleasesOptions = new ListDataProductReleasesOptions.Builder()
        .dataProductId(getListOfReleasesOfDataProductByDataProductIdLink)
        .assetContainerId(getStatusByCatalogIdLink)
        .state(java.util.Arrays.asList("available"))
        .limit(Long.valueOf("10"))
        .page(Long.valueOf("1"))
        .build();

      // Invoke operation
      Response<DataProductReleaseCollection> response = service.listDataProductReleases(listDataProductReleasesOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductReleaseCollection dataProductReleaseCollectionResult = response.getResult();
      assertNotNull(dataProductReleaseCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProductReleases" })
  public void testListDataProductReleasesWithPager() throws Exception {
    try {
      ListDataProductReleasesOptions options = new ListDataProductReleasesOptions.Builder()
        .dataProductId(getListOfReleasesOfDataProductByDataProductIdLink)
        .assetContainerId(getStatusByCatalogIdLink)
        .state(java.util.Arrays.asList("available"))
        .limit(Long.valueOf("10"))
        .page(Long.valueOf("1"))
        .build();

      // Test getNext().
      List<DataProductReleaseSummary> allResults = new ArrayList<>();
      DataProductReleasesPager pager = new DataProductReleasesPager(service, options);
      while (pager.hasNext()) {
        List<DataProductReleaseSummary> nextPage = pager.getNext();
        assertNotNull(nextPage);
        allResults.addAll(nextPage);
      }
      assertFalse(allResults.isEmpty());

      // Test getAll();
      pager = new DataProductReleasesPager(service, options);
      List<DataProductReleaseSummary> allItems = pager.getAll();
      assertNotNull(allItems);
      assertFalse(allItems.isEmpty());

      assertEquals(allItems.size(), allResults.size());
      System.out.println(String.format("Retrieved a total of %d item(s) with pagination.", allResults.size()));
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProductReleases" })
  public void testListRetiredDataProductReleasesLatest() throws Exception {
    try {
      ListRetiredDataProductReleasesLatestOptions listRetiredDataProductReleasesLatestOptions = new ListRetiredDataProductReleasesLatestOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .assetContainerId(getStatusByCatalogIdLink)
        .limit(Long.valueOf("10"))
        .page(Long.valueOf("1"))
        .build();

      // Invoke operation
      Response<DataProductReleaseCollection> response = service.listRetiredDataProductReleasesLatest(listRetiredDataProductReleasesLatestOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductReleaseCollection dataProductReleaseCollectionResult = response.getResult();
      assertNotNull(dataProductReleaseCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListRetiredDataProductReleasesLatest" })
  public void testListRetiredDataProductReleasesLatestWithPager() throws Exception {
    try {
      ListRetiredDataProductReleasesLatestOptions options = new ListRetiredDataProductReleasesLatestOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .assetContainerId(getStatusByCatalogIdLink)
        .limit(Long.valueOf("10"))
        .page(Long.valueOf("1"))
        .build();

      // Test getNext().
      List<DataProductReleaseSummary> allResults = new ArrayList<>();
      RetiredDataProductReleasesLatestPager pager = new RetiredDataProductReleasesLatestPager(service, options);
      while (pager.hasNext()) {
        List<DataProductReleaseSummary> nextPage = pager.getNext();
        assertNotNull(nextPage);
        allResults.addAll(nextPage);
      }
      assertFalse(allResults.isEmpty());

      // Test getAll();
      pager = new RetiredDataProductReleasesLatestPager(service, options);
      List<DataProductReleaseSummary> allItems = pager.getAll();
      assertNotNull(allItems);
      assertFalse(allItems.isEmpty());

      assertEquals(allItems.size(), allResults.size());
      System.out.println(String.format("Retrieved a total of %d item(s) with pagination.", allResults.size()));
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListRetiredDataProductReleasesLatest" })
  public void testRetireDataProductRelease() throws Exception {
    try {
      RetireDataProductReleaseOptions retireDataProductReleaseOptions = new RetireDataProductReleaseOptions.Builder()
        .dataProductId(retireAReleasesOfDataProductByDataProductIdLink)
        .releaseId(retireAReleaseContractTermsByReleaseIdLink)
        .revokeAccess(false)
        .build();

      // Invoke operation
      Response<DataProductRelease> response = service.retireDataProductRelease(retireDataProductReleaseOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductRelease dataProductReleaseResult = response.getResult();
      assertNotNull(dataProductReleaseResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testRetireDataProductRelease" })
  public void testCreateRevokeAccessProcess() throws Exception {
    try {
      CreateRevokeAccessProcessOptions createRevokeAccessProcessOptions = new CreateRevokeAccessProcessOptions.Builder()
        .dataProductId(createNewDraftByDataProductIdLink)
        .releaseId(getAReleaseByReleaseIdLink)
        .ownerIds(java.util.Arrays.asList("IBMid-123456", "IBMid-789012"))
        .expandAccessGroups(true)
        .reason("testString")
        .build();

      // Invoke operation
      Response<RevokeAccessResponse> response = service.createRevokeAccessProcess(createRevokeAccessProcessOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 202);

      RevokeAccessResponse revokeAccessResponseResult = response.getResult();
      assertNotNull(revokeAccessResponseResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateRevokeAccessProcess" })
  public void testListWorkflowDefinitions() throws Exception {
    try {
      ListWorkflowDefinitionsOptions listWorkflowDefinitionsOptions = new ListWorkflowDefinitionsOptions.Builder()
        .limit(Long.valueOf("10"))
        .build();

      // Invoke operation
      Response<WorkflowDefinitionCollection> response = service.listWorkflowDefinitions(listWorkflowDefinitionsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      WorkflowDefinitionCollection workflowDefinitionCollectionResult = response.getResult();
      assertNotNull(workflowDefinitionCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListWorkflowDefinitions" })
  public void testListWorkflowDefinitionsWithPager() throws Exception {
    try {
      ListWorkflowDefinitionsOptions options = new ListWorkflowDefinitionsOptions.Builder()
        .limit(Long.valueOf("10"))
        .build();

      // Test getNext().
      List<WorkflowDefinition> allResults = new ArrayList<>();
      WorkflowDefinitionsPager pager = new WorkflowDefinitionsPager(service, options);
      while (pager.hasNext()) {
        List<WorkflowDefinition> nextPage = pager.getNext();
        assertNotNull(nextPage);
        allResults.addAll(nextPage);
      }
      assertFalse(allResults.isEmpty());

      // Test getAll();
      pager = new WorkflowDefinitionsPager(service, options);
      List<WorkflowDefinition> allItems = pager.getAll();
      assertNotNull(allItems);
      assertFalse(allItems.isEmpty());

      assertEquals(allItems.size(), allResults.size());
      System.out.println(String.format("Retrieved a total of %d item(s) with pagination.", allResults.size()));
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListWorkflowDefinitions" })
  public void testGetWorkflowDefinition() throws Exception {
    try {
      GetWorkflowDefinitionOptions getWorkflowDefinitionOptions = new GetWorkflowDefinitionOptions.Builder()
        .workflowDefinitionId(getWorkflowDefinitionByWorkflowDefinitionIdLink)
        .build();

      // Invoke operation
      Response<WorkflowDefinition> response = service.getWorkflowDefinition(getWorkflowDefinitionOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      WorkflowDefinition workflowDefinitionResult = response.getResult();
      assertNotNull(workflowDefinitionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetWorkflowDefinition" })
  public void testUpdateWorkflowDefinition() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/description")
        .value("Updated by integration test")
        .build();

      UpdateWorkflowDefinitionOptions updateWorkflowDefinitionOptions = new UpdateWorkflowDefinitionOptions.Builder()
        .workflowDefinitionId(updateWorkflowDefinitionByIdLink)
        .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<WorkflowDefinition> response = service.updateWorkflowDefinition(updateWorkflowDefinitionOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      WorkflowDefinition workflowDefinitionResult = response.getResult();
      assertNotNull(workflowDefinitionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateWorkflowDefinition" })
  public void testGetWorkflowSettings() throws Exception {
    try {
      GetWorkflowSettingsOptions getWorkflowSettingsOptions = new GetWorkflowSettingsOptions();

      // Invoke operation
      Response<CatalogWorkflowSettings> response = service.getWorkflowSettings(getWorkflowSettingsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      CatalogWorkflowSettings catalogWorkflowSettingsResult = response.getResult();
      assertNotNull(catalogWorkflowSettingsResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetWorkflowSettings" })
  public void testUpdateWorkflowSettings() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("add")
        .path("testString")
        .from("testString")
        .value("testString")
        .build();

      UpdateWorkflowSettingsOptions updateWorkflowSettingsOptions = new UpdateWorkflowSettingsOptions.Builder()
        .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<CatalogWorkflowSettings> response = service.updateWorkflowSettings(updateWorkflowSettingsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      CatalogWorkflowSettings catalogWorkflowSettingsResult = response.getResult();
      assertNotNull(catalogWorkflowSettingsResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateWorkflowSettings" })
  public void testGetDataProductStatistics() throws Exception {
    try {
      GetDataProductStatisticsOptions getDataProductStatisticsOptions = new GetDataProductStatisticsOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .dateFrom(DateUtils.parseAsDate("2019-01-01"))
        .dateTo(DateUtils.parseAsDate("2019-01-01"))
        .onlyMyWork(false)
        .build();

      // Invoke operation
      Response<DataProductStatisticsModel> response = service.getDataProductStatistics(getDataProductStatisticsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductStatisticsModel dataProductStatisticsModelResult = response.getResult();
      assertNotNull(dataProductStatisticsModelResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataProductStatistics" })
  public void testGetDataSharesOverTimeStatistics() throws Exception {
    try {
      GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptions = new GetDataSharesOverTimeStatisticsOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .includeSubscriptions(false)
        .dateFrom(DateUtils.parseAsDate("2019-01-01"))
        .dateTo(DateUtils.parseAsDate("2019-01-01"))
        .resolution("hour")
        .onlyMyWork(false)
        .build();

      // Invoke operation
      Response<SharesOverTimeStatisticsModel> response = service.getDataSharesOverTimeStatistics(getDataSharesOverTimeStatisticsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      SharesOverTimeStatisticsModel sharesOverTimeStatisticsModelResult = response.getResult();
      assertNotNull(sharesOverTimeStatisticsModelResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataSharesOverTimeStatistics" })
  public void testGetDataSharesOverTimeStatisticsWithPager() throws Exception {
    try {
      GetDataSharesOverTimeStatisticsOptions options = new GetDataSharesOverTimeStatisticsOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .includeSubscriptions(false)
        .dateFrom(DateUtils.parseAsDate("2019-01-01"))
        .dateTo(DateUtils.parseAsDate("2019-01-01"))
        .resolution("hour")
        .onlyMyWork(false)
        .build();

      // Test getNext().
      List<AssetListAggregation> allResults = new ArrayList<>();
      GetDataSharesOverTimeStatisticsPager pager = new GetDataSharesOverTimeStatisticsPager(service, options);
      while (pager.hasNext()) {
        List<AssetListAggregation> nextPage = pager.getNext();
        assertNotNull(nextPage);
        allResults.addAll(nextPage);
      }
      assertFalse(allResults.isEmpty());

      // Test getAll();
      pager = new GetDataSharesOverTimeStatisticsPager(service, options);
      List<AssetListAggregation> allItems = pager.getAll();
      assertNotNull(allItems);
      assertFalse(allItems.isEmpty());

      assertEquals(allItems.size(), allResults.size());
      System.out.println(String.format("Retrieved a total of %d item(s) with pagination.", allResults.size()));
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataSharesOverTimeStatistics" })
  public void testGetSubscriptionList() throws Exception {
    try {
      GetSubscriptionListOptions getSubscriptionListOptions = new GetSubscriptionListOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .dateFrom(DateUtils.parseAsDate("2019-01-01"))
        .dateTo(DateUtils.parseAsDate("2019-01-01"))
        .onlyMyWork(false)
        .includeItemProperties(false)
        .build();

      // Invoke operation
      Response<SubscriptionsListStatisticsModel> response = service.getSubscriptionList(getSubscriptionListOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      SubscriptionsListStatisticsModel subscriptionsListStatisticsModelResult = response.getResult();
      assertNotNull(subscriptionsListStatisticsModelResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetSubscriptionList" })
  public void testGetSubscriptionStatistics() throws Exception {
    try {
      GetSubscriptionStatisticsOptions getSubscriptionStatisticsOptions = new GetSubscriptionStatisticsOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .dateFrom(DateUtils.parseAsDate("2019-01-01"))
        .dateTo(DateUtils.parseAsDate("2019-01-01"))
        .onlyMyWork(false)
        .build();

      // Invoke operation
      Response<SubscriptionStatisticsModel> response = service.getSubscriptionStatistics(getSubscriptionStatisticsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      SubscriptionStatisticsModel subscriptionStatisticsModelResult = response.getResult();
      assertNotNull(subscriptionStatisticsModelResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetSubscriptionStatistics" })
  public void testGetTopDataProductStatistics() throws Exception {
    try {
      GetTopDataProductStatisticsOptions getTopDataProductStatisticsOptions = new GetTopDataProductStatisticsOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .dateFrom(DateUtils.parseAsDate("2019-01-01"))
        .dateTo(DateUtils.parseAsDate("2019-01-01"))
        .resolution("hour")
        .onlyMyWork(false)
        .build();

      // Invoke operation
      Response<TopDataProductsStatisticsModel> response = service.getTopDataProductStatistics(getTopDataProductStatisticsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      TopDataProductsStatisticsModel topDataProductsStatisticsModelResult = response.getResult();
      assertNotNull(topDataProductsStatisticsModelResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetTopDataProductStatistics" })
  public void testListDataProductDomains() throws Exception {
    try {
      ListDataProductDomainsOptions listDataProductDomainsOptions = new ListDataProductDomainsOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .includeSubdomains(true)
        .build();

      // Invoke operation
      Response<DataProductDomainCollection> response = service.listDataProductDomains(listDataProductDomainsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductDomainCollection dataProductDomainCollectionResult = response.getResult();
      assertNotNull(dataProductDomainCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDataProductDomains" })
  public void testCreateDataProductDomain() throws Exception {
    try {
      ContainerReference containerReferenceModel = new ContainerReference.Builder()
        .id(getStatusByCatalogIdLink)
        .type("catalog")
        .build();

      CreateDataProductDomainOptions createDataProductDomainOptions = new CreateDataProductDomainOptions.Builder()
        .container(containerReferenceModel)
        .name("Test domain " + System.currentTimeMillis())
        .description("The sample description for new domain")
        .build();

      // Invoke operation
      Response<DataProductDomain> response = service.createDataProductDomain(createDataProductDomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      DataProductDomain dataProductDomainResult = response.getResult();
      assertNotNull(dataProductDomainResult);

      domainIdLink = dataProductDomainResult.id();

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDataProductDomain" })
  public void testCreateDataProductSubdomain() throws Exception {
    try {
      CreateDataProductSubdomainOptions createDataProductSubdomainOptions = new CreateDataProductSubdomainOptions.Builder()
        .domainId(domainIdLink)
        .containerId(getStatusByCatalogIdLink)
        .name("Sub domain 1")
        .description("New sub domain 1")
        .build();

      // Invoke operation
      Response<InitializeSubDomain> response = service.createDataProductSubdomain(createDataProductSubdomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      InitializeSubDomain initializeSubDomainResult = response.getResult();
      assertNotNull(initializeSubDomainResult);

      subdomainIdLink = initializeSubDomainResult.id();

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDataProductSubdomain" })
  public void testGetDomain() throws Exception {
    try {
      GetDomainOptions getDomainOptions = new GetDomainOptions.Builder()
        .domainId(domainIdLink)
        .build();

      // Invoke operation
      Response<DataProductDomain> response = service.getDomain(getDomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductDomain dataProductDomainResult = response.getResult();
      assertNotNull(dataProductDomainResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDomain" })
  public void testUpdateDataProductDomain() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/description")
        .value("Updated by integration test")
        .build();

      UpdateDataProductDomainOptions updateDataProductDomainOptions = new UpdateDataProductDomainOptions.Builder()
        .domainId(domainIdLink)
        .containerId(getStatusByCatalogIdLink)
        .jsonPatchInstructions(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<DataProductDomain> response = service.updateDataProductDomain(updateDataProductDomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductDomain dataProductDomainResult = response.getResult();
      assertNotNull(dataProductDomainResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDataProductDomain" })
  public void testGetContractTemplatesByDomain() throws Exception {
    try {
      GetContractTemplatesByDomainOptions getContractTemplatesByDomainOptions = new GetContractTemplatesByDomainOptions.Builder()
        .domainId(domainIdLink)
        .containerId(getStatusByCatalogIdLink)
        .build();

      // Invoke operation
      Response<DataProductVersionCollection> response = service.getContractTemplatesByDomain(getContractTemplatesByDomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductVersionCollection dataProductVersionCollectionResult = response.getResult();
      assertNotNull(dataProductVersionCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetContractTemplatesByDomain" })
  public void testGetDataProductByDomain() throws Exception {
    try {
      GetDataProductByDomainOptions getDataProductByDomainOptions = new GetDataProductByDomainOptions.Builder()
        .domainId(domainIdLink)
        .containerId(getStatusByCatalogIdLink)
        .build();

      // Invoke operation
      Response<DataProductVersionCollection> response = service.getDataProductByDomain(getDataProductByDomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DataProductVersionCollection dataProductVersionCollectionResult = response.getResult();
      assertNotNull(dataProductVersionCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDataProductByDomain" })
  public void testCreateS3Bucket() throws Exception {
    try {
      CreateS3BucketOptions createS3BucketOptions = new CreateS3BucketOptions.Builder()
        .isShared(true)
        .build();

      // Invoke operation
      Response<BucketResponse> response = service.createS3Bucket(createS3BucketOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      BucketResponse bucketResponseResult = response.getResult();
      assertNotNull(bucketResponseResult);

      bucketNameLink = bucketResponseResult.getBucketName();

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateS3Bucket" })
  public void testGetS3BucketValidation() throws Exception {
    try {
      GetS3BucketValidationOptions getS3BucketValidationOptions = new GetS3BucketValidationOptions.Builder()
        .bucketName(bucketNameLink)
        .build();

      // Invoke operation
      Response<BucketValidationResponse> response = service.getS3BucketValidation(getS3BucketValidationOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      BucketValidationResponse bucketValidationResponseResult = response.getResult();
      assertNotNull(bucketValidationResponseResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetS3BucketValidation" })
  public void testCreateSubscription() throws Exception {
    try {
      // Look up an existing delivery method instead of hardcoding its id.
      String existingDeliveryMethodId = service.listDeliveryMethods(
          new ListDeliveryMethodsOptions.Builder().catalogId(getStatusByCatalogIdLink).build())
        .execute().getResult().getDeliveryMethods().get(0).getId();

      DeliveryMethodReference deliveryMethodReferenceModel = new DeliveryMethodReference.Builder()
        .id(existingDeliveryMethodId)
        .resourceKey("delivery_method_resource_key")
        .build();

      QueryValue queryValueModel = new QueryValue.Builder()
        .name("testString")
        .type("testString")
        .value("testString")
        .build();

      ContainerReference containerReferenceModel = new ContainerReference.Builder()
        .id(getStatusByCatalogIdLink)
        .type("catalog")
        .build();

      SubscriptionConnection subscriptionConnectionModel = new SubscriptionConnection.Builder()
        .id("2b0bf220-079c-41ee-be56-0242ac120002")
        .name("testString")
        .container(containerReferenceModel)
        .connectionProperties(java.util.Collections.singletonMap("anyKey", "anyValue"))
        .build();

      EngineDetailsModel engineDetailsModelModel = new EngineDetailsModel.Builder()
        .displayName("Iceberg Engine")
        .engineId("presto767")
        .enginePort("34567")
        .engineHost("a109e0f6-2dfc-4954-a0ff-343d70f7da7b.someId.lakehouse.appdomain.cloud")
        .engineType("spark")
        .associatedCatalogs(java.util.Arrays.asList("testString"))
        .build();

      ColumnInput columnInputModel = new ColumnInput.Builder()
        .name("testString")
        .type("testString")
        .build();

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

      SubscriptionItemProperties subscriptionItemPropertiesModel = new SubscriptionItemProperties.Builder()
        .dataProductPartId("testString")
        .deliveryMethod(deliveryMethodReferenceModel)
        .consumerInput(subscriptionItemPropertiesConsumerInputModel)
        .autoMarkDelivered("testString")
        .build();

      CreateSubscriptionOptions createSubscriptionOptions = new CreateSubscriptionOptions.Builder()
        .name("My CSV Data Extract Subscription")
        .description("Subscribe to data product with CSV extract delivery")
        .dataProductVersionId(getAReleaseByReleaseIdLink)
        .businessJustification("testString")
        .itemProperties(java.util.Arrays.asList(subscriptionItemPropertiesModel))
        .state("submitted")
        .build();

      // Invoke operation
      Response<SubscriptionResponse> response = service.createSubscription(createSubscriptionOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      SubscriptionResponse subscriptionResponseResult = response.getResult();
      assertNotNull(subscriptionResponseResult);

      subscriptionIdLink = subscriptionResponseResult.getId();

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateSubscription" })
  public void testUpdateSubscriptionItem() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("add")
        .path("testString")
        .from("testString")
        .value("testString")
        .build();

      UpdateSubscriptionItemOptions updateSubscriptionItemOptions = new UpdateSubscriptionItemOptions.Builder()
        .subscriptionId(subscriptionIdLink)
        .itemId("testString")
        .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<ErrorModelResource> response = service.updateSubscriptionItem(updateSubscriptionItemOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      ErrorModelResource errorModelResourceResult = response.getResult();
      assertNotNull(errorModelResourceResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateSubscriptionItem" })
  public void testGetRevokeAccessProcessState() throws Exception {
    try {
      GetRevokeAccessProcessStateOptions getRevokeAccessProcessStateOptions = new GetRevokeAccessProcessStateOptions.Builder()
        .releaseId(getAReleaseByReleaseIdLink)
        .limit(Long.valueOf("200"))
        .start("testString")
        .build();

      // Invoke operation
      Response<RevokeAccessStateResponse> response = service.getRevokeAccessProcessState(getRevokeAccessProcessStateOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      RevokeAccessStateResponse revokeAccessStateResponseResult = response.getResult();
      assertNotNull(revokeAccessStateResponseResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetRevokeAccessProcessState" })
  public void testListDeliveryMethods() throws Exception {
    try {
      ListDeliveryMethodsOptions listDeliveryMethodsOptions = new ListDeliveryMethodsOptions.Builder()
        .catalogId(getStatusByCatalogIdLink)
        .build();

      // Invoke operation
      Response<DeliveryMethodResCollection> response = service.listDeliveryMethods(listDeliveryMethodsOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DeliveryMethodResCollection deliveryMethodResCollectionResult = response.getResult();
      assertNotNull(deliveryMethodResCollectionResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testListDeliveryMethods" })
  public void testCreateDeliveryMethod() throws Exception {
    try {
      ContainerReference containerReferenceModel = new ContainerReference.Builder()
        .id(getStatusByCatalogIdLink)
        .type("catalog")
        .build();

      CreateDeliveryMethodOptions createDeliveryMethodOptions = new CreateDeliveryMethodOptions.Builder()
        .catalogId(getStatusByCatalogIdLink)
        .name("New delivery method")
        .resourceKey("new-delivery-method-" + System.currentTimeMillis())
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

      // Invoke operation
      Response<DeliveryMethodRes> response = service.createDeliveryMethod(createDeliveryMethodOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 201);

      DeliveryMethodRes deliveryMethodResResult = response.getResult();
      assertNotNull(deliveryMethodResResult);

      deliveryMethodIdLink = deliveryMethodResResult.getId();

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testCreateDeliveryMethod" })
  public void testGetDeliveryMethod() throws Exception {
    try {
      GetDeliveryMethodOptions getDeliveryMethodOptions = new GetDeliveryMethodOptions.Builder()
        .catalogId(getStatusByCatalogIdLink)
        .deliveryMethodId(deliveryMethodIdLink)
        .build();

      // Invoke operation
      Response<DeliveryMethodRes> response = service.getDeliveryMethod(getDeliveryMethodOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DeliveryMethodRes deliveryMethodResResult = response.getResult();
      assertNotNull(deliveryMethodResResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testGetDeliveryMethod" })
  public void testUpdateDeliveryMethod() throws Exception {
    try {
      JsonPatchOperation jsonPatchOperationModel = new JsonPatchOperation.Builder()
        .op("replace")
        .path("/description")
        .value("Updated by integration test")
        .build();

      UpdateDeliveryMethodOptions updateDeliveryMethodOptions = new UpdateDeliveryMethodOptions.Builder()
        .catalogId(getStatusByCatalogIdLink)
        .deliveryMethodId(deliveryMethodIdLink)
        .jsonPatchOperation(java.util.Arrays.asList(jsonPatchOperationModel))
        .build();

      // Invoke operation
      Response<DeliveryMethodRes> response = service.updateDeliveryMethod(updateDeliveryMethodOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      DeliveryMethodRes deliveryMethodResResult = response.getResult();
      assertNotNull(deliveryMethodResResult);

    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testUpdateDeliveryMethod" })
  public void testDeleteCommunityMember() throws Exception {
    try {
      DeleteCommunityMemberOptions deleteCommunityMemberOptions = new DeleteCommunityMemberOptions.Builder()
        .containerId(getStatusByCatalogIdLink)
        .memberId("testString")
        .memberType("all")
        .build();

      // Invoke operation
      Response<Void> response = service.deleteCommunityMember(deleteCommunityMemberOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testDeleteCommunityMember" })
  public void testDeleteDraftContractTermsDocument() throws Exception {
    try {
      DeleteDraftContractTermsDocumentOptions deleteDraftContractTermsDocumentOptions = new DeleteDraftContractTermsDocumentOptions.Builder()
        .dataProductId(deleteContractDocumentByDataProductIdLink)
        .draftId(deleteAContractDocumentByDraftIdLink)
        .contractTermsId(deleteADraftByContractTermsIdLink)
        .documentId(deleteContractTermsDocumentByDocumentIdLink)
        .build();

      // Invoke operation
      Response<Void> response = service.deleteDraftContractTermsDocument(deleteDraftContractTermsDocumentOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testDeleteDraftContractTermsDocument" })
  public void testDeleteDataProductDraft() throws Exception {
    try {
      DeleteDataProductDraftOptions deleteDataProductDraftOptions = new DeleteDataProductDraftOptions.Builder()
        .dataProductId(deleteDraftOfDataProductByDataProductIdLink)
        .draftId(deleteADraftByDraftIdLink)
        .build();

      // Invoke operation
      Response<Void> response = service.deleteDataProductDraft(deleteDataProductDraftOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testDeleteDataProductDraft" })
  public void testDeleteWorkflowDefinition() throws Exception {
    try {
      DeleteWorkflowDefinitionOptions deleteWorkflowDefinitionOptions = new DeleteWorkflowDefinitionOptions.Builder()
        .workflowDefinitionId(deleteWorkflowDefinitionByIdLink)
        .build();

      // Invoke operation
      Response<Void> response = service.deleteWorkflowDefinition(deleteWorkflowDefinitionOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testDeleteWorkflowDefinition" })
  public void testDeleteDomain() throws Exception {
    try {
      DeleteDomainOptions deleteDomainOptions = new DeleteDomainOptions.Builder()
        .domainId(domainIdLink)
        .build();

      // Invoke operation
      Response<Void> response = service.deleteDomain(deleteDomainOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test(dependsOnMethods = { "testDeleteDomain" })
  public void testDeleteDeliveryMethod() throws Exception {
    try {
      DeleteDeliveryMethodOptions deleteDeliveryMethodOptions = new DeleteDeliveryMethodOptions.Builder()
        .catalogId(getStatusByCatalogIdLink)
        .deliveryMethodId(deliveryMethodIdLink)
        .build();

      // Invoke operation
      Response<Void> response = service.deleteDeliveryMethod(deleteDeliveryMethodOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 204);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s%nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @AfterClass
  public void tearDown() {
    // Add any clean up logic here
    System.out.println("Clean up complete.");
  }
 }
