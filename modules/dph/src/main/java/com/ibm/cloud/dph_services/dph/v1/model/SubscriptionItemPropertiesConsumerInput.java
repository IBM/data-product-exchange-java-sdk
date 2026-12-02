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
import java.util.Map;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Consumer input properties for subscription.
 */
public class SubscriptionItemPropertiesConsumerInput extends GenericModel {

  /**
   * Optional for data extract delivery methods.
   */
  public interface Format {
    /** avro. */
    String AVRO = "avro";
    /** csv. */
    String CSV = "csv";
    /** delimited. */
    String DELIMITED = "delimited";
    /** excel. */
    String EXCEL = "excel";
    /** json. */
    String JSON = "json";
    /** parquet. */
    String PARQUET = "parquet";
    /** orc. */
    String ORC = "orc";
    /** sav. */
    String SAV = "sav";
    /** xml. */
    String XML = "xml";
  }

  @SerializedName("query_values")
  protected List<QueryValue> queryValues;
  protected String format;
  protected String catalog;
  protected String schema;
  protected String table;
  @SerializedName("target_connection")
  protected SubscriptionConnection targetConnection;
  @SerializedName("source_connection")
  protected SubscriptionConnection sourceConnection;
  protected List<EngineDetailsModel> engines;
  @SerializedName("columns_input")
  protected List<ColumnInput> columnsInput;
  @SerializedName("dynamic_properties")
  protected Map<String, Object> dynamicProperties;

  /**
   * Builder.
   */
  public static class Builder {
    private List<QueryValue> queryValues;
    private String format;
    private String catalog;
    private String schema;
    private String table;
    private SubscriptionConnection targetConnection;
    private SubscriptionConnection sourceConnection;
    private List<EngineDetailsModel> engines;
    private List<ColumnInput> columnsInput;
    private Map<String, Object> dynamicProperties;

    /**
     * Instantiates a new Builder from an existing SubscriptionItemPropertiesConsumerInput instance.
     *
     * @param subscriptionItemPropertiesConsumerInput the instance to initialize the Builder with
     */
    private Builder(SubscriptionItemPropertiesConsumerInput subscriptionItemPropertiesConsumerInput) {
      this.queryValues = subscriptionItemPropertiesConsumerInput.queryValues;
      this.format = subscriptionItemPropertiesConsumerInput.format;
      this.catalog = subscriptionItemPropertiesConsumerInput.catalog;
      this.schema = subscriptionItemPropertiesConsumerInput.schema;
      this.table = subscriptionItemPropertiesConsumerInput.table;
      this.targetConnection = subscriptionItemPropertiesConsumerInput.targetConnection;
      this.sourceConnection = subscriptionItemPropertiesConsumerInput.sourceConnection;
      this.engines = subscriptionItemPropertiesConsumerInput.engines;
      this.columnsInput = subscriptionItemPropertiesConsumerInput.columnsInput;
      this.dynamicProperties = subscriptionItemPropertiesConsumerInput.dynamicProperties;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param format the format
     */
    public Builder(String format) {
      this.format = format;
    }

    /**
     * Builds a SubscriptionItemPropertiesConsumerInput.
     *
     * @return the new SubscriptionItemPropertiesConsumerInput instance
     */
    public SubscriptionItemPropertiesConsumerInput build() {
      return new SubscriptionItemPropertiesConsumerInput(this);
    }

    /**
     * Adds a new element to queryValues.
     *
     * @param queryValues the new element to be added
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder addQueryValues(QueryValue queryValues) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(queryValues,
        "queryValues cannot be null");
      if (this.queryValues == null) {
        this.queryValues = new ArrayList<QueryValue>();
      }
      this.queryValues.add(queryValues);
      return this;
    }

    /**
     * Adds a new element to engines.
     *
     * @param engines the new element to be added
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder addEngines(EngineDetailsModel engines) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(engines,
        "engines cannot be null");
      if (this.engines == null) {
        this.engines = new ArrayList<EngineDetailsModel>();
      }
      this.engines.add(engines);
      return this;
    }

    /**
     * Adds a new element to columnsInput.
     *
     * @param columnsInput the new element to be added
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder addColumnsInput(ColumnInput columnsInput) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(columnsInput,
        "columnsInput cannot be null");
      if (this.columnsInput == null) {
        this.columnsInput = new ArrayList<ColumnInput>();
      }
      this.columnsInput.add(columnsInput);
      return this;
    }

    /**
     * Set the queryValues.
     * Existing queryValues will be replaced.
     *
     * @param queryValues the queryValues
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder queryValues(List<QueryValue> queryValues) {
      this.queryValues = queryValues;
      return this;
    }

    /**
     * Set the format.
     *
     * @param format the format
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder format(String format) {
      this.format = format;
      return this;
    }

    /**
     * Set the catalog.
     *
     * @param catalog the catalog
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder catalog(String catalog) {
      this.catalog = catalog;
      return this;
    }

    /**
     * Set the schema.
     *
     * @param schema the schema
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder schema(String schema) {
      this.schema = schema;
      return this;
    }

    /**
     * Set the table.
     *
     * @param table the table
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder table(String table) {
      this.table = table;
      return this;
    }

    /**
     * Set the targetConnection.
     *
     * @param targetConnection the targetConnection
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder targetConnection(SubscriptionConnection targetConnection) {
      this.targetConnection = targetConnection;
      return this;
    }

    /**
     * Set the sourceConnection.
     *
     * @param sourceConnection the sourceConnection
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder sourceConnection(SubscriptionConnection sourceConnection) {
      this.sourceConnection = sourceConnection;
      return this;
    }

    /**
     * Set the engines.
     * Existing engines will be replaced.
     *
     * @param engines the engines
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder engines(List<EngineDetailsModel> engines) {
      this.engines = engines;
      return this;
    }

    /**
     * Set the columnsInput.
     * Existing columnsInput will be replaced.
     *
     * @param columnsInput the columnsInput
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder columnsInput(List<ColumnInput> columnsInput) {
      this.columnsInput = columnsInput;
      return this;
    }

    /**
     * Set the dynamicProperties.
     *
     * @param dynamicProperties the dynamicProperties
     * @return the SubscriptionItemPropertiesConsumerInput builder
     */
    public Builder dynamicProperties(Map<String, Object> dynamicProperties) {
      this.dynamicProperties = dynamicProperties;
      return this;
    }
  }

