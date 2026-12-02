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

/*
 * IBM OpenAPI SDK Code Generator Version: 3.117.3-3e91ab11-20261028-182643
 */

package com.ibm.cloud.dph_services.dph.v1;

import com.google.gson.JsonObject;
import com.ibm.cloud.dph_services.common.SdkCommon;
import com.ibm.cloud.dph_services.dph.v1.model.BucketResponse;
import com.ibm.cloud.dph_services.dph.v1.model.BucketValidationResponse;
import com.ibm.cloud.dph_services.dph.v1.model.CatalogWorkflowSettings;
import com.ibm.cloud.dph_services.dph.v1.model.CompleteDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.CompleteDraftUploadFileOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTerms;
import com.ibm.cloud.dph_services.dph.v1.model.ContractTermsDocument;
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
import com.ibm.cloud.dph_services.dph.v1.model.DataAssetVisualizationRes;
import com.ibm.cloud.dph_services.dph.v1.model.DataContractDQTestResult;
import com.ibm.cloud.dph_services.dph.v1.model.DataProduct;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDomain;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDomainCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraft;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductDraftCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductRelease;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductReleaseCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersion;
import com.ibm.cloud.dph_services.dph.v1.model.DataProductVersionCollection;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteCommunityMemberOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDeliveryMethodOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteDraftContractTermsDocumentOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeleteWorkflowDefinitionOptions;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodConfig;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodRes;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodResCollection;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorModelResource;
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
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductDomainsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductDraftsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductReleasesOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDataProductsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListDeliveryMethodsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListRetiredDataProductReleasesLatestOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ListWorkflowDefinitionsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ManageApiKeysOptions;
import com.ibm.cloud.dph_services.dph.v1.model.PublishDataProductDraftOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ReinitiateDataAssetVisualizationOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ReplaceDataProductDraftContractTermsOptions;
import com.ibm.cloud.dph_services.dph.v1.model.RetireDataProductReleaseOptions;
import com.ibm.cloud.dph_services.dph.v1.model.RevokeAccessResponse;
import com.ibm.cloud.dph_services.dph.v1.model.RevokeAccessStateResponse;
import com.ibm.cloud.dph_services.dph.v1.model.ServiceIdCredentials;
import com.ibm.cloud.dph_services.dph.v1.model.SharesOverTimeStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionResponse;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionStatisticsModel;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionsListStatisticsModel;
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
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinition;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionCollection;
import com.ibm.cloud.sdk.core.http.RequestBuilder;
import com.ibm.cloud.sdk.core.http.ResponseConverter;
import com.ibm.cloud.sdk.core.http.ServiceCall;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.ConfigBasedAuthenticatorFactory;
import com.ibm.cloud.sdk.core.service.BaseService;
import com.ibm.cloud.sdk.core.util.DateUtils;
import com.ibm.cloud.sdk.core.util.RequestUtils;
import com.ibm.cloud.sdk.core.util.ResponseConverterUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * Data Product Hub API Service.
 *
 * API Version: 1.0.0
 */
public class Dph extends BaseService {

  /**
   * Default service name used when configuring the `Dph` client.
   */
  public static final String DEFAULT_SERVICE_NAME = "dph";

 /**
   * Class method which constructs an instance of the `Dph` client.
   * The default service name is used to configure the client instance.
   *
   * @return an instance of the `Dph` client using external configuration
   */
  public static Dph newInstance() {
    return newInstance(DEFAULT_SERVICE_NAME);
  }

  /**
   * Class method which constructs an instance of the `Dph` client.
   * The specified service name is used to configure the client instance.
   *
   * @param serviceName the service name to be used when configuring the client instance
   * @return an instance of the `Dph` client using external configuration
   */
  public static Dph newInstance(String serviceName) {
    Authenticator authenticator = ConfigBasedAuthenticatorFactory.getAuthenticator(serviceName);
    Dph service = new Dph(serviceName, authenticator);
    service.configureService(serviceName);
    return service;
  }

  /**
   * Constructs an instance of the `Dph` client.
   * The specified service name and authenticator are used to configure the client instance.
   *
   * @param serviceName the service name to be used when configuring the client instance
   * @param authenticator the {@link Authenticator} instance to be configured for this client
   */
  public Dph(String serviceName, Authenticator authenticator) {
    super(serviceName, authenticator);
  }

