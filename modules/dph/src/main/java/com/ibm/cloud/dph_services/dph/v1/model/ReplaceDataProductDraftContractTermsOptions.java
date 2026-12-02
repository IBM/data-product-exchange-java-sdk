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

import java.util.ArrayList;
import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The replaceDataProductDraftContractTerms options.
 */
public class ReplaceDataProductDraftContractTermsOptions extends GenericModel {

  protected String dataProductId;
  protected String draftId;
  protected String contractTermsId;
  protected AssetReference asset;
  protected String id;
  protected List<ContractTermsDocument> documents;
  protected String errorMsg;
  protected Overview overview;
  protected Description description;
  protected ContractTermsTeam team;
  protected List<Roles> roles;
  protected Pricing price;
  protected ContractTemplateSLA sla;
  protected List<ContractTemplateSupportAndCommunication> support;
  protected List<ContractTemplateCustomProperty> customProperties;
  protected List<DataContractDQTestResult> contractTest;
  protected List<ContractServer> servers;
  protected List<ContractSchema> schema;
  protected String dataContractId;
  protected Boolean retainDocuments;
  protected Boolean retainServers;
  protected Boolean retainSchema;
  protected Boolean retainDomain;

  /**
   * Builder.
   */
  public static class Builder {
    private String dataProductId;
    private String draftId;
    private String contractTermsId;
    private AssetReference asset;
    private String id;
    private List<ContractTermsDocument> documents;
    private String errorMsg;
    private Overview overview;
    private Description description;
    private ContractTermsTeam team;
    private List<Roles> roles;
    private Pricing price;
    private ContractTemplateSLA sla;
    private List<ContractTemplateSupportAndCommunication> support;
    private List<ContractTemplateCustomProperty> customProperties;
    private List<DataContractDQTestResult> contractTest;
    private List<ContractServer> servers;
    private List<ContractSchema> schema;
    private String dataContractId;
    private Boolean retainDocuments;
    private Boolean retainServers;
    private Boolean retainSchema;
    private Boolean retainDomain;