  protected SubscriptionItemPropertiesConsumerInput() { }

  protected SubscriptionItemPropertiesConsumerInput(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.format,
      "format cannot be null");
    queryValues = builder.queryValues;
    format = builder.format;
    catalog = builder.catalog;
    schema = builder.schema;
    table = builder.table;
    targetConnection = builder.targetConnection;
    sourceConnection = builder.sourceConnection;
    engines = builder.engines;
    columnsInput = builder.columnsInput;
    dynamicProperties = builder.dynamicProperties;
  }

  /**
   * New builder.
   *
   * @return a SubscriptionItemPropertiesConsumerInput builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the queryValues.
   *
   * Consumer-chosen values for parameterized query assets. Each entry corresponds to one named parameter in the query
   * (e.g. '#CITY#'). Provide 'name' (parameter name without '#' delimiters), 'type' (e.g. string, int64, sfloat,
   * timestamp, time, path), and 'value'. Required when the data product part contains a parameterized query asset.
   *
   * @return the queryValues
   */
  public List<QueryValue> queryValues() {
    return queryValues;
  }

  /**
   * Gets the format.
   *
   * Optional for data extract delivery methods.
   *
   * @return the format
   */
  public String format() {
    return format;
  }

  /**
   * Gets the catalog.
   *
   * Optional for WXD ingest delivery methods.
   *
   * @return the catalog
   */
  public String catalog() {
    return catalog;
  }

  /**
   * Gets the schema.
   *
   * Optional for WXD ingest delivery methods.
   *
   * @return the schema
   */
  public String schema() {
    return schema;
  }

  /**
   * Gets the table.
   *
   * Optional for WXD ingest delivery methods.
   *
   * @return the table
   */
  public String table() {
    return table;
  }

  /**
   * Gets the targetConnection.
   *
   * Optional for WXD/Databricks direct access delivery methods.
   *
   * @return the targetConnection
   */
  public SubscriptionConnection targetConnection() {
    return targetConnection;
  }

  /**
   * Gets the sourceConnection.
   *
   * Optional for WXD/Databricks direct access delivery methods.
   *
   * @return the sourceConnection
   */
  public SubscriptionConnection sourceConnection() {
    return sourceConnection;
  }

  /**
   * Gets the engines.
   *
   * Engine details.
   *
   * @return the engines
   */
  public List<EngineDetailsModel> engines() {
    return engines;
  }

  /**
   * Gets the columnsInput.
   *
   * Column selection for custom delivery methods.
   *
   * @return the columnsInput
   */
  public List<ColumnInput> columnsInput() {
    return columnsInput;
  }

  /**
   * Gets the dynamicProperties.
   *
   * Dynamic properties for custom delivery methods.
   *
   * @return the dynamicProperties
   */
  public Map<String, Object> dynamicProperties() {
    return dynamicProperties;
  }
}