  /**
   * Get resource initialization status.
   *
   * Use this API to get the status of resource initialization in Data Product Hub.
   *
   * If the data product catalog exists but has never been initialized, the status will be "not_started".
   *
   * If the data product catalog exists and has been or is being initialized, the response will contain the status of
   * the last or current initialization. If the initialization failed, the "errors" and "trace" fields will contain the
   * error(s) encountered during the initialization, including the ID to trace the error(s).
   *
   * If the data product catalog doesn't exist, an HTTP 404 response is returned.
   *
   * @param getInitializeStatusOptions the {@link GetInitializeStatusOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link InitializeResource}
   */
  public ServiceCall<InitializeResource> getInitializeStatus(GetInitializeStatusOptions getInitializeStatusOptions) {
    if (getInitializeStatusOptions == null) {
      getInitializeStatusOptions = new GetInitializeStatusOptions.Builder().build();
    }
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/configuration/initialize/status"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getInitializeStatus");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getInitializeStatusOptions.containerId() != null) {
      builder.query("container.id", String.valueOf(getInitializeStatusOptions.containerId()));
    }
    ResponseConverter<InitializeResource> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<InitializeResource>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get resource initialization status.
   *
   * Use this API to get the status of resource initialization in Data Product Hub.
   *
   * If the data product catalog exists but has never been initialized, the status will be "not_started".
   *
   * If the data product catalog exists and has been or is being initialized, the response will contain the status of
   * the last or current initialization. If the initialization failed, the "errors" and "trace" fields will contain the
   * error(s) encountered during the initialization, including the ID to trace the error(s).
   *
   * If the data product catalog doesn't exist, an HTTP 404 response is returned.
   *
   * @return a {@link ServiceCall} with a result of type {@link InitializeResource}
   */
  public ServiceCall<InitializeResource> getInitializeStatus() {
    return getInitializeStatus(null);
  }

  /**
   * Get service id credentials.
   *
   * Use this API to get the information of service id credentials in Data Product Hub.
   *
   * @param getServiceIdCredentialsOptions the {@link GetServiceIdCredentialsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ServiceIdCredentials}
   */
  public ServiceCall<ServiceIdCredentials> getServiceIdCredentials(GetServiceIdCredentialsOptions getServiceIdCredentialsOptions) {
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/configuration/credentials"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getServiceIdCredentials");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<ServiceIdCredentials> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ServiceIdCredentials>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get service id credentials.
   *
   * Use this API to get the information of service id credentials in Data Product Hub.
   *
   * @return a {@link ServiceCall} with a result of type {@link ServiceIdCredentials}
   */
  public ServiceCall<ServiceIdCredentials> getServiceIdCredentials() {
    return getServiceIdCredentials(null);
  }

  /**
   * Initialize resources.
   *
   * Use this API to initialize default assets for data product hub.
   *
   * You can initialize:
   * &lt;ul&gt;&lt;li&gt;`delivery_methods` - Methods through which data product parts can be delivered to consumers of
   * the data product hub&lt;/li&gt;&lt;li&gt;`domains_multi_industry` - Taxonomy of domains and use cases applicable to
   * multiple industries&lt;/li&gt;&lt;li&gt;`data_product_samples` - Sample data products used to illustrate
   * capabilities of the data product hub&lt;/li&gt;&lt;li&gt;`workflows` - Workflows to enable restricted data
   * products&lt;/li&gt;&lt;li&gt;`project` - A default project for exporting data assets to
   * files&lt;/li&gt;&lt;li&gt;`catalog_configurations` - Catalog configurations for the default data product
   * catalog&lt;/li&gt;&lt;li&gt;`gen_ai_onboarding` - Enable GenAI capabilities for the data product catalog and
   * onboard the associated project&lt;/li&gt;&lt;/ul&gt;
   *
   * If a resource depends on resources that are not specified in the request, these dependent resources will be
   * automatically initialized. E.g., initializing `data_product_samples` will also initialize `domains_multi_industry`
   * and `delivery_methods` even if they are not specified in the request because it depends on them.
   *
   * If initializing the data product hub for the first time, do not specify a container. The default data product
   * catalog will be created. For first time initialization, it is recommended that at least `delivery_methods` and
   * `domains_multi_industry` is included in the initialize operation.
   *
   * If the data product hub has already been initialized, you may call this API again to initialize new resources, such
   * as new delivery methods. In this case, specify the default data product catalog container information.
   *
   * @param initializeOptions the {@link InitializeOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link InitializeResource}
   */
  public ServiceCall<InitializeResource> initialize(InitializeOptions initializeOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(initializeOptions,
      "initializeOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/configuration/initialize"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "initialize");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    if (initializeOptions.container() != null) {
      contentJson.add("container", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(initializeOptions.container()));
    }
    if (initializeOptions.include() != null) {
      contentJson.add("include", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(initializeOptions.include()));
    }
    builder.bodyJson(contentJson);
    ResponseConverter<InitializeResource> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<InitializeResource>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Initialize resources.
   *
   * Use this API to initialize default assets for data product hub.
   *
   * You can initialize:
   * &lt;ul&gt;&lt;li&gt;`delivery_methods` - Methods through which data product parts can be delivered to consumers of
   * the data product hub&lt;/li&gt;&lt;li&gt;`domains_multi_industry` - Taxonomy of domains and use cases applicable to
   * multiple industries&lt;/li&gt;&lt;li&gt;`data_product_samples` - Sample data products used to illustrate
   * capabilities of the data product hub&lt;/li&gt;&lt;li&gt;`workflows` - Workflows to enable restricted data
   * products&lt;/li&gt;&lt;li&gt;`project` - A default project for exporting data assets to
   * files&lt;/li&gt;&lt;li&gt;`catalog_configurations` - Catalog configurations for the default data product
   * catalog&lt;/li&gt;&lt;li&gt;`gen_ai_onboarding` - Enable GenAI capabilities for the data product catalog and
   * onboard the associated project&lt;/li&gt;&lt;/ul&gt;
   *
   * If a resource depends on resources that are not specified in the request, these dependent resources will be
   * automatically initialized. E.g., initializing `data_product_samples` will also initialize `domains_multi_industry`
   * and `delivery_methods` even if they are not specified in the request because it depends on them.
   *
   * If initializing the data product hub for the first time, do not specify a container. The default data product
   * catalog will be created. For first time initialization, it is recommended that at least `delivery_methods` and
   * `domains_multi_industry` is included in the initialize operation.
   *
   * If the data product hub has already been initialized, you may call this API again to initialize new resources, such
   * as new delivery methods. In this case, specify the default data product catalog container information.
   *
   * @return a {@link ServiceCall} with a result of type {@link InitializeResource}
   */
  public ServiceCall<InitializeResource> initialize() {
    return initialize(null);
  }

  /**
   * List delivery method configurations.
   *
   * Use this API to list globally configured delivery method information.
   *
   * @param getDeliveryConfigurationOptions the {@link GetDeliveryConfigurationOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodConfig}
   */
  public ServiceCall<DeliveryMethodConfig> getDeliveryConfiguration(GetDeliveryConfigurationOptions getDeliveryConfigurationOptions) {
    if (getDeliveryConfigurationOptions == null) {
      getDeliveryConfigurationOptions = new GetDeliveryConfigurationOptions.Builder().build();
    }
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/configuration/delivery"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDeliveryConfiguration");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getDeliveryConfigurationOptions.containerId() != null) {
      builder.query("container.id", String.valueOf(getDeliveryConfigurationOptions.containerId()));
    }
    ResponseConverter<DeliveryMethodConfig> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeliveryMethodConfig>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List delivery method configurations.
   *
   * Use this API to list globally configured delivery method information.
   *
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodConfig}
   */
  public ServiceCall<DeliveryMethodConfig> getDeliveryConfiguration() {
    return getDeliveryConfiguration(null);
  }

  /**
   * Update delivery configuration.
   *
   * Use this API to update delivery method information in the global configuration. This allows patching delivery
   * configuration such as delivery_methods status.
   *
   * @param updateDeliveryConfigurationOptions the {@link UpdateDeliveryConfigurationOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodConfig}
   */
  public ServiceCall<DeliveryMethodConfig> updateDeliveryConfiguration(UpdateDeliveryConfigurationOptions updateDeliveryConfigurationOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDeliveryConfigurationOptions,
      "updateDeliveryConfigurationOptions cannot be null");
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/configuration/delivery"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDeliveryConfiguration");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(updateDeliveryConfigurationOptions.containerId()));
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDeliveryConfigurationOptions.jsonPatchOperation()), "application/json-patch+json");
    ResponseConverter<DeliveryMethodConfig> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeliveryMethodConfig>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Rotate credentials for a Data Product Hub instance.
   *
   * Use this API to rotate credentials for a Data Product Hub instance.
   *
   * @param manageApiKeysOptions the {@link ManageApiKeysOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> manageApiKeys(ManageApiKeysOptions manageApiKeysOptions) {
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/configuration/rotate_credentials"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "manageApiKeys");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Rotate credentials for a Data Product Hub instance.
   *
   * Use this API to rotate credentials for a Data Product Hub instance.
   *
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> manageApiKeys() {
    return manageApiKeys(null);
  }

  /**
   * Delete a member from the community.
   *
   * Delete a member from the community by container ID and member IAM ID.
   *
   * @param deleteCommunityMemberOptions the {@link DeleteCommunityMemberOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> deleteCommunityMember(DeleteCommunityMemberOptions deleteCommunityMemberOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteCommunityMemberOptions,
      "deleteCommunityMemberOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("container_id", deleteCommunityMemberOptions.containerId());
    pathParamsMap.put("member_id", deleteCommunityMemberOptions.memberId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/community/{container_id}/members/{member_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "deleteCommunityMember");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    if (deleteCommunityMemberOptions.memberType() != null) {
      builder.query("member_type", String.valueOf(deleteCommunityMemberOptions.memberType()));
    }
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create visualization asset and initialize profiling for the provided data assets.
   *
   * Use this API to create visualization asset and initialize profiling for the provided data assets
   *
   * Provide the below required fields
   *
   * Required fields:
   *
   * - catalog_id
   * - Collection of assetId with it's related asset id.
   *
   * @param createDataAssetVisualizationOptions the {@link CreateDataAssetVisualizationOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataAssetVisualizationRes}
   */
  public ServiceCall<DataAssetVisualizationRes> createDataAssetVisualization(CreateDataAssetVisualizationOptions createDataAssetVisualizationOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDataAssetVisualizationOptions,
      "createDataAssetVisualizationOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_asset/visualization"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDataAssetVisualization");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    if (createDataAssetVisualizationOptions.assets() != null) {
      contentJson.add("assets", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataAssetVisualizationOptions.assets()));
    }
    builder.bodyJson(contentJson);
    ResponseConverter<DataAssetVisualizationRes> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataAssetVisualizationRes>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create visualization asset and initialize profiling for the provided data assets.
   *
   * Use this API to create visualization asset and initialize profiling for the provided data assets
   *
   * Provide the below required fields
   *
   * Required fields:
   *
   * - catalog_id
   * - Collection of assetId with it's related asset id.
   *
   * @return a {@link ServiceCall} with a result of type {@link DataAssetVisualizationRes}
   */
  public ServiceCall<DataAssetVisualizationRes> createDataAssetVisualization() {
    return createDataAssetVisualization(null);
  }

  /**
   * Reinitiate visualization for an asset.
   *
   * Use this API to Reinitiate visualization for an asset which is in below scenarios
   *
   * - Previous bucket got deleted and new bucket is created.
   * - Data visualization attachment is missing in asset details.
   * - Visualization asset reference is missing in related asset details.
   *
   * @param reinitiateDataAssetVisualizationOptions the {@link ReinitiateDataAssetVisualizationOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataAssetVisualizationRes}
   */
  public ServiceCall<DataAssetVisualizationRes> reinitiateDataAssetVisualization(ReinitiateDataAssetVisualizationOptions reinitiateDataAssetVisualizationOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(reinitiateDataAssetVisualizationOptions,
      "reinitiateDataAssetVisualizationOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_asset/visualization/reinitiate"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "reinitiateDataAssetVisualization");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    if (reinitiateDataAssetVisualizationOptions.assets() != null) {
      contentJson.add("assets", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(reinitiateDataAssetVisualizationOptions.assets()));
    }
    builder.bodyJson(contentJson);
    ResponseConverter<DataAssetVisualizationRes> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataAssetVisualizationRes>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Reinitiate visualization for an asset.
   *
   * Use this API to Reinitiate visualization for an asset which is in below scenarios
   *
   * - Previous bucket got deleted and new bucket is created.
   * - Data visualization attachment is missing in asset details.
   * - Visualization asset reference is missing in related asset details.
   *
   * @return a {@link ServiceCall} with a result of type {@link DataAssetVisualizationRes}
   */
  public ServiceCall<DataAssetVisualizationRes> reinitiateDataAssetVisualization() {
    return reinitiateDataAssetVisualization(null);
  }

  /**
   * Retrieve a list of data products.
   *
   * Retrieve a list of data products.
   *
   * When any of `name`, `domain`, `published_by`, or `description` is provided, the request performs a full-text search
   * using the DPH API instead of a standard list. At least one of these parameters must be supplied to activate search.
   *
   * @param listDataProductsOptions the {@link ListDataProductsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductCollection}
   */
  public ServiceCall<DataProductCollection> listDataProducts(ListDataProductsOptions listDataProductsOptions) {
    if (listDataProductsOptions == null) {
      listDataProductsOptions = new ListDataProductsOptions.Builder().build();
    }
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listDataProducts");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listDataProductsOptions.limit() != null) {
      builder.query("limit", String.valueOf(listDataProductsOptions.limit()));
    }
    if (listDataProductsOptions.start() != null) {
      builder.query("start", String.valueOf(listDataProductsOptions.start()));
    }
    if (listDataProductsOptions.name() != null) {
      builder.query("name", String.valueOf(listDataProductsOptions.name()));
    }
    if (listDataProductsOptions.domain() != null) {
      builder.query("domain", String.valueOf(listDataProductsOptions.domain()));
    }
    if (listDataProductsOptions.publishedBy() != null) {
      builder.query("published_by", String.valueOf(listDataProductsOptions.publishedBy()));
    }
    if (listDataProductsOptions.description() != null) {
      builder.query("description", String.valueOf(listDataProductsOptions.description()));
    }
    ResponseConverter<DataProductCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a list of data products.
   *
   * Retrieve a list of data products.
   *
   * When any of `name`, `domain`, `published_by`, or `description` is provided, the request performs a full-text search
   * using the DPH API instead of a standard list. At least one of these parameters must be supplied to activate search.
   *
   * @return a {@link ServiceCall} with a result of type {@link DataProductCollection}
   */
  public ServiceCall<DataProductCollection> listDataProducts() {
    return listDataProducts(null);
  }

  /**
   * Create a new data product.
   *
   * Use this API to create a new data product.
   *
   * Provide the initial draft of the data product.
   *
   * Required fields:
   *
   * - name
   * - container
   *
   * If `version` is not specified, the default version **1.0.0** will be used.
   *
   * The `domain` is optional.
   *
   * @param createDataProductOptions the {@link CreateDataProductOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProduct}
   */
  public ServiceCall<DataProduct> createDataProduct(CreateDataProductOptions createDataProductOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDataProductOptions,
      "createDataProductOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDataProduct");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (createDataProductOptions.limit() != null) {
      builder.query("limit", String.valueOf(createDataProductOptions.limit()));
    }
    if (createDataProductOptions.start() != null) {
      builder.query("start", String.valueOf(createDataProductOptions.start()));
    }
    if (createDataProductOptions.name() != null) {
      builder.query("name", String.valueOf(createDataProductOptions.name()));
    }
    if (createDataProductOptions.domain() != null) {
      builder.query("domain", String.valueOf(createDataProductOptions.domain()));
    }
    if (createDataProductOptions.publishedBy() != null) {
      builder.query("published_by", String.valueOf(createDataProductOptions.publishedBy()));
    }
    if (createDataProductOptions.description() != null) {
      builder.query("description", String.valueOf(createDataProductOptions.description()));
    }
    final JsonObject contentJson = new JsonObject();
    contentJson.add("drafts", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductOptions.drafts()));
    builder.bodyJson(contentJson);
    ResponseConverter<DataProduct> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProduct>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a data product identified by id.
   *
   * Retrieve a data product identified by id.
   *
   * @param getDataProductOptions the {@link GetDataProductOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProduct}
   */
  public ServiceCall<DataProduct> getDataProduct(GetDataProductOptions getDataProductOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataProductOptions,
      "getDataProductOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getDataProductOptions.dataProductId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataProduct");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<DataProduct> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProduct>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Complete a contract document upload operation.
   *
   * After uploading a file to the provided signed URL, call this endpoint to mark the upload as complete. After the
   * upload operation is marked as complete, the file is available to download. Use '-' for the `data_product_id` to
   * skip specifying the data product ID explicitly.
   * - After the upload is marked as complete, the returned URL is displayed in the "url" field. The signed URL is used
   * to download the document.
   * - Calling complete on referential documents results in an error.
   * - Calling complete on attachment documents for which the file has not been uploaded will result in an error.
   *
   * @param completeDraftContractTermsDocumentOptions the {@link CompleteDraftContractTermsDocumentOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTermsDocument}
   */
  public ServiceCall<ContractTermsDocument> completeDraftContractTermsDocument(CompleteDraftContractTermsDocumentOptions completeDraftContractTermsDocumentOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(completeDraftContractTermsDocumentOptions,
      "completeDraftContractTermsDocumentOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", completeDraftContractTermsDocumentOptions.dataProductId());
    pathParamsMap.put("draft_id", completeDraftContractTermsDocumentOptions.draftId());
    pathParamsMap.put("contract_terms_id", completeDraftContractTermsDocumentOptions.contractTermsId());
    pathParamsMap.put("document_id", completeDraftContractTermsDocumentOptions.documentId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}/documents/{document_id}/complete", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "completeDraftContractTermsDocument");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<ContractTermsDocument> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTermsDocument>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Complete a file upload to a data product draft.
   *
   * Marks a previously initiated file upload as complete for a data product draft identified by draft_id. Pass the
   * attachment_id returned by upload_draft_file.
   *
   * The response contains the updated data product version reflecting the completed upload.
   *
   * @param completeDraftUploadFileOptions the {@link CompleteDraftUploadFileOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductVersion}
   */
  public ServiceCall<DataProductVersion> completeDraftUploadFile(CompleteDraftUploadFileOptions completeDraftUploadFileOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(completeDraftUploadFileOptions,
      "completeDraftUploadFileOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", completeDraftUploadFileOptions.dataProductId());
    pathParamsMap.put("draft_id", completeDraftUploadFileOptions.draftId());
    pathParamsMap.put("attachment_id", completeDraftUploadFileOptions.attachmentId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/upload_file/{attachment_id}/complete", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "completeDraftUploadFile");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<DataProductVersion> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductVersion>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a list of data product drafts.
   *
   * Retrieve a list of data product drafts. Use '-' for the `data_product_id` to skip specifying the data product ID
   * explicitly.
   *
   * @param listDataProductDraftsOptions the {@link ListDataProductDraftsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDraftCollection}
   */
  public ServiceCall<DataProductDraftCollection> listDataProductDrafts(ListDataProductDraftsOptions listDataProductDraftsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(listDataProductDraftsOptions,
      "listDataProductDraftsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", listDataProductDraftsOptions.dataProductId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listDataProductDrafts");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listDataProductDraftsOptions.assetContainerId() != null) {
      builder.query("asset.container.id", String.valueOf(listDataProductDraftsOptions.assetContainerId()));
    }
    if (listDataProductDraftsOptions.version() != null) {
      builder.query("version", String.valueOf(listDataProductDraftsOptions.version()));
    }
    if (listDataProductDraftsOptions.limit() != null) {
      builder.query("limit", String.valueOf(listDataProductDraftsOptions.limit()));
    }
    if (listDataProductDraftsOptions.start() != null) {
      builder.query("start", String.valueOf(listDataProductDraftsOptions.start()));
    }
    if (listDataProductDraftsOptions.page() != null) {
      builder.query("page", String.valueOf(listDataProductDraftsOptions.page()));
    }
    ResponseConverter<DataProductDraftCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDraftCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create a new draft of an existing data product.
   *
   * Create a new draft of an existing data product.
   *
   * @param createDataProductDraftOptions the {@link CreateDataProductDraftOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDraft}
   */
  public ServiceCall<DataProductDraft> createDataProductDraft(CreateDataProductDraftOptions createDataProductDraftOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDataProductDraftOptions,
      "createDataProductDraftOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", createDataProductDraftOptions.dataProductId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDataProductDraft");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    contentJson.addProperty("state", createDataProductDraftOptions.state());
    contentJson.add("asset", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.asset()));
    if (createDataProductDraftOptions.version() != null) {
      contentJson.addProperty("version", createDataProductDraftOptions.version());
    }
    if (createDataProductDraftOptions.dataProduct() != null) {
      contentJson.add("data_product", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.dataProduct()));
    }
    if (createDataProductDraftOptions.name() != null) {
      contentJson.addProperty("name", createDataProductDraftOptions.name());
    }
    if (createDataProductDraftOptions.description() != null) {
      contentJson.addProperty("description", createDataProductDraftOptions.description());
    }
    if (createDataProductDraftOptions.tags() != null) {
      contentJson.add("tags", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.tags()));
    }
    if (createDataProductDraftOptions.types() != null) {
      contentJson.add("types", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.types()));
    }
    if (createDataProductDraftOptions.contractTerms() != null) {
      contentJson.add("contract_terms", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.contractTerms()));
    }
    if (createDataProductDraftOptions.domain() != null) {
      contentJson.add("domain", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.domain()));
    }
    if (createDataProductDraftOptions.partsOut() != null) {
      contentJson.add("parts_out", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.partsOut()));
    }
    if (createDataProductDraftOptions.workflows() != null) {
      contentJson.add("workflows", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.workflows()));
    }
    if (createDataProductDraftOptions.dataviewEnabled() != null) {
      contentJson.addProperty("dataview_enabled", createDataProductDraftOptions.dataviewEnabled());
    }
    if (createDataProductDraftOptions.comments() != null) {
      contentJson.addProperty("comments", createDataProductDraftOptions.comments());
    }
    if (createDataProductDraftOptions.accessControl() != null) {
      contentJson.add("access_control", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.accessControl()));
    }
    if (createDataProductDraftOptions.lastUpdatedAt() != null) {
      contentJson.add("last_updated_at", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.lastUpdatedAt()));
    }
    if (createDataProductDraftOptions.createdDate() != null) {
      contentJson.add("created_date", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.createdDate()));
    }
    if (createDataProductDraftOptions.publishedDate() != null) {
      contentJson.add("published_date", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.publishedDate()));
    }
    if (createDataProductDraftOptions.subContainer() != null) {
      contentJson.add("sub_container", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.subContainer()));
    }
    if (createDataProductDraftOptions.memberRoles() != null) {
      contentJson.add("member_roles", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.memberRoles()));
    }
    if (createDataProductDraftOptions.contractTestStatus() != null) {
      contentJson.addProperty("contract_test_status", createDataProductDraftOptions.contractTestStatus());
    }
    if (createDataProductDraftOptions.contractTestLastRunAt() != null) {
      contentJson.add("contract_test_last_run_at", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDraftOptions.contractTestLastRunAt()));
    }
    if (createDataProductDraftOptions.isRestricted() != null) {
      contentJson.addProperty("is_restricted", createDataProductDraftOptions.isRestricted());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<DataProductDraft> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDraft>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Upload a contract document to the data product draft contract terms.
   *
   * Upload a contract document to the data product draft identified by draft_id. Use '-' for the `data_product_id` to
   * skip specifying the data product ID explicitly.
   *
   * - If the request object contains a "url" parameter, a referential document is created to store the provided url.
   * - If the request object does not contain a "url" parameter, an attachment document is created, and a signed url
   * will be returned in an "upload_url" parameter. The data product producer can upload the document using the provided
   * "upload_url". After the upload is completed, call "complete_contract_terms_document" for the given document needs
   * to be called to mark the upload as completed. After completion of the upload, "get_contract_terms_document" for the
   * given document returns a signed "url" parameter that can be used to download the attachment document.
   *
   * @param createDraftContractTermsDocumentOptions the {@link CreateDraftContractTermsDocumentOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTermsDocument}
   */
  public ServiceCall<ContractTermsDocument> createDraftContractTermsDocument(CreateDraftContractTermsDocumentOptions createDraftContractTermsDocumentOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDraftContractTermsDocumentOptions,
      "createDraftContractTermsDocumentOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", createDraftContractTermsDocumentOptions.dataProductId());
    pathParamsMap.put("draft_id", createDraftContractTermsDocumentOptions.draftId());
    pathParamsMap.put("contract_terms_id", createDraftContractTermsDocumentOptions.contractTermsId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}/documents", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDraftContractTermsDocument");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    contentJson.addProperty("type", createDraftContractTermsDocumentOptions.type());
    contentJson.addProperty("name", createDraftContractTermsDocumentOptions.name());
    if (createDraftContractTermsDocumentOptions.url() != null) {
      contentJson.addProperty("url", createDraftContractTermsDocumentOptions.url());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<ContractTermsDocument> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTermsDocument>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Test data contract with DQ.
   *
   * Tests data contract by cloning assets from catalog to project and validating with DQ rules.Use '-' for the
   * `data_product_id` to skip specifying the data product ID explicitly.
   *
   * @param createDataContractTestRunOptions the {@link CreateDataContractTestRunOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataContractDQTestResult}
   */
  public ServiceCall<DataContractDQTestResult> createDataContractTestRun(CreateDataContractTestRunOptions createDataContractTestRunOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDataContractTestRunOptions,
      "createDataContractTestRunOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", createDataContractTestRunOptions.dataProductId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/data_quality/test_data_contract", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDataContractTestRun");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    contentJson.addProperty("project_id", createDataContractTestRunOptions.projectId());
    contentJson.addProperty("catalog_id", createDataContractTestRunOptions.catalogId());
    if (createDataContractTestRunOptions.assetIds() != null) {
      contentJson.add("asset_ids", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataContractTestRunOptions.assetIds()));
    }
    if (createDataContractTestRunOptions.serverMapping() != null) {
      contentJson.add("server_mapping", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataContractTestRunOptions.serverMapping()));
    }
    if (createDataContractTestRunOptions.contractYaml() != null) {
      contentJson.addProperty("contract_yaml", createDataContractTestRunOptions.contractYaml());
    }
    if (createDataContractTestRunOptions.dataContractId() != null) {
      contentJson.addProperty("data_contract_id", createDataContractTestRunOptions.dataContractId());
    }
    if (createDataContractTestRunOptions.contractTermsId() != null) {
      contentJson.addProperty("contract_terms_id", createDataContractTestRunOptions.contractTermsId());
    }
    if (createDataContractTestRunOptions.draftId() != null) {
      contentJson.addProperty("draft_id", createDataContractTestRunOptions.draftId());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<DataContractDQTestResult> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataContractDQTestResult>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a draft of an existing data product.
   *
   * Get a draft of an existing data product. Use '-' for the `data_product_id` to skip specifying the data product ID
   * explicitly.
   *
   * @param getDataProductDraftOptions the {@link GetDataProductDraftOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDraft}
   */
  public ServiceCall<DataProductDraft> getDataProductDraft(GetDataProductDraftOptions getDataProductDraftOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataProductDraftOptions,
      "getDataProductDraftOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getDataProductDraftOptions.dataProductId());
    pathParamsMap.put("draft_id", getDataProductDraftOptions.draftId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataProductDraft");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<DataProductDraft> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDraft>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a data product draft identified by ID.
   *
   * Delete a data product draft identified by a valid ID. Use '-' for the `data_product_id` to skip specifying the data
   * product ID explicitly.
   *
   * @param deleteDataProductDraftOptions the {@link DeleteDataProductDraftOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> deleteDataProductDraft(DeleteDataProductDraftOptions deleteDataProductDraftOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteDataProductDraftOptions,
      "deleteDataProductDraftOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", deleteDataProductDraftOptions.dataProductId());
    pathParamsMap.put("draft_id", deleteDataProductDraftOptions.draftId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "deleteDataProductDraft");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update the data product draft identified by ID.
   *
   * Use this API to update the properties of a data product draft identified by a valid ID. Use '-' for the
   * `data_product_id` to skip specifying the data product ID explicitly.
   *
   * Specify patch operations using http://jsonpatch.com/ syntax.
   *
   * Supported patch operations include:
   *
   * - Update the properties of a data product
   * - Add/Remove parts from a data product (up to 20 parts)
   * - Add/Remove use cases from a data product
   * - Update the data product state.
   *
   * @param updateDataProductDraftOptions the {@link UpdateDataProductDraftOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDraft}
   */
  public ServiceCall<DataProductDraft> updateDataProductDraft(UpdateDataProductDraftOptions updateDataProductDraftOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDataProductDraftOptions,
      "updateDataProductDraftOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", updateDataProductDraftOptions.dataProductId());
    pathParamsMap.put("draft_id", updateDataProductDraftOptions.draftId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDataProductDraft");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDataProductDraftOptions.jsonPatchInstructions()), "application/json-patch+json");
    ResponseConverter<DataProductDraft> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDraft>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a contract document.
   *
   * If a document has a completed attachment, the response contains the `url` which can be used to download the
   * attachment. If a document does not have a completed attachment, the response contains the `url` which was submitted
   * at document creation. If a document has an attachment that is incomplete, an error is returned to prompt the user
   * to upload the document file and complete it. Use '-' for the `data_product_id` to skip specifying the data product
   * ID explicitly.
   *
   * @param getDraftContractTermsDocumentOptions the {@link GetDraftContractTermsDocumentOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTermsDocument}
   */
  public ServiceCall<ContractTermsDocument> getDraftContractTermsDocument(GetDraftContractTermsDocumentOptions getDraftContractTermsDocumentOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDraftContractTermsDocumentOptions,
      "getDraftContractTermsDocumentOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getDraftContractTermsDocumentOptions.dataProductId());
    pathParamsMap.put("draft_id", getDraftContractTermsDocumentOptions.draftId());
    pathParamsMap.put("contract_terms_id", getDraftContractTermsDocumentOptions.contractTermsId());
    pathParamsMap.put("document_id", getDraftContractTermsDocumentOptions.documentId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}/documents/{document_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDraftContractTermsDocument");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<ContractTermsDocument> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTermsDocument>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a contract document.
   *
   * Delete an existing contract document.
   *
   * Contract documents can only be deleted for data product versions that are in DRAFT state. Use '-' for the
   * `data_product_id` to skip specifying the data product ID explicitly.
   *
   * @param deleteDraftContractTermsDocumentOptions the {@link DeleteDraftContractTermsDocumentOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> deleteDraftContractTermsDocument(DeleteDraftContractTermsDocumentOptions deleteDraftContractTermsDocumentOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteDraftContractTermsDocumentOptions,
      "deleteDraftContractTermsDocumentOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", deleteDraftContractTermsDocumentOptions.dataProductId());
    pathParamsMap.put("draft_id", deleteDraftContractTermsDocumentOptions.draftId());
    pathParamsMap.put("contract_terms_id", deleteDraftContractTermsDocumentOptions.contractTermsId());
    pathParamsMap.put("document_id", deleteDraftContractTermsDocumentOptions.documentId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}/documents/{document_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "deleteDraftContractTermsDocument");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update a contract document.
   *
   * Use this API to update the properties of a contract document that is identified by a valid ID.
   *
   * Specify patch operations using http://jsonpatch.com/ syntax.
   *
   * Supported patch operations include:
   * - Update the url of document if it does not have an attachment.
   * - Update the type of the document.
   *
   * Contract terms documents can only be updated if the associated data product version is in DRAFT state. Use '-' for
   * the `data_product_id` to skip specifying the data product ID explicitly.
   *
   * @param updateDraftContractTermsDocumentOptions the {@link UpdateDraftContractTermsDocumentOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTermsDocument}
   */
  public ServiceCall<ContractTermsDocument> updateDraftContractTermsDocument(UpdateDraftContractTermsDocumentOptions updateDraftContractTermsDocumentOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDraftContractTermsDocumentOptions,
      "updateDraftContractTermsDocumentOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", updateDraftContractTermsDocumentOptions.dataProductId());
    pathParamsMap.put("draft_id", updateDraftContractTermsDocumentOptions.draftId());
    pathParamsMap.put("contract_terms_id", updateDraftContractTermsDocumentOptions.contractTermsId());
    pathParamsMap.put("document_id", updateDraftContractTermsDocumentOptions.documentId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}/documents/{document_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDraftContractTermsDocument");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDraftContractTermsDocumentOptions.jsonPatchInstructions()), "application/json-patch+json");
    ResponseConverter<ContractTermsDocument> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTermsDocument>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a data product contract terms identified by id.
   *
   * Retrieve a data product contract terms identified by id.
   *
   * @param getDataProductDraftContractTermsOptions the {@link GetDataProductDraftContractTermsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTerms}
   */
  public ServiceCall<ContractTerms> getDataProductDraftContractTerms(GetDataProductDraftContractTermsOptions getDataProductDraftContractTermsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataProductDraftContractTermsOptions,
      "getDataProductDraftContractTermsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getDataProductDraftContractTermsOptions.dataProductId());
    pathParamsMap.put("draft_id", getDataProductDraftContractTermsOptions.draftId());
    pathParamsMap.put("contract_terms_id", getDataProductDraftContractTermsOptions.contractTermsId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataProductDraftContractTerms");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    if (getDataProductDraftContractTermsOptions.accept() != null) {
      builder.header("Accept", getDataProductDraftContractTermsOptions.accept());
    }
    if (getDataProductDraftContractTermsOptions.includeContractDocuments() != null) {
      builder.query("include_contract_documents", String.valueOf(getDataProductDraftContractTermsOptions.includeContractDocuments()));
    }
    if (getDataProductDraftContractTermsOptions.autopopulateServerInformation() != null) {
      builder.query("autopopulate_server_information", String.valueOf(getDataProductDraftContractTermsOptions.autopopulateServerInformation()));
    }
    if (getDataProductDraftContractTermsOptions.serverId() != null) {
      builder.query("server_id", String.valueOf(getDataProductDraftContractTermsOptions.serverId()));
    }
    if (getDataProductDraftContractTermsOptions.triggerDqMigration() != null) {
      builder.query("trigger_dq_migration", String.valueOf(getDataProductDraftContractTermsOptions.triggerDqMigration()));
    }
    if (getDataProductDraftContractTermsOptions.autopopulateSchemaInformation() != null) {
      builder.query("autopopulate_schema_information", String.valueOf(getDataProductDraftContractTermsOptions.autopopulateSchemaInformation()));
    }
    ResponseConverter<ContractTerms> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTerms>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update contract terms by id.
   *
   * Update a data product contract terms identified by id - primarily used for clearing contents of contract terms.
   * This endpoint does not support addition of servers and schema information except empty arrays.
   *
   * @param replaceDataProductDraftContractTermsOptions the {@link ReplaceDataProductDraftContractTermsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTerms}
   */
  public ServiceCall<ContractTerms> replaceDataProductDraftContractTerms(ReplaceDataProductDraftContractTermsOptions replaceDataProductDraftContractTermsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(replaceDataProductDraftContractTermsOptions,
      "replaceDataProductDraftContractTermsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", replaceDataProductDraftContractTermsOptions.dataProductId());
    pathParamsMap.put("draft_id", replaceDataProductDraftContractTermsOptions.draftId());
    pathParamsMap.put("contract_terms_id", replaceDataProductDraftContractTermsOptions.contractTermsId());
    RequestBuilder builder = RequestBuilder.put(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "replaceDataProductDraftContractTerms");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (replaceDataProductDraftContractTermsOptions.retainDocuments() != null) {
      builder.query("retain_documents", String.valueOf(replaceDataProductDraftContractTermsOptions.retainDocuments()));
    }
    if (replaceDataProductDraftContractTermsOptions.retainServers() != null) {
      builder.query("retain_servers", String.valueOf(replaceDataProductDraftContractTermsOptions.retainServers()));
    }
    if (replaceDataProductDraftContractTermsOptions.retainSchema() != null) {
      builder.query("retain_schema", String.valueOf(replaceDataProductDraftContractTermsOptions.retainSchema()));
    }
    if (replaceDataProductDraftContractTermsOptions.retainDomain() != null) {
      builder.query("retain_domain", String.valueOf(replaceDataProductDraftContractTermsOptions.retainDomain()));
    }
    final JsonObject contentJson = new JsonObject();
    if (replaceDataProductDraftContractTermsOptions.asset() != null) {
      contentJson.add("asset", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.asset()));
    }
    if (replaceDataProductDraftContractTermsOptions.id() != null) {
      contentJson.addProperty("id", replaceDataProductDraftContractTermsOptions.id());
    }
    if (replaceDataProductDraftContractTermsOptions.documents() != null) {
      contentJson.add("documents", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.documents()));
    }
    if (replaceDataProductDraftContractTermsOptions.errorMsg() != null) {
      contentJson.addProperty("error_msg", replaceDataProductDraftContractTermsOptions.errorMsg());
    }
    if (replaceDataProductDraftContractTermsOptions.overview() != null) {
      contentJson.add("overview", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.overview()));
    }
    if (replaceDataProductDraftContractTermsOptions.description() != null) {
      contentJson.add("description", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.description()));
    }
    if (replaceDataProductDraftContractTermsOptions.team() != null) {
      contentJson.add("team", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.team()));
    }
    if (replaceDataProductDraftContractTermsOptions.roles() != null) {
      contentJson.add("roles", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.roles()));
    }
    if (replaceDataProductDraftContractTermsOptions.price() != null) {
      contentJson.add("price", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.price()));
    }
    if (replaceDataProductDraftContractTermsOptions.sla() != null) {
      contentJson.add("sla", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.sla()));
    }
    if (replaceDataProductDraftContractTermsOptions.support() != null) {
      contentJson.add("support", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.support()));
    }
    if (replaceDataProductDraftContractTermsOptions.customProperties() != null) {
      contentJson.add("custom_properties", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.customProperties()));
    }
    if (replaceDataProductDraftContractTermsOptions.contractTest() != null) {
      contentJson.add("contract_test", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.contractTest()));
    }
    if (replaceDataProductDraftContractTermsOptions.servers() != null) {
      contentJson.add("servers", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.servers()));
    }
    if (replaceDataProductDraftContractTermsOptions.schema() != null) {
      contentJson.add("schema", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(replaceDataProductDraftContractTermsOptions.schema()));
    }
    if (replaceDataProductDraftContractTermsOptions.dataContractId() != null) {
      contentJson.addProperty("data_contract_id", replaceDataProductDraftContractTermsOptions.dataContractId());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<ContractTerms> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTerms>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update a contract terms property.
   *
   * Use this API to update the properties of a contract terms that is identified by a valid ID.
   *
   * Specify patch operations using http://jsonpatch.com/ syntax.
   *
   * Supported patch operations include:
   * - Update the contract terms properties.
   *
   * Contract terms can only be updated if the associated data product version is in DRAFT state.
   *
   * @param updateDataProductDraftContractTermsOptions the {@link UpdateDataProductDraftContractTermsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTerms}
   */
  public ServiceCall<ContractTerms> updateDataProductDraftContractTerms(UpdateDataProductDraftContractTermsOptions updateDataProductDraftContractTermsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDataProductDraftContractTermsOptions,
      "updateDataProductDraftContractTermsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", updateDataProductDraftContractTermsOptions.dataProductId());
    pathParamsMap.put("draft_id", updateDataProductDraftContractTermsOptions.draftId());
    pathParamsMap.put("contract_terms_id", updateDataProductDraftContractTermsOptions.contractTermsId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDataProductDraftContractTerms");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDataProductDraftContractTermsOptions.jsonPatchInstructions()), "application/json-patch+json");
    ResponseConverter<ContractTerms> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTerms>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a data product contract terms identified by id in specified format.
   *
   * Retrieve a data product contract terms identified by id in specified format.
   *
   * @param getContractTermsInSpecifiedFormatOptions the {@link GetContractTermsInSpecifiedFormatOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link InputStream}
   */
  public ServiceCall<InputStream> getContractTermsInSpecifiedFormat(GetContractTermsInSpecifiedFormatOptions getContractTermsInSpecifiedFormatOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getContractTermsInSpecifiedFormatOptions,
      "getContractTermsInSpecifiedFormatOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getContractTermsInSpecifiedFormatOptions.dataProductId());
    pathParamsMap.put("draft_id", getContractTermsInSpecifiedFormatOptions.draftId());
    pathParamsMap.put("contract_terms_id", getContractTermsInSpecifiedFormatOptions.contractTermsId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/contract_terms/{contract_terms_id}/format", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getContractTermsInSpecifiedFormat");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    if (getContractTermsInSpecifiedFormatOptions.accept() != null) {
      builder.header("Accept", getContractTermsInSpecifiedFormatOptions.accept());
    }
    builder.query("format", String.valueOf(getContractTermsInSpecifiedFormatOptions.format()));
    builder.query("format_version", String.valueOf(getContractTermsInSpecifiedFormatOptions.formatVersion()));
    ResponseConverter<InputStream> responseConverter = ResponseConverterUtils.getInputStream();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get data contract test results.
   *
   * Retrieves the test results from DQ service for a data contract test run. Use '-' for the `data_product_id` to skip
   * specifying the data product ID explicitly.
   *
   * @param getDataContractTestResultsOptions the {@link GetDataContractTestResultsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataContractDQTestResult}
   */
  public ServiceCall<DataContractDQTestResult> getDataContractTestResults(GetDataContractTestResultsOptions getDataContractTestResultsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataContractTestResultsOptions,
      "getDataContractTestResultsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getDataContractTestResultsOptions.dataProductId());
    pathParamsMap.put("data_contract_id", getDataContractTestResultsOptions.dataContractId());
    pathParamsMap.put("test_run_id", getDataContractTestResultsOptions.testRunId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/data_quality/test_data_contract/{data_contract_id}/test_results/{test_run_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataContractTestResults");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("project_id", String.valueOf(getDataContractTestResultsOptions.projectId()));
    ResponseConverter<DataContractDQTestResult> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataContractDQTestResult>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Publish a draft of an existing data product.
   *
   * Publish a draft of an existing data product. Use '-' for the `data_product_id` to skip specifying the data product
   * ID explicitly.
   *
   * @param publishDataProductDraftOptions the {@link PublishDataProductDraftOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductRelease}
   */
  public ServiceCall<DataProductRelease> publishDataProductDraft(PublishDataProductDraftOptions publishDataProductDraftOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(publishDataProductDraftOptions,
      "publishDataProductDraftOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", publishDataProductDraftOptions.dataProductId());
    pathParamsMap.put("draft_id", publishDataProductDraftOptions.draftId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/drafts/{draft_id}/publish", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "publishDataProductDraft");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<DataProductRelease> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductRelease>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a release of an existing data product.
   *
   * Get a release of an existing data product. Use '-' for the `data_product_id` to skip specifying the data product ID
   * explicitly.
   *
   * @param getDataProductReleaseOptions the {@link GetDataProductReleaseOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductRelease}
   */
  public ServiceCall<DataProductRelease> getDataProductRelease(GetDataProductReleaseOptions getDataProductReleaseOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataProductReleaseOptions,
      "getDataProductReleaseOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getDataProductReleaseOptions.dataProductId());
    pathParamsMap.put("release_id", getDataProductReleaseOptions.releaseId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/{release_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataProductRelease");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getDataProductReleaseOptions.checkCallerApproval() != null) {
      builder.query("check_caller_approval", String.valueOf(getDataProductReleaseOptions.checkCallerApproval()));
    }
    ResponseConverter<DataProductRelease> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductRelease>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update the data product release identified by ID.
   *
   * Use this API to update the properties of a data product release identified by a valid ID. Use '-' for the
   * `data_product_id` to skip specifying the data product ID explicitly.
   *
   * Specify patch operations using http://jsonpatch.com/ syntax.
   *
   * Supported patch operations include:
   *
   * - Update the properties of a data product
   * - Add/remove parts from a data product (up to 20 parts)
   * - Add/remove use cases from a data product.
   *
   * @param updateDataProductReleaseOptions the {@link UpdateDataProductReleaseOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductRelease}
   */
  public ServiceCall<DataProductRelease> updateDataProductRelease(UpdateDataProductReleaseOptions updateDataProductReleaseOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDataProductReleaseOptions,
      "updateDataProductReleaseOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", updateDataProductReleaseOptions.dataProductId());
    pathParamsMap.put("release_id", updateDataProductReleaseOptions.releaseId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/{release_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDataProductRelease");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDataProductReleaseOptions.jsonPatchInstructions()), "application/json-patch+json");
    ResponseConverter<DataProductRelease> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductRelease>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a contract document.
   *
   * If the document has a completed attachment, the response contains the `url` to download the attachment.
   *
   * If the document does not have an attachment, the response contains the `url` which was submitted at document
   * creation.
   *
   * If the document has an incomplete attachment, an error is returned to prompt the user to upload the document file
   * to complete the attachment. Use '-' for the `data_product_id` to skip specifying the data product ID explicitly.
   *
   * @param getReleaseContractTermsDocumentOptions the {@link GetReleaseContractTermsDocumentOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ContractTermsDocument}
   */
  public ServiceCall<ContractTermsDocument> getReleaseContractTermsDocument(GetReleaseContractTermsDocumentOptions getReleaseContractTermsDocumentOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getReleaseContractTermsDocumentOptions,
      "getReleaseContractTermsDocumentOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getReleaseContractTermsDocumentOptions.dataProductId());
    pathParamsMap.put("release_id", getReleaseContractTermsDocumentOptions.releaseId());
    pathParamsMap.put("contract_terms_id", getReleaseContractTermsDocumentOptions.contractTermsId());
    pathParamsMap.put("document_id", getReleaseContractTermsDocumentOptions.documentId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/{release_id}/contract_terms/{contract_terms_id}/documents/{document_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getReleaseContractTermsDocument");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<ContractTermsDocument> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ContractTermsDocument>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a published data product contract terms identified by id.
   *
   * Retrieve a published data product contract terms identified by id.
   *
   * @param getPublishedDataProductDraftContractTermsOptions the {@link GetPublishedDataProductDraftContractTermsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link InputStream}
   */
  public ServiceCall<InputStream> getPublishedDataProductDraftContractTerms(GetPublishedDataProductDraftContractTermsOptions getPublishedDataProductDraftContractTermsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getPublishedDataProductDraftContractTermsOptions,
      "getPublishedDataProductDraftContractTermsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", getPublishedDataProductDraftContractTermsOptions.dataProductId());
    pathParamsMap.put("release_id", getPublishedDataProductDraftContractTermsOptions.releaseId());
    pathParamsMap.put("contract_terms_id", getPublishedDataProductDraftContractTermsOptions.contractTermsId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/{release_id}/contract_terms/{contract_terms_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getPublishedDataProductDraftContractTerms");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    if (getPublishedDataProductDraftContractTermsOptions.accept() != null) {
      builder.header("Accept", getPublishedDataProductDraftContractTermsOptions.accept());
    }
    if (getPublishedDataProductDraftContractTermsOptions.includeContractDocuments() != null) {
      builder.query("include_contract_documents", String.valueOf(getPublishedDataProductDraftContractTermsOptions.includeContractDocuments()));
    }
    ResponseConverter<InputStream> responseConverter = ResponseConverterUtils.getInputStream();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a list of data product releases.
   *
   * Retrieve a list of data product releases. Use '-' for the `data_product_id` to skip specifying the data product ID
   * explicitly.
   *
   * @param listDataProductReleasesOptions the {@link ListDataProductReleasesOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductReleaseCollection}
   */
  public ServiceCall<DataProductReleaseCollection> listDataProductReleases(ListDataProductReleasesOptions listDataProductReleasesOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(listDataProductReleasesOptions,
      "listDataProductReleasesOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", listDataProductReleasesOptions.dataProductId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listDataProductReleases");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listDataProductReleasesOptions.assetContainerId() != null) {
      builder.query("asset.container.id", String.valueOf(listDataProductReleasesOptions.assetContainerId()));
    }
    if (listDataProductReleasesOptions.state() != null) {
      builder.query("state", RequestUtils.join(listDataProductReleasesOptions.state(), ","));
    }
    if (listDataProductReleasesOptions.version() != null) {
      builder.query("version", String.valueOf(listDataProductReleasesOptions.version()));
    }
    if (listDataProductReleasesOptions.limit() != null) {
      builder.query("limit", String.valueOf(listDataProductReleasesOptions.limit()));
    }
    if (listDataProductReleasesOptions.start() != null) {
      builder.query("start", String.valueOf(listDataProductReleasesOptions.start()));
    }
    if (listDataProductReleasesOptions.page() != null) {
      builder.query("page", String.valueOf(listDataProductReleasesOptions.page()));
    }
    ResponseConverter<DataProductReleaseCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductReleaseCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a list of retired data product releases (latest version only).
   *
   * Retrieve a list of retired data product releases, showing only the latest version per product ID. This endpoint
   * filters retired versions to show one entry per product. Use '-' for the `data_product_id` to skip specifying the
   * data product ID explicitly.
   *
   * @param listRetiredDataProductReleasesLatestOptions the {@link ListRetiredDataProductReleasesLatestOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductReleaseCollection}
   */
  public ServiceCall<DataProductReleaseCollection> listRetiredDataProductReleasesLatest(ListRetiredDataProductReleasesLatestOptions listRetiredDataProductReleasesLatestOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(listRetiredDataProductReleasesLatestOptions,
      "listRetiredDataProductReleasesLatestOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", listRetiredDataProductReleasesLatestOptions.dataProductId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/state/retired", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listRetiredDataProductReleasesLatest");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listRetiredDataProductReleasesLatestOptions.assetContainerId() != null) {
      builder.query("asset.container.id", String.valueOf(listRetiredDataProductReleasesLatestOptions.assetContainerId()));
    }
    if (listRetiredDataProductReleasesLatestOptions.limit() != null) {
      builder.query("limit", String.valueOf(listRetiredDataProductReleasesLatestOptions.limit()));
    }
    if (listRetiredDataProductReleasesLatestOptions.start() != null) {
      builder.query("start", String.valueOf(listRetiredDataProductReleasesLatestOptions.start()));
    }
    if (listRetiredDataProductReleasesLatestOptions.page() != null) {
      builder.query("page", String.valueOf(listRetiredDataProductReleasesLatestOptions.page()));
    }
    ResponseConverter<DataProductReleaseCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductReleaseCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retire a release of an existing data product.
   *
   * Retire a release of an existing data product. Use '-' for the `data_product_id` to skip specifying the data product
   * ID explicitly.
   *
   * @param retireDataProductReleaseOptions the {@link RetireDataProductReleaseOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductRelease}
   */
  public ServiceCall<DataProductRelease> retireDataProductRelease(RetireDataProductReleaseOptions retireDataProductReleaseOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(retireDataProductReleaseOptions,
      "retireDataProductReleaseOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", retireDataProductReleaseOptions.dataProductId());
    pathParamsMap.put("release_id", retireDataProductReleaseOptions.releaseId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/{release_id}/retire", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "retireDataProductRelease");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (retireDataProductReleaseOptions.revokeAccess() != null) {
      builder.query("revoke_access", String.valueOf(retireDataProductReleaseOptions.revokeAccess()));
    }
    ResponseConverter<DataProductRelease> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductRelease>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Revoke access from Data Product subscriptions.
   *
   * Revoke's access from Subscriptions of the data product id passed in the path parameter.
   *
   * @param createRevokeAccessProcessOptions the {@link CreateRevokeAccessProcessOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link RevokeAccessResponse}
   */
  public ServiceCall<RevokeAccessResponse> createRevokeAccessProcess(CreateRevokeAccessProcessOptions createRevokeAccessProcessOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createRevokeAccessProcessOptions,
      "createRevokeAccessProcessOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("data_product_id", createRevokeAccessProcessOptions.dataProductId());
    pathParamsMap.put("release_id", createRevokeAccessProcessOptions.releaseId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_products/{data_product_id}/releases/{release_id}/revoke_access", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createRevokeAccessProcess");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    if (createRevokeAccessProcessOptions.ownerIds() != null) {
      contentJson.add("owner_ids", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createRevokeAccessProcessOptions.ownerIds()));
    }
    if (createRevokeAccessProcessOptions.expandAccessGroups() != null) {
      contentJson.addProperty("expand_access_groups", createRevokeAccessProcessOptions.expandAccessGroups());
    }
    if (createRevokeAccessProcessOptions.reason() != null) {
      contentJson.addProperty("reason", createRevokeAccessProcessOptions.reason());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<RevokeAccessResponse> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<RevokeAccessResponse>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a list of workflow definitions.
   *
   * Get a list of workflow definitions.
   *
   * @param listWorkflowDefinitionsOptions the {@link ListWorkflowDefinitionsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link WorkflowDefinitionCollection}
   */
  public ServiceCall<WorkflowDefinitionCollection> listWorkflowDefinitions(ListWorkflowDefinitionsOptions listWorkflowDefinitionsOptions) {
    if (listWorkflowDefinitionsOptions == null) {
      listWorkflowDefinitionsOptions = new ListWorkflowDefinitionsOptions.Builder().build();
    }
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_definitions"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listWorkflowDefinitions");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listWorkflowDefinitionsOptions.limit() != null) {
      builder.query("limit", String.valueOf(listWorkflowDefinitionsOptions.limit()));
    }
    if (listWorkflowDefinitionsOptions.start() != null) {
      builder.query("start", String.valueOf(listWorkflowDefinitionsOptions.start()));
    }
    ResponseConverter<WorkflowDefinitionCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<WorkflowDefinitionCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a list of workflow definitions.
   *
   * Get a list of workflow definitions.
   *
   * @return a {@link ServiceCall} with a result of type {@link WorkflowDefinitionCollection}
   */
  public ServiceCall<WorkflowDefinitionCollection> listWorkflowDefinitions() {
    return listWorkflowDefinitions(null);
  }

  /**
   * Create a new custom workflow definition.
   *
   * Use this API to create a new custom workflow definition.
   *
   * Provide the required field of the new custom workflow definition.
   *
   * `Required` fields:
   * - name
   * - workflow configuration id
   *
   * `Optional` field:
   * - description.
   *
   * @param createWorkflowDefinitionOptions the {@link CreateWorkflowDefinitionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link WorkflowDefinition}
   */
  public ServiceCall<WorkflowDefinition> createWorkflowDefinition(CreateWorkflowDefinitionOptions createWorkflowDefinitionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createWorkflowDefinitionOptions,
      "createWorkflowDefinitionOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_definitions"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createWorkflowDefinition");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (createWorkflowDefinitionOptions.limit() != null) {
      builder.query("limit", String.valueOf(createWorkflowDefinitionOptions.limit()));
    }
    if (createWorkflowDefinitionOptions.start() != null) {
      builder.query("start", String.valueOf(createWorkflowDefinitionOptions.start()));
    }
    final JsonObject contentJson = new JsonObject();
    contentJson.addProperty("name", createWorkflowDefinitionOptions.name());
    contentJson.add("workflow_configuration", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createWorkflowDefinitionOptions.workflowConfiguration()));
    if (createWorkflowDefinitionOptions.description() != null) {
      contentJson.addProperty("description", createWorkflowDefinitionOptions.description());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<WorkflowDefinition> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<WorkflowDefinition>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get a workflow definition identified by its id.
   *
   * Get a workflow definition identified by its id.
   *
   * @param getWorkflowDefinitionOptions the {@link GetWorkflowDefinitionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link WorkflowDefinition}
   */
  public ServiceCall<WorkflowDefinition> getWorkflowDefinition(GetWorkflowDefinitionOptions getWorkflowDefinitionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getWorkflowDefinitionOptions,
      "getWorkflowDefinitionOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("workflow_definition_id", getWorkflowDefinitionOptions.workflowDefinitionId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_definitions/{workflow_definition_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getWorkflowDefinition");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<WorkflowDefinition> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<WorkflowDefinition>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a workflow definition identified by its id.
   *
   * Delete a workflow definition identified by its id. `Cannot` delete System-provided workflow definitions.
   *
   * @param deleteWorkflowDefinitionOptions the {@link DeleteWorkflowDefinitionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> deleteWorkflowDefinition(DeleteWorkflowDefinitionOptions deleteWorkflowDefinitionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteWorkflowDefinitionOptions,
      "deleteWorkflowDefinitionOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("workflow_definition_id", deleteWorkflowDefinitionOptions.workflowDefinitionId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_definitions/{workflow_definition_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "deleteWorkflowDefinition");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update the workflow definition identified by ID.
   *
   * Use this API to update the properties of a workflow definition identified by a valid ID.
   *
   * Specify patch operations using http://jsonpatch.com/ syntax.
   *
   * Supported patch operations include:
   *
   * - Update the name of a workflow definition (`UNALLOWED` for System-provided workflow definitions)
   * - Update the description of a workflow definition
   * - Update the workflow configuration id of a workflow definition(`UNALLOWED` for System-provided workflow
   * definitions &amp; `CANNOT` use System-provided workflow_configuration_id).
   *
   * @param updateWorkflowDefinitionOptions the {@link UpdateWorkflowDefinitionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link WorkflowDefinition}
   */
  public ServiceCall<WorkflowDefinition> updateWorkflowDefinition(UpdateWorkflowDefinitionOptions updateWorkflowDefinitionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateWorkflowDefinitionOptions,
      "updateWorkflowDefinitionOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("workflow_definition_id", updateWorkflowDefinitionOptions.workflowDefinitionId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_definitions/{workflow_definition_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateWorkflowDefinition");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateWorkflowDefinitionOptions.jsonPatchOperation()), "application/json-patch+json");
    ResponseConverter<WorkflowDefinition> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<WorkflowDefinition>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get catalog workflow settings.
   *
   * Get the workflow settings for the catalog of the logged in user.
   *
   * @param getWorkflowSettingsOptions the {@link GetWorkflowSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link CatalogWorkflowSettings}
   */
  public ServiceCall<CatalogWorkflowSettings> getWorkflowSettings(GetWorkflowSettingsOptions getWorkflowSettingsOptions) {
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_settings"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getWorkflowSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<CatalogWorkflowSettings> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<CatalogWorkflowSettings>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get catalog workflow settings.
   *
   * Get the workflow settings for the catalog of the logged in user.
   *
   * @return a {@link ServiceCall} with a result of type {@link CatalogWorkflowSettings}
   */
  public ServiceCall<CatalogWorkflowSettings> getWorkflowSettings() {
    return getWorkflowSettings(null);
  }

  /**
   * Get catalog workflow settings.
   *
   * Get the workflow settings for the catalog of the logged in user.
   *
   * @param updateWorkflowSettingsOptions the {@link UpdateWorkflowSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link CatalogWorkflowSettings}
   */
  public ServiceCall<CatalogWorkflowSettings> updateWorkflowSettings(UpdateWorkflowSettingsOptions updateWorkflowSettingsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateWorkflowSettingsOptions,
      "updateWorkflowSettingsOptions cannot be null");
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workflow_settings"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateWorkflowSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateWorkflowSettingsOptions.jsonPatchOperation()), "application/json-patch+json");
    ResponseConverter<CatalogWorkflowSettings> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<CatalogWorkflowSettings>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get data product count statistics.
   *
   * Retrieve aggregated counts of data products grouped by state (e.g., draft, available, retired) for a specified
   * catalog and date range.
   *
   * @param getDataProductStatisticsOptions the {@link GetDataProductStatisticsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductStatisticsModel}
   */
  public ServiceCall<DataProductStatisticsModel> getDataProductStatistics(GetDataProductStatisticsOptions getDataProductStatisticsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataProductStatisticsOptions,
      "getDataProductStatisticsOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workstats/data_products"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataProductStatistics");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getDataProductStatisticsOptions.containerId()));
    if (getDataProductStatisticsOptions.dateFrom() != null) {
      builder.query("date_from", DateUtils.formatAsDate(getDataProductStatisticsOptions.dateFrom()));
    }
    if (getDataProductStatisticsOptions.dateTo() != null) {
      builder.query("date_to", DateUtils.formatAsDate(getDataProductStatisticsOptions.dateTo()));
    }
    if (getDataProductStatisticsOptions.onlyMyWork() != null) {
      builder.query("only_my_work", String.valueOf(getDataProductStatisticsOptions.onlyMyWork()));
    }
    ResponseConverter<DataProductStatisticsModel> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductStatisticsModel>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get data sharing activity over time.
   *
   * Retrieve time-series statistics showing how data products have been shared over time.
   *
   * @param getDataSharesOverTimeStatisticsOptions the {@link GetDataSharesOverTimeStatisticsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link SharesOverTimeStatisticsModel}
   */
  public ServiceCall<SharesOverTimeStatisticsModel> getDataSharesOverTimeStatistics(GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataSharesOverTimeStatisticsOptions,
      "getDataSharesOverTimeStatisticsOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workstats/shares_over_time"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataSharesOverTimeStatistics");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getDataSharesOverTimeStatisticsOptions.containerId()));
    if (getDataSharesOverTimeStatisticsOptions.deliveryMethodId() != null) {
      builder.query("delivery_method_id", String.valueOf(getDataSharesOverTimeStatisticsOptions.deliveryMethodId()));
    }
    if (getDataSharesOverTimeStatisticsOptions.ownerId() != null) {
      builder.query("owner_id", String.valueOf(getDataSharesOverTimeStatisticsOptions.ownerId()));
    }
    if (getDataSharesOverTimeStatisticsOptions.includeSubscriptions() != null) {
      builder.query("include_subscriptions", String.valueOf(getDataSharesOverTimeStatisticsOptions.includeSubscriptions()));
    }
    if (getDataSharesOverTimeStatisticsOptions.dateFrom() != null) {
      builder.query("date_from", DateUtils.formatAsDate(getDataSharesOverTimeStatisticsOptions.dateFrom()));
    }
    if (getDataSharesOverTimeStatisticsOptions.dateTo() != null) {
      builder.query("date_to", DateUtils.formatAsDate(getDataSharesOverTimeStatisticsOptions.dateTo()));
    }
    if (getDataSharesOverTimeStatisticsOptions.resolution() != null) {
      builder.query("resolution", String.valueOf(getDataSharesOverTimeStatisticsOptions.resolution()));
    }
    if (getDataSharesOverTimeStatisticsOptions.onlyMyWork() != null) {
      builder.query("only_my_work", String.valueOf(getDataSharesOverTimeStatisticsOptions.onlyMyWork()));
    }
    if (getDataSharesOverTimeStatisticsOptions.start() != null) {
      builder.query("start", String.valueOf(getDataSharesOverTimeStatisticsOptions.start()));
    }
    ResponseConverter<SharesOverTimeStatisticsModel> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<SharesOverTimeStatisticsModel>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get detailed list of subscriptions.
   *
   * Retrieve a detailed list of all subscriptions with their properties, grouped by delivery status.
   *
   * @param getSubscriptionListOptions the {@link GetSubscriptionListOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link SubscriptionsListStatisticsModel}
   */
  public ServiceCall<SubscriptionsListStatisticsModel> getSubscriptionList(GetSubscriptionListOptions getSubscriptionListOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getSubscriptionListOptions,
      "getSubscriptionListOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workstats/list_subscriptions"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getSubscriptionList");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getSubscriptionListOptions.containerId()));
    if (getSubscriptionListOptions.dateFrom() != null) {
      builder.query("date_from", DateUtils.formatAsDate(getSubscriptionListOptions.dateFrom()));
    }
    if (getSubscriptionListOptions.dateTo() != null) {
      builder.query("date_to", DateUtils.formatAsDate(getSubscriptionListOptions.dateTo()));
    }
    if (getSubscriptionListOptions.onlyMyWork() != null) {
      builder.query("only_my_work", String.valueOf(getSubscriptionListOptions.onlyMyWork()));
    }
    if (getSubscriptionListOptions.includeItemProperties() != null) {
      builder.query("include_item_properties", String.valueOf(getSubscriptionListOptions.includeItemProperties()));
    }
    ResponseConverter<SubscriptionsListStatisticsModel> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<SubscriptionsListStatisticsModel>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get subscription count statistics.
   *
   * Retrieve aggregated counts of subscriptions grouped by delivery status (e.g., delivered, failed, pending) for a
   * specified catalog and date range.
   *
   * @param getSubscriptionStatisticsOptions the {@link GetSubscriptionStatisticsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link SubscriptionStatisticsModel}
   */
  public ServiceCall<SubscriptionStatisticsModel> getSubscriptionStatistics(GetSubscriptionStatisticsOptions getSubscriptionStatisticsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getSubscriptionStatisticsOptions,
      "getSubscriptionStatisticsOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workstats/subscriptions"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getSubscriptionStatistics");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getSubscriptionStatisticsOptions.containerId()));
    if (getSubscriptionStatisticsOptions.dateFrom() != null) {
      builder.query("date_from", DateUtils.formatAsDate(getSubscriptionStatisticsOptions.dateFrom()));
    }
    if (getSubscriptionStatisticsOptions.dateTo() != null) {
      builder.query("date_to", DateUtils.formatAsDate(getSubscriptionStatisticsOptions.dateTo()));
    }
    if (getSubscriptionStatisticsOptions.onlyMyWork() != null) {
      builder.query("only_my_work", String.valueOf(getSubscriptionStatisticsOptions.onlyMyWork()));
    }
    ResponseConverter<SubscriptionStatisticsModel> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<SubscriptionStatisticsModel>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get top data products by subscription count.
   *
   * Retrieve the top 10 data products ranked by number of subscriptions.
   *
   * @param getTopDataProductStatisticsOptions the {@link GetTopDataProductStatisticsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link TopDataProductsStatisticsModel}
   */
  public ServiceCall<TopDataProductsStatisticsModel> getTopDataProductStatistics(GetTopDataProductStatisticsOptions getTopDataProductStatisticsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getTopDataProductStatisticsOptions,
      "getTopDataProductStatisticsOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/workstats/top_data_products"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getTopDataProductStatistics");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getTopDataProductStatisticsOptions.containerId()));
    if (getTopDataProductStatisticsOptions.dateFrom() != null) {
      builder.query("date_from", DateUtils.formatAsDate(getTopDataProductStatisticsOptions.dateFrom()));
    }
    if (getTopDataProductStatisticsOptions.dateTo() != null) {
      builder.query("date_to", DateUtils.formatAsDate(getTopDataProductStatisticsOptions.dateTo()));
    }
    if (getTopDataProductStatisticsOptions.resolution() != null) {
      builder.query("resolution", String.valueOf(getTopDataProductStatisticsOptions.resolution()));
    }
    if (getTopDataProductStatisticsOptions.onlyMyWork() != null) {
      builder.query("only_my_work", String.valueOf(getTopDataProductStatisticsOptions.onlyMyWork()));
    }
    if (getTopDataProductStatisticsOptions.sort() != null) {
      builder.query("sort", String.valueOf(getTopDataProductStatisticsOptions.sort()));
    }
    ResponseConverter<TopDataProductsStatisticsModel> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<TopDataProductsStatisticsModel>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a list of data product domains.
   *
   * Retrieve a list of data product domains.
   *
   * @param listDataProductDomainsOptions the {@link ListDataProductDomainsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDomainCollection}
   */
  public ServiceCall<DataProductDomainCollection> listDataProductDomains(ListDataProductDomainsOptions listDataProductDomainsOptions) {
    if (listDataProductDomainsOptions == null) {
      listDataProductDomainsOptions = new ListDataProductDomainsOptions.Builder().build();
    }
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listDataProductDomains");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listDataProductDomainsOptions.containerId() != null) {
      builder.query("container.id", String.valueOf(listDataProductDomainsOptions.containerId()));
    }
    if (listDataProductDomainsOptions.includeSubdomains() != null) {
      builder.query("include_subdomains", String.valueOf(listDataProductDomainsOptions.includeSubdomains()));
    }
    ResponseConverter<DataProductDomainCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDomainCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a list of data product domains.
   *
   * Retrieve a list of data product domains.
   *
   * @return a {@link ServiceCall} with a result of type {@link DataProductDomainCollection}
   */
  public ServiceCall<DataProductDomainCollection> listDataProductDomains() {
    return listDataProductDomains(null);
  }

  /**
   * Create new data product domain.
   *
   * Create new data product domain.
   *
   * @param createDataProductDomainOptions the {@link CreateDataProductDomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDomain}
   */
  public ServiceCall<DataProductDomain> createDataProductDomain(CreateDataProductDomainOptions createDataProductDomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDataProductDomainOptions,
      "createDataProductDomainOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDataProductDomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (createDataProductDomainOptions.linkToSubcontainers() != null) {
      builder.query("link_to_subcontainers", String.valueOf(createDataProductDomainOptions.linkToSubcontainers()));
    }
    final JsonObject contentJson = new JsonObject();
    contentJson.add("container", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.container()));
    if (createDataProductDomainOptions.trace() != null) {
      contentJson.addProperty("trace", createDataProductDomainOptions.trace());
    }
    if (createDataProductDomainOptions.errors() != null) {
      contentJson.add("errors", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.errors()));
    }
    if (createDataProductDomainOptions.name() != null) {
      contentJson.addProperty("name", createDataProductDomainOptions.name());
    }
    if (createDataProductDomainOptions.description() != null) {
      contentJson.addProperty("description", createDataProductDomainOptions.description());
    }
    if (createDataProductDomainOptions.id() != null) {
      contentJson.addProperty("id", createDataProductDomainOptions.id());
    }
    if (createDataProductDomainOptions.createdBy() != null) {
      contentJson.addProperty("created_by", createDataProductDomainOptions.createdBy());
    }
    if (createDataProductDomainOptions.lastUpdatedAt() != null) {
      contentJson.add("last_updated_at", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.lastUpdatedAt()));
    }
    if (createDataProductDomainOptions.lastUpdatedBy() != null) {
      contentJson.addProperty("last_updated_by", createDataProductDomainOptions.lastUpdatedBy());
    }
    if (createDataProductDomainOptions.memberRoles() != null) {
      contentJson.add("member_roles", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.memberRoles()));
    }
    if (createDataProductDomainOptions.xProperties() != null) {
      contentJson.add("properties", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.xProperties()));
    }
    if (createDataProductDomainOptions.subDomains() != null) {
      contentJson.add("sub_domains", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.subDomains()));
    }
    if (createDataProductDomainOptions.subContainer() != null) {
      contentJson.add("sub_container", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDataProductDomainOptions.subContainer()));
    }
    builder.bodyJson(contentJson);
    ResponseConverter<DataProductDomain> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDomain>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create data product subdomains for a specific domain identified by id.
   *
   * Create data product subdomains for a specific domain identified by id.
   *
   * @param createDataProductSubdomainOptions the {@link CreateDataProductSubdomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link InitializeSubDomain}
   */
  public ServiceCall<InitializeSubDomain> createDataProductSubdomain(CreateDataProductSubdomainOptions createDataProductSubdomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDataProductSubdomainOptions,
      "createDataProductSubdomainOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("domain_id", createDataProductSubdomainOptions.domainId());
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains/{domain_id}/subdomains", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDataProductSubdomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(createDataProductSubdomainOptions.containerId()));
    final JsonObject contentJson = new JsonObject();
    if (createDataProductSubdomainOptions.name() != null) {
      contentJson.addProperty("name", createDataProductSubdomainOptions.name());
    }
    if (createDataProductSubdomainOptions.id() != null) {
      contentJson.addProperty("id", createDataProductSubdomainOptions.id());
    }
    if (createDataProductSubdomainOptions.description() != null) {
      contentJson.addProperty("description", createDataProductSubdomainOptions.description());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<InitializeSubDomain> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<InitializeSubDomain>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve a data product domain or subdomain identified by id.
   *
   * Retrieve a data product domain or subdomain identified by id.
   *
   * @param getDomainOptions the {@link GetDomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDomain}
   */
  public ServiceCall<DataProductDomain> getDomain(GetDomainOptions getDomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDomainOptions,
      "getDomainOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("domain_id", getDomainOptions.domainId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains/{domain_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<DataProductDomain> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDomain>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a data product domain identified by id.
   *
   * Delete a data product domain identified by id.
   *
   * @param deleteDomainOptions the {@link DeleteDomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> deleteDomain(DeleteDomainOptions deleteDomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteDomainOptions,
      "deleteDomainOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("domain_id", deleteDomainOptions.domainId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains/{domain_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "deleteDomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update the data product domain identified by ID.
   *
   * Use this API to update the properties of a data product domain identified by a valid ID.
   *
   * Specify patch operations using http://jsonpatch.com/ syntax.
   *
   * Supported patch operations include:
   *
   * - Update the name of a data product domain
   * - Update the description of a data product domain
   * - Update the rov of a data product domain
   * - Provide a reason for the access revocation when removing members from a domain (`/revoke_reason`, max 5000
   * characters).
   *   The reason is only accepted together with a `remove` operation on `/rov` for a domain linked to a subcontainer,
   * and is
   *   recorded on the subscriptions that are revoked for the removed members.
   *
   * @param updateDataProductDomainOptions the {@link UpdateDataProductDomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductDomain}
   */
  public ServiceCall<DataProductDomain> updateDataProductDomain(UpdateDataProductDomainOptions updateDataProductDomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDataProductDomainOptions,
      "updateDataProductDomainOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("domain_id", updateDataProductDomainOptions.domainId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains/{domain_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDataProductDomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(updateDataProductDomainOptions.containerId()));
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDataProductDomainOptions.jsonPatchInstructions()), "application/json-patch+json");
    ResponseConverter<DataProductDomain> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductDomain>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve all contract templates in a domain by id.
   *
   * Retrieve all the contract templates tagged to the domain identified by id or any of it's subdomains.
   *
   * @param getContractTemplatesByDomainOptions the {@link GetContractTemplatesByDomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductVersionCollection}
   */
  public ServiceCall<DataProductVersionCollection> getContractTemplatesByDomain(GetContractTemplatesByDomainOptions getContractTemplatesByDomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getContractTemplatesByDomainOptions,
      "getContractTemplatesByDomainOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("domain_id", getContractTemplatesByDomainOptions.domainId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains/{domain_id}/contract_templates", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getContractTemplatesByDomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getContractTemplatesByDomainOptions.containerId()));
    ResponseConverter<DataProductVersionCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductVersionCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve all data products in a domain specified by id or any of it's subdomains.
   *
   * Retrieve all the data products tagged to the domain identified by id or any of it's subdomains.
   *
   * @param getDataProductByDomainOptions the {@link GetDataProductByDomainOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DataProductVersionCollection}
   */
  public ServiceCall<DataProductVersionCollection> getDataProductByDomain(GetDataProductByDomainOptions getDataProductByDomainOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDataProductByDomainOptions,
      "getDataProductByDomainOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("domain_id", getDataProductByDomainOptions.domainId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/domains/{domain_id}/data_products", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDataProductByDomain");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("container.id", String.valueOf(getDataProductByDomainOptions.containerId()));
    ResponseConverter<DataProductVersionCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DataProductVersionCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create a new Bucket.
   *
   * Use this API to create a new S3 Bucket on an AWS Hosting.
   *
   * @param createS3BucketOptions the {@link CreateS3BucketOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BucketResponse}
   */
  public ServiceCall<BucketResponse> createS3Bucket(CreateS3BucketOptions createS3BucketOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createS3BucketOptions,
      "createS3BucketOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/bucket"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createS3Bucket");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("is_shared", String.valueOf(createS3BucketOptions.isShared()));
    ResponseConverter<BucketResponse> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BucketResponse>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Validate the Bucket Existence.
   *
   * Use this API to validate the bucket existence on an AWS hosting.
   *
   * @param getS3BucketValidationOptions the {@link GetS3BucketValidationOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BucketValidationResponse}
   */
  public ServiceCall<BucketValidationResponse> getS3BucketValidation(GetS3BucketValidationOptions getS3BucketValidationOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getS3BucketValidationOptions,
      "getS3BucketValidationOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("bucket_name", getS3BucketValidationOptions.bucketName());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/bucket/validate/{bucket_name}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getS3BucketValidation");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<BucketValidationResponse> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BucketValidationResponse>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create a subscription to a data product.
   *
   * Use this API to subscribe to a data product.
   *
   * @param createSubscriptionOptions the {@link CreateSubscriptionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link SubscriptionResponse}
   */
  public ServiceCall<SubscriptionResponse> createSubscription(CreateSubscriptionOptions createSubscriptionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createSubscriptionOptions,
      "createSubscriptionOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/subscriptions"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createSubscription");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    final JsonObject contentJson = new JsonObject();
    if (createSubscriptionOptions.name() != null) {
      contentJson.addProperty("name", createSubscriptionOptions.name());
    }
    if (createSubscriptionOptions.description() != null) {
      contentJson.addProperty("description", createSubscriptionOptions.description());
    }
    if (createSubscriptionOptions.dataProductVersionId() != null) {
      contentJson.addProperty("data_product_version_id", createSubscriptionOptions.dataProductVersionId());
    }
    if (createSubscriptionOptions.businessJustification() != null) {
      contentJson.addProperty("business_justification", createSubscriptionOptions.businessJustification());
    }
    if (createSubscriptionOptions.itemProperties() != null) {
      contentJson.add("item_properties", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createSubscriptionOptions.itemProperties()));
    }
    if (createSubscriptionOptions.state() != null) {
      contentJson.addProperty("state", createSubscriptionOptions.state());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<SubscriptionResponse> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<SubscriptionResponse>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create a subscription to a data product.
   *
   * Use this API to subscribe to a data product.
   *
   * @return a {@link ServiceCall} with a result of type {@link SubscriptionResponse}
   */
  public ServiceCall<SubscriptionResponse> createSubscription() {
    return createSubscription(null);
  }

  /**
   * Update subscription item status.
   *
   * Use this API to update the status of a subscription item for external delivery methods.
   *
   * @param updateSubscriptionItemOptions the {@link UpdateSubscriptionItemOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ErrorModelResource}
   */
  public ServiceCall<ErrorModelResource> updateSubscriptionItem(UpdateSubscriptionItemOptions updateSubscriptionItemOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateSubscriptionItemOptions,
      "updateSubscriptionItemOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("subscription_id", updateSubscriptionItemOptions.subscriptionId());
    pathParamsMap.put("item_id", updateSubscriptionItemOptions.itemId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/subscriptions/{subscription_id}/items/{item_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateSubscriptionItem");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateSubscriptionItemOptions.jsonPatchOperation()), "application/json-patch+json");
    ResponseConverter<ErrorModelResource> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ErrorModelResource>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Access revoke status of the subscriptions against the data product release id.
   *
   * Retrieves the status of revoke access requests.
   *
   * @param getRevokeAccessProcessStateOptions the {@link GetRevokeAccessProcessStateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link RevokeAccessStateResponse}
   */
  public ServiceCall<RevokeAccessStateResponse> getRevokeAccessProcessState(GetRevokeAccessProcessStateOptions getRevokeAccessProcessStateOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getRevokeAccessProcessStateOptions,
      "getRevokeAccessProcessStateOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/data_product_revoke_access/job_runs"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getRevokeAccessProcessState");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("release_id", String.valueOf(getRevokeAccessProcessStateOptions.releaseId()));
    if (getRevokeAccessProcessStateOptions.limit() != null) {
      builder.query("limit", String.valueOf(getRevokeAccessProcessStateOptions.limit()));
    }
    if (getRevokeAccessProcessStateOptions.start() != null) {
      builder.query("start", String.valueOf(getRevokeAccessProcessStateOptions.start()));
    }
    ResponseConverter<RevokeAccessStateResponse> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<RevokeAccessStateResponse>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List delivery methods.
   *
   * Returns all available delivery methods with enablement status.
   *
   * @param listDeliveryMethodsOptions the {@link ListDeliveryMethodsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodResCollection}
   */
  public ServiceCall<DeliveryMethodResCollection> listDeliveryMethods(ListDeliveryMethodsOptions listDeliveryMethodsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(listDeliveryMethodsOptions,
      "listDeliveryMethodsOptions cannot be null");
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/delivery_method"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "listDeliveryMethods");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("catalog_id", String.valueOf(listDeliveryMethodsOptions.catalogId()));
    ResponseConverter<DeliveryMethodResCollection> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeliveryMethodResCollection>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create a new delivery method.
   *
   * Creates a new delivery method with provided configurations.
   *
   * @param createDeliveryMethodOptions the {@link CreateDeliveryMethodOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodRes}
   */
  public ServiceCall<DeliveryMethodRes> createDeliveryMethod(CreateDeliveryMethodOptions createDeliveryMethodOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(createDeliveryMethodOptions,
      "createDeliveryMethodOptions cannot be null");
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/delivery_method"));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "createDeliveryMethod");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("catalog_id", String.valueOf(createDeliveryMethodOptions.catalogId()));
    final JsonObject contentJson = new JsonObject();
    contentJson.addProperty("name", createDeliveryMethodOptions.name());
    contentJson.addProperty("resource_key", createDeliveryMethodOptions.resourceKey());
    contentJson.addProperty("description", createDeliveryMethodOptions.description());
    contentJson.addProperty("status", createDeliveryMethodOptions.status());
    contentJson.add("container", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.container()));
    if (createDeliveryMethodOptions.supportedAssetTypes() != null) {
      contentJson.add("supported_asset_types", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.supportedAssetTypes()));
    }
    if (createDeliveryMethodOptions.supportedAuthMethods() != null) {
      contentJson.add("supported_auth_methods", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.supportedAuthMethods()));
    }
    if (createDeliveryMethodOptions.supportedAuthMethodsCpd() != null) {
      contentJson.add("supported_auth_methods_cpd", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.supportedAuthMethodsCpd()));
    }
    if (createDeliveryMethodOptions.supportedDataSources() != null) {
      contentJson.add("supported_data_sources", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.supportedDataSources()));
    }
    if (createDeliveryMethodOptions.supportsRedelivery() != null) {
      contentJson.addProperty("supports_redelivery", createDeliveryMethodOptions.supportsRedelivery());
    }
    if (createDeliveryMethodOptions.isRestricted() != null) {
      contentJson.addProperty("is_restricted", createDeliveryMethodOptions.isRestricted());
    }
    if (createDeliveryMethodOptions.supportsRetryOnFailure() != null) {
      contentJson.addProperty("supports_retry_on_failure", createDeliveryMethodOptions.supportsRetryOnFailure());
    }
    if (createDeliveryMethodOptions.supportsRevokeAccess() != null) {
      contentJson.addProperty("supports_revoke_access", createDeliveryMethodOptions.supportsRevokeAccess());
    }
    if (createDeliveryMethodOptions.supportsColumnSelection() != null) {
      contentJson.addProperty("supports_column_selection", createDeliveryMethodOptions.supportsColumnSelection());
    }
    if (createDeliveryMethodOptions.supportsAddToProject() != null) {
      contentJson.addProperty("supports_add_to_project", createDeliveryMethodOptions.supportsAddToProject());
    }
    if (createDeliveryMethodOptions.producerInput() != null) {
      contentJson.add("producer_input", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.producerInput()));
    }
    if (createDeliveryMethodOptions.consumerInput() != null) {
      contentJson.add("consumer_input", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.consumerInput()));
    }
    if (createDeliveryMethodOptions.outputFormat() != null) {
      contentJson.add("output_format", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.outputFormat()));
    }
    if (createDeliveryMethodOptions.autoMarkDelivered() != null) {
      contentJson.addProperty("auto_mark_delivered", createDeliveryMethodOptions.autoMarkDelivered());
    }
    if (createDeliveryMethodOptions.deliveryUsesFunctionalCredentials() != null) {
      contentJson.addProperty("delivery_uses_functional_credentials", createDeliveryMethodOptions.deliveryUsesFunctionalCredentials());
    }
    if (createDeliveryMethodOptions.dataSourceProperties() != null) {
      contentJson.add("data_source_properties", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.dataSourceProperties()));
    }
    if (createDeliveryMethodOptions.deliveryOutput() != null) {
      contentJson.add("delivery_output", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(createDeliveryMethodOptions.deliveryOutput()));
    }
    builder.bodyJson(contentJson);
    ResponseConverter<DeliveryMethodRes> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeliveryMethodRes>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Retrieve delivery method.
   *
   * Retrieve a specific delivery method by its ID.
   *
   * @param getDeliveryMethodOptions the {@link GetDeliveryMethodOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodRes}
   */
  public ServiceCall<DeliveryMethodRes> getDeliveryMethod(GetDeliveryMethodOptions getDeliveryMethodOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getDeliveryMethodOptions,
      "getDeliveryMethodOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("delivery_method_id", getDeliveryMethodOptions.deliveryMethodId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/delivery_method/{delivery_method_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "getDeliveryMethod");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("catalog_id", String.valueOf(getDeliveryMethodOptions.catalogId()));
    ResponseConverter<DeliveryMethodRes> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeliveryMethodRes>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete delivery method.
   *
   * Delete external delivery method by its ID.
   *
   * @param deleteDeliveryMethodOptions the {@link DeleteDeliveryMethodOptions} containing the options for the call
   * @return a {@link ServiceCall} with a void result
   */
  public ServiceCall<Void> deleteDeliveryMethod(DeleteDeliveryMethodOptions deleteDeliveryMethodOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteDeliveryMethodOptions,
      "deleteDeliveryMethodOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("delivery_method_id", deleteDeliveryMethodOptions.deliveryMethodId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/delivery_method/{delivery_method_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "deleteDeliveryMethod");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.query("catalog_id", String.valueOf(deleteDeliveryMethodOptions.catalogId()));
    ResponseConverter<Void> responseConverter = ResponseConverterUtils.getVoid();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update a delivery method.
   *
   * Update the delivery method identified by ID. Allows partial updates to delivery method configuration including
   * status (enable/disable), configuration settings, and localization.
   *
   * @param updateDeliveryMethodOptions the {@link UpdateDeliveryMethodOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeliveryMethodRes}
   */
  public ServiceCall<DeliveryMethodRes> updateDeliveryMethod(UpdateDeliveryMethodOptions updateDeliveryMethodOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateDeliveryMethodOptions,
      "updateDeliveryMethodOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("delivery_method_id", updateDeliveryMethodOptions.deliveryMethodId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/data_product_exchange/v1/delivery_method/{delivery_method_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("dph", "v1", "updateDeliveryMethod");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("catalog_id", String.valueOf(updateDeliveryMethodOptions.catalogId()));
    builder.bodyContent(com.ibm.cloud.sdk.core.util.GsonSingleton.getGsonWithoutPrettyPrinting().toJson(updateDeliveryMethodOptions.jsonPatchOperation()), "application/json-patch+json");
    ResponseConverter<DeliveryMethodRes> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeliveryMethodRes>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

}