    /**
     * Instantiates a new Builder from an existing ReplaceDataProductDraftContractTermsOptions instance.
     *
     * @param replaceDataProductDraftContractTermsOptions the instance to initialize the Builder with
     */
    private Builder(ReplaceDataProductDraftContractTermsOptions replaceDataProductDraftContractTermsOptions) {
      this.dataProductId = replaceDataProductDraftContractTermsOptions.dataProductId;
      this.draftId = replaceDataProductDraftContractTermsOptions.draftId;
      this.contractTermsId = replaceDataProductDraftContractTermsOptions.contractTermsId;
      this.asset = replaceDataProductDraftContractTermsOptions.asset;
      this.id = replaceDataProductDraftContractTermsOptions.id;
      this.documents = replaceDataProductDraftContractTermsOptions.documents;
      this.errorMsg = replaceDataProductDraftContractTermsOptions.errorMsg;
      this.overview = replaceDataProductDraftContractTermsOptions.overview;
      this.description = replaceDataProductDraftContractTermsOptions.description;
      this.team = replaceDataProductDraftContractTermsOptions.team;
      this.roles = replaceDataProductDraftContractTermsOptions.roles;
      this.price = replaceDataProductDraftContractTermsOptions.price;
      this.sla = replaceDataProductDraftContractTermsOptions.sla;
      this.support = replaceDataProductDraftContractTermsOptions.support;
      this.customProperties = replaceDataProductDraftContractTermsOptions.customProperties;
      this.contractTest = replaceDataProductDraftContractTermsOptions.contractTest;
      this.servers = replaceDataProductDraftContractTermsOptions.servers;
      this.schema = replaceDataProductDraftContractTermsOptions.schema;
      this.dataContractId = replaceDataProductDraftContractTermsOptions.dataContractId;
      this.retainDocuments = replaceDataProductDraftContractTermsOptions.retainDocuments;
      this.retainServers = replaceDataProductDraftContractTermsOptions.retainServers;
      this.retainSchema = replaceDataProductDraftContractTermsOptions.retainSchema;
      this.retainDomain = replaceDataProductDraftContractTermsOptions.retainDomain;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param dataProductId the dataProductId
     * @param draftId the draftId
     * @param contractTermsId the contractTermsId
     */
    public Builder(String dataProductId, String draftId, String contractTermsId) {
      this.dataProductId = dataProductId;
      this.draftId = draftId;
      this.contractTermsId = contractTermsId;
    }

    /**
     * Builds a ReplaceDataProductDraftContractTermsOptions.
     *
     * @return the new ReplaceDataProductDraftContractTermsOptions instance
     */
    public ReplaceDataProductDraftContractTermsOptions build() {
      return new ReplaceDataProductDraftContractTermsOptions(this);
    }

    /**
     * Adds a new element to documents.
     *
     * @param documents the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addDocuments(ContractTermsDocument documents) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(documents,
        "documents cannot be null");
      if (this.documents == null) {
        this.documents = new ArrayList<ContractTermsDocument>();
      }
      this.documents.add(documents);
      return this;
    }

    /**
     * Adds a new element to roles.
     *
     * @param roles the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addRoles(Roles roles) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(roles,
        "roles cannot be null");
      if (this.roles == null) {
        this.roles = new ArrayList<Roles>();
      }
      this.roles.add(roles);
      return this;
    }

    /**
     * Adds a new element to support.
     *
     * @param support the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addSupport(ContractTemplateSupportAndCommunication support) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(support,
        "support cannot be null");
      if (this.support == null) {
        this.support = new ArrayList<ContractTemplateSupportAndCommunication>();
      }
      this.support.add(support);
      return this;
    }

    /**
     * Adds a new element to customProperties.
     *
     * @param customProperties the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addCustomProperties(ContractTemplateCustomProperty customProperties) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(customProperties,
        "customProperties cannot be null");
      if (this.customProperties == null) {
        this.customProperties = new ArrayList<ContractTemplateCustomProperty>();
      }
      this.customProperties.add(customProperties);
      return this;
    }

    /**
     * Adds a new element to contractTest.
     *
     * @param contractTest the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addContractTest(DataContractDQTestResult contractTest) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(contractTest,
        "contractTest cannot be null");
      if (this.contractTest == null) {
        this.contractTest = new ArrayList<DataContractDQTestResult>();
      }
      this.contractTest.add(contractTest);
      return this;
    }

    /**
     * Adds a new element to servers.
     *
     * @param servers the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addServers(ContractServer servers) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(servers,
        "servers cannot be null");
      if (this.servers == null) {
        this.servers = new ArrayList<ContractServer>();
      }
      this.servers.add(servers);
      return this;
    }

    /**
     * Adds a new element to schema.
     *
     * @param schema the new element to be added
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder addSchema(ContractSchema schema) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(schema,
        "schema cannot be null");
      if (this.schema == null) {
        this.schema = new ArrayList<ContractSchema>();
      }
      this.schema.add(schema);
      return this;
    }

    /**
     * Set the dataProductId.
     *
     * @param dataProductId the dataProductId
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder dataProductId(String dataProductId) {
      this.dataProductId = dataProductId;
      return this;
    }

    /**
     * Set the draftId.
     *
     * @param draftId the draftId
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder draftId(String draftId) {
      this.draftId = draftId;
      return this;
    }

    /**
     * Set the contractTermsId.
     *
     * @param contractTermsId the contractTermsId
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder contractTermsId(String contractTermsId) {
      this.contractTermsId = contractTermsId;
      return this;
    }

    /**
     * Set the asset.
     *
     * @param asset the asset
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder asset(AssetReference asset) {
      this.asset = asset;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the documents.
     * Existing documents will be replaced.
     *
     * @param documents the documents
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder documents(List<ContractTermsDocument> documents) {
      this.documents = documents;
      return this;
    }

    /**
     * Set the errorMsg.
     *
     * @param errorMsg the errorMsg
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder errorMsg(String errorMsg) {
      this.errorMsg = errorMsg;
      return this;
    }

    /**
     * Set the overview.
     *
     * @param overview the overview
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder overview(Overview overview) {
      this.overview = overview;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder description(Description description) {
      this.description = description;
      return this;
    }

    /**
     * Set the team.
     *
     * @param team the team
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder team(ContractTermsTeam team) {
      this.team = team;
      return this;
    }

    /**
     * Set the roles.
     * Existing roles will be replaced.
     *
     * @param roles the roles
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder roles(List<Roles> roles) {
      this.roles = roles;
      return this;
    }

    /**
     * Set the price.
     *
     * @param price the price
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder price(Pricing price) {
      this.price = price;
      return this;
    }

    /**
     * Set the sla.
     *
     * @param sla the sla
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder sla(ContractTemplateSLA sla) {
      this.sla = sla;
      return this;
    }

    /**
     * Set the support.
     * Existing support will be replaced.
     *
     * @param support the support
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder support(List<ContractTemplateSupportAndCommunication> support) {
      this.support = support;
      return this;
    }

    /**
     * Set the customProperties.
     * Existing customProperties will be replaced.
     *
     * @param customProperties the customProperties
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder customProperties(List<ContractTemplateCustomProperty> customProperties) {
      this.customProperties = customProperties;
      return this;
    }

    /**
     * Set the contractTest.
     * Existing contractTest will be replaced.
     *
     * @param contractTest the contractTest
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder contractTest(List<DataContractDQTestResult> contractTest) {
      this.contractTest = contractTest;
      return this;
    }

    /**
     * Set the servers.
     * Existing servers will be replaced.
     *
     * @param servers the servers
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder servers(List<ContractServer> servers) {
      this.servers = servers;
      return this;
    }

    /**
     * Set the schema.
     * Existing schema will be replaced.
     *
     * @param schema the schema
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder schema(List<ContractSchema> schema) {
      this.schema = schema;
      return this;
    }

    /**
     * Set the dataContractId.
     *
     * @param dataContractId the dataContractId
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder dataContractId(String dataContractId) {
      this.dataContractId = dataContractId;
      return this;
    }

    /**
     * Set the retainDocuments.
     *
     * @param retainDocuments the retainDocuments
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder retainDocuments(Boolean retainDocuments) {
      this.retainDocuments = retainDocuments;
      return this;
    }

    /**
     * Set the retainServers.
     *
     * @param retainServers the retainServers
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder retainServers(Boolean retainServers) {
      this.retainServers = retainServers;
      return this;
    }

    /**
     * Set the retainSchema.
     *
     * @param retainSchema the retainSchema
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder retainSchema(Boolean retainSchema) {
      this.retainSchema = retainSchema;
      return this;
    }

    /**
     * Set the retainDomain.
     *
     * @param retainDomain the retainDomain
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder retainDomain(Boolean retainDomain) {
      this.retainDomain = retainDomain;
      return this;
    }

    /**
     * Set the contractTerms.
     *
     * @param contractTerms the contractTerms
     * @return the ReplaceDataProductDraftContractTermsOptions builder
     */
    public Builder contractTerms(ContractTerms contractTerms) {
      this.asset = contractTerms.asset();
      this.id = contractTerms.id();
      this.documents = contractTerms.documents();
      this.errorMsg = contractTerms.errorMsg();
      this.overview = contractTerms.overview();
      this.description = contractTerms.description();
      this.team = contractTerms.team();
      this.roles = contractTerms.roles();
      this.price = contractTerms.price();
      this.sla = contractTerms.sla();
      this.support = contractTerms.support();
      this.customProperties = contractTerms.customProperties();
      this.contractTest = contractTerms.contractTest();
      this.servers = contractTerms.servers();
      this.schema = contractTerms.schema();
      this.dataContractId = contractTerms.dataContractId();
      return this;
    }
  }

