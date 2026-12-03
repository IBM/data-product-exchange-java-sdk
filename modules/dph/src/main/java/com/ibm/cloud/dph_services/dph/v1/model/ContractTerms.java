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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Defines the complete structure of a contract terms.
 */
public class ContractTerms extends GenericModel {

  protected AssetReference asset;
  protected String id;
  protected List<ContractTermsDocument> documents;
  @SerializedName("error_msg")
  protected String errorMsg;
  protected Overview overview;
  protected Description description;
  protected ContractTermsTeam team;
  protected List<Roles> roles;
  protected Pricing price;
  protected ContractTemplateSLA sla;
  protected List<ContractTemplateSupportAndCommunication> support;
  @SerializedName("custom_properties")
  protected List<ContractTemplateCustomProperty> customProperties;
  @SerializedName("contract_test")
  protected List<DataContractDQTestResult> contractTest;
  protected List<ContractServer> servers;
  protected List<ContractSchema> schema;
  @SerializedName("data_contract_id")
  protected String dataContractId;

  /**
   * Builder.
   */
  public static class Builder {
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

    /**
     * Instantiates a new Builder from an existing ContractTerms instance.
     *
     * @param contractTerms the instance to initialize the Builder with
     */
    private Builder(ContractTerms contractTerms) {
      this.asset = contractTerms.asset;
      this.id = contractTerms.id;
      this.documents = contractTerms.documents;
      this.errorMsg = contractTerms.errorMsg;
      this.overview = contractTerms.overview;
      this.description = contractTerms.description;
      this.team = contractTerms.team;
      this.roles = contractTerms.roles;
      this.price = contractTerms.price;
      this.sla = contractTerms.sla;
      this.support = contractTerms.support;
      this.customProperties = contractTerms.customProperties;
      this.contractTest = contractTerms.contractTest;
      this.servers = contractTerms.servers;
      this.schema = contractTerms.schema;
      this.dataContractId = contractTerms.dataContractId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a ContractTerms.
     *
     * @return the new ContractTerms instance
     */
    public ContractTerms build() {
      return new ContractTerms(this);
    }

    /**
     * Adds a new element to documents.
     *
     * @param documents the new element to be added
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * Set the asset.
     *
     * @param asset the asset
     * @return the ContractTerms builder
     */
    public Builder asset(AssetReference asset) {
      this.asset = asset;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
     */
    public Builder documents(List<ContractTermsDocument> documents) {
      this.documents = documents;
      return this;
    }

    /**
     * Set the errorMsg.
     *
     * @param errorMsg the errorMsg
     * @return the ContractTerms builder
     */
    public Builder errorMsg(String errorMsg) {
      this.errorMsg = errorMsg;
      return this;
    }

    /**
     * Set the overview.
     *
     * @param overview the overview
     * @return the ContractTerms builder
     */
    public Builder overview(Overview overview) {
      this.overview = overview;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the ContractTerms builder
     */
    public Builder description(Description description) {
      this.description = description;
      return this;
    }

    /**
     * Set the team.
     *
     * @param team the team
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
     */
    public Builder roles(List<Roles> roles) {
      this.roles = roles;
      return this;
    }

    /**
     * Set the price.
     *
     * @param price the price
     * @return the ContractTerms builder
     */
    public Builder price(Pricing price) {
      this.price = price;
      return this;
    }

    /**
     * Set the sla.
     *
     * @param sla the sla
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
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
     * @return the ContractTerms builder
     */
    public Builder schema(List<ContractSchema> schema) {
      this.schema = schema;
      return this;
    }

    /**
     * Set the dataContractId.
     *
     * @param dataContractId the dataContractId
     * @return the ContractTerms builder
     */
    public Builder dataContractId(String dataContractId) {
      this.dataContractId = dataContractId;
      return this;
    }
  }

  protected ContractTerms() { }

  protected ContractTerms(Builder builder) {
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
  }

  /**
   * New builder.
   *
   * @return a ContractTerms builder
   */
  public Builder newBuilder() {
    return new Builder(this);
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
}