  protected ReplaceDataProductDraftContractTermsOptions() { }

  protected ReplaceDataProductDraftContractTermsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.dataProductId,
      "dataProductId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.draftId,
      "draftId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.contractTermsId,
      "contractTermsId cannot be empty");
    dataProductId = builder.dataProductId;
    draftId = builder.draftId;
    contractTermsId = builder.contractTermsId;
    asset = builder.asset;
    id = builder.id;
    documents = builder.documents;
    errorMsg = builder.errorMsg;
    overview = builder.overview;
    description = builder.description;
    team = builder.team;
    roles = builder.roles;
    price = builder.price;
    sla = builder.sla;
    support = builder.support;
    customProperties = builder.customProperties;
    contractTest = builder.contractTest;
    servers = builder.servers;
    schema = builder.schema;
    dataContractId = builder.dataContractId;
    retainDocuments = builder.retainDocuments;
    retainServers = builder.retainServers;
    retainSchema = builder.retainSchema;
    retainDomain = builder.retainDomain;
  }

  /**
   * New builder.
   *
   * @return a ReplaceDataProductDraftContractTermsOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the dataProductId.
   *
   * Data product ID. Use '-' to skip specifying the data product ID explicitly.
   *
   * @return the dataProductId
   */
  public String dataProductId() {
    return dataProductId;
  }

  /**
   * Gets the draftId.
   *
   * Data product draft id.
   *
   * @return the draftId
   */
  public String draftId() {
    return draftId;
  }

  /**
   * Gets the contractTermsId.
   *
   * Contract terms id.
   *
   * @return the contractTermsId
   */
  public String contractTermsId() {
    return contractTermsId;
  }

  /**
   * Gets the asset.
   *
   * The reference schema for a asset in a container.
   *
   * @return the asset
   */
  public AssetReference asset() {
    return asset;
  }

  /**
   * Gets the id.
   *
   * ID of the contract terms.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the documents.
   *
   * Collection of contract terms documents.
   *
   * @return the documents
   */
  public List<ContractTermsDocument> documents() {
    return documents;
  }

  /**
   * Gets the errorMsg.
   *
   * An error message, if existing, relating to the contract terms.
   *
   * @return the errorMsg
   */
  public String errorMsg() {
    return errorMsg;
  }

  /**
   * Gets the overview.
   *
   * Overview details of a data contract.
   *
   * @return the overview
   */
  public Overview overview() {
    return overview;
  }

  /**
   * Gets the description.
   *
   * Description details of a data contract.
   *
   * @return the description
   */
  public Description description() {
    return description;
  }

  /**
   * Gets the team.
   *
   * Represents a team with members and their roles in the contract.
   *
   * @return the team
   */
  public ContractTermsTeam team() {
    return team;
  }

  /**
   * Gets the roles.
   *
   * List of roles associated with the contract.
   *
   * @return the roles
   */
  public List<Roles> roles() {
    return roles;
  }

  /**
   * Gets the price.
   *
   * Represents the pricing details of the contract.
   *
   * @return the price
   */
  public Pricing price() {
    return price;
  }

  /**
   * Gets the sla.
   *
   * Represents the SLA details of the contract.
   *
   * @return the sla
   */
  public ContractTemplateSLA sla() {
    return sla;
  }

  /**
   * Gets the support.
   *
   * Support and communication details for the contract.
   *
   * @return the support
   */
  public List<ContractTemplateSupportAndCommunication> support() {
    return support;
  }

  /**
   * Gets the customProperties.
   *
   * Custom properties that are not part of the standard contract.
   *
   * @return the customProperties
   */
  public List<ContractTemplateCustomProperty> customProperties() {
    return customProperties;
  }

  /**
   * Gets the contractTest.
   *
   * Test result and metadata for this contract.
   *
   * @return the contractTest
   */
  public List<DataContractDQTestResult> contractTest() {
    return contractTest;
  }

  /**
   * Gets the servers.
   *
   * List of server definitions.
   *
   * @return the servers
   */
  public List<ContractServer> servers() {
    return servers;
  }

  /**
   * Gets the schema.
   *
   * Schema details of the data asset.
   *
   * @return the schema
   */
  public List<ContractSchema> schema() {
    return schema;
  }

  /**
   * Gets the dataContractId.
   *
   * The contract ID for Contract asset created in Data Quality API.
   *
   * @return the dataContractId
   */
  public String dataContractId() {
    return dataContractId;
  }

  /**
   * Gets the retainDocuments.
   *
   * When true (default), the existing contract documents are retained and the incoming documents field is ignored. Set
   * to false to replace documents with the value supplied in the request body.
   *
   * @return the retainDocuments
   */
  public Boolean retainDocuments() {
    return retainDocuments;
  }

  /**
   * Gets the retainServers.
   *
   * When false (default), the existing auto-generated servers list is replaced by the value supplied in the request
   * body. Set to true to preserve the stored servers regardless of what is supplied.
   *
   * @return the retainServers
   */
  public Boolean retainServers() {
    return retainServers;
  }

  /**
   * Gets the retainSchema.
   *
   * When false (default), the existing auto-generated schema list is replaced by the value supplied in the request
   * body. Set to true to preserve the stored schema regardless of what is supplied.
   *
   * @return the retainSchema
   */
  public Boolean retainSchema() {
    return retainSchema;
  }

  /**
   * Gets the retainDomain.
   *
   * When true (default), the domain inside the overview section is preserved from the stored contract terms. Set to
   * false to allow the incoming domain value to be applied as-is.
   *
   * @return the retainDomain
   */
  public Boolean retainDomain() {
    return retainDomain;
  }
}

