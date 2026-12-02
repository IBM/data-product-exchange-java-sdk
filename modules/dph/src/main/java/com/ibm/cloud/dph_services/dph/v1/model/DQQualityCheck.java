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
 * Data quality check definition and execution result within a data asset or column.
 */
public class DQQualityCheck extends GenericModel {

  /**
   * Type of the data quality check.
   */
  public interface Type {
    /** library. */
    String LIBRARY = "library";
    /** sql. */
    String SQL = "sql";
    /** custom. */
    String CUSTOM = "custom";
  }

  protected String id;
  protected String name;
  protected String type;
  protected String dimension;
  protected String metric;
  protected String query;
  @SerializedName("must_be")
  protected Double mustBe;
  @SerializedName("must_not_be")
  protected Double mustNotBe;
  @SerializedName("must_be_greater_than")
  protected Double mustBeGreaterThan;
  @SerializedName("must_be_greater_or_equal_to")
  protected Double mustBeGreaterOrEqualTo;
  @SerializedName("must_be_less_than")
  protected Double mustBeLessThan;
  @SerializedName("must_be_less_or_equal_to")
  protected Double mustBeLessOrEqualTo;
  @SerializedName("must_be_between")
  protected List<Double> mustBeBetween;
  @SerializedName("must_not_be_between")
  protected List<Double> mustNotBeBetween;
  @SerializedName("business_impact")
  protected String businessImpact;
  protected String severity;
  protected String unit;
  protected DQCheckResultDetails results;
  @SerializedName("data_quality_rule")
  protected DQRule dataQualityRule;

  /**
   * Builder.
   */
  public static class Builder {
    private String id;
    private String name;
    private String type;
    private String dimension;
    private String metric;
    private String query;
    private Double mustBe;
    private Double mustNotBe;
    private Double mustBeGreaterThan;
    private Double mustBeGreaterOrEqualTo;
    private Double mustBeLessThan;
    private Double mustBeLessOrEqualTo;
    private List<Double> mustBeBetween;
    private List<Double> mustNotBeBetween;
    private String businessImpact;
    private String severity;
    private String unit;
    private DQCheckResultDetails results;
    private DQRule dataQualityRule;

    /**
     * Instantiates a new Builder from an existing DQQualityCheck instance.
     *
     * @param dqQualityCheck the instance to initialize the Builder with
     */
    private Builder(DQQualityCheck dqQualityCheck) {
      this.id = dqQualityCheck.id;
      this.name = dqQualityCheck.name;
      this.type = dqQualityCheck.type;
      this.dimension = dqQualityCheck.dimension;
      this.metric = dqQualityCheck.metric;
      this.query = dqQualityCheck.query;
      this.mustBe = dqQualityCheck.mustBe;
      this.mustNotBe = dqQualityCheck.mustNotBe;
      this.mustBeGreaterThan = dqQualityCheck.mustBeGreaterThan;
      this.mustBeGreaterOrEqualTo = dqQualityCheck.mustBeGreaterOrEqualTo;
      this.mustBeLessThan = dqQualityCheck.mustBeLessThan;
      this.mustBeLessOrEqualTo = dqQualityCheck.mustBeLessOrEqualTo;
      this.mustBeBetween = dqQualityCheck.mustBeBetween;
      this.mustNotBeBetween = dqQualityCheck.mustNotBeBetween;
      this.businessImpact = dqQualityCheck.businessImpact;
      this.severity = dqQualityCheck.severity;
      this.unit = dqQualityCheck.unit;
      this.results = dqQualityCheck.results;
      this.dataQualityRule = dqQualityCheck.dataQualityRule;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param type the type
     */
    public Builder(String type) {
      this.type = type;
    }

    /**
     * Builds a DQQualityCheck.
     *
     * @return the new DQQualityCheck instance
     */
    public DQQualityCheck build() {
      return new DQQualityCheck(this);
    }

    /**
     * Adds a new element to mustBeBetween.
     *
     * @param mustBeBetween the new element to be added
     * @return the DQQualityCheck builder
     */
    public Builder addMustBeBetween(Double mustBeBetween) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(mustBeBetween,
        "mustBeBetween cannot be null");
      if (this.mustBeBetween == null) {
        this.mustBeBetween = new ArrayList<Double>();
      }
      this.mustBeBetween.add(mustBeBetween);
      return this;
    }

    /**
     * Adds a new element to mustNotBeBetween.
     *
     * @param mustNotBeBetween the new element to be added
     * @return the DQQualityCheck builder
     */
    public Builder addMustNotBeBetween(Double mustNotBeBetween) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(mustNotBeBetween,
        "mustNotBeBetween cannot be null");
      if (this.mustNotBeBetween == null) {
        this.mustNotBeBetween = new ArrayList<Double>();
      }
      this.mustNotBeBetween.add(mustNotBeBetween);
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the DQQualityCheck builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the DQQualityCheck builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the type.
     *
     * @param type the type
     * @return the DQQualityCheck builder
     */
    public Builder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * Set the dimension.
     *
     * @param dimension the dimension
     * @return the DQQualityCheck builder
     */
    public Builder dimension(String dimension) {
      this.dimension = dimension;
      return this;
    }

    /**
     * Set the metric.
     *
     * @param metric the metric
     * @return the DQQualityCheck builder
     */
    public Builder metric(String metric) {
      this.metric = metric;
      return this;
    }

    /**
     * Set the query.
     *
     * @param query the query
     * @return the DQQualityCheck builder
     */
    public Builder query(String query) {
      this.query = query;
      return this;
    }

    /**
     * Set the mustBe.
     *
     * @param mustBe the mustBe
     * @return the DQQualityCheck builder
     */
    public Builder mustBe(Double mustBe) {
      this.mustBe = mustBe;
      return this;
    }

    /**
     * Set the mustNotBe.
     *
     * @param mustNotBe the mustNotBe
     * @return the DQQualityCheck builder
     */
    public Builder mustNotBe(Double mustNotBe) {
      this.mustNotBe = mustNotBe;
      return this;
    }

    /**
     * Set the mustBeGreaterThan.
     *
     * @param mustBeGreaterThan the mustBeGreaterThan
     * @return the DQQualityCheck builder
     */
    public Builder mustBeGreaterThan(Double mustBeGreaterThan) {
      this.mustBeGreaterThan = mustBeGreaterThan;
      return this;
    }

    /**
     * Set the mustBeGreaterOrEqualTo.
     *
     * @param mustBeGreaterOrEqualTo the mustBeGreaterOrEqualTo
     * @return the DQQualityCheck builder
     */
    public Builder mustBeGreaterOrEqualTo(Double mustBeGreaterOrEqualTo) {
      this.mustBeGreaterOrEqualTo = mustBeGreaterOrEqualTo;
      return this;
    }

    /**
     * Set the mustBeLessThan.
     *
     * @param mustBeLessThan the mustBeLessThan
     * @return the DQQualityCheck builder
     */
    public Builder mustBeLessThan(Double mustBeLessThan) {
      this.mustBeLessThan = mustBeLessThan;
      return this;
    }

    /**
     * Set the mustBeLessOrEqualTo.
     *
     * @param mustBeLessOrEqualTo the mustBeLessOrEqualTo
     * @return the DQQualityCheck builder
     */
    public Builder mustBeLessOrEqualTo(Double mustBeLessOrEqualTo) {
      this.mustBeLessOrEqualTo = mustBeLessOrEqualTo;
      return this;
    }

    /**
     * Set the mustBeBetween.
     * Existing mustBeBetween will be replaced.
     *
     * @param mustBeBetween the mustBeBetween
     * @return the DQQualityCheck builder
     */
    public Builder mustBeBetween(List<Double> mustBeBetween) {
      this.mustBeBetween = mustBeBetween;
      return this;
    }

    /**
     * Set the mustNotBeBetween.
     * Existing mustNotBeBetween will be replaced.
     *
     * @param mustNotBeBetween the mustNotBeBetween
     * @return the DQQualityCheck builder
     */
    public Builder mustNotBeBetween(List<Double> mustNotBeBetween) {
      this.mustNotBeBetween = mustNotBeBetween;
      return this;
    }

    /**
     * Set the businessImpact.
     *
     * @param businessImpact the businessImpact
     * @return the DQQualityCheck builder
     */
    public Builder businessImpact(String businessImpact) {
      this.businessImpact = businessImpact;
      return this;
    }

    /**
     * Set the severity.
     *
     * @param severity the severity
     * @return the DQQualityCheck builder
     */
    public Builder severity(String severity) {
      this.severity = severity;
      return this;
    }

    /**
     * Set the unit.
     *
     * @param unit the unit
     * @return the DQQualityCheck builder
     */
    public Builder unit(String unit) {
      this.unit = unit;
      return this;
    }

    /**
     * Set the results.
     *
     * @param results the results
     * @return the DQQualityCheck builder
     */
    public Builder results(DQCheckResultDetails results) {
      this.results = results;
      return this;
    }

    /**
     * Set the dataQualityRule.
     *
     * @param dataQualityRule the dataQualityRule
     * @return the DQQualityCheck builder
     */
    public Builder dataQualityRule(DQRule dataQualityRule) {
      this.dataQualityRule = dataQualityRule;
      return this;
    }
  }

  protected DQQualityCheck() { }

  protected DQQualityCheck(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.type,
      "type cannot be null");
    id = builder.id;
    name = builder.name;
    type = builder.type;
    dimension = builder.dimension;
    metric = builder.metric;
    query = builder.query;
    mustBe = builder.mustBe;
    mustNotBe = builder.mustNotBe;
    mustBeGreaterThan = builder.mustBeGreaterThan;
    mustBeGreaterOrEqualTo = builder.mustBeGreaterOrEqualTo;
    mustBeLessThan = builder.mustBeLessThan;
    mustBeLessOrEqualTo = builder.mustBeLessOrEqualTo;
    mustBeBetween = builder.mustBeBetween;
    mustNotBeBetween = builder.mustNotBeBetween;
    businessImpact = builder.businessImpact;
    severity = builder.severity;
    unit = builder.unit;
    results = builder.results;
    dataQualityRule = builder.dataQualityRule;
  }

  /**
   * New builder.
   *
   * @return a DQQualityCheck builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the id.
   *
   * Unique identifier of the check definition.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the name.
   *
   * Name of the data quality check.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the type.
   *
   * Type of the data quality check.
   *
   * @return the type
   */
  public String type() {
    return type;
  }

  /**
   * Gets the dimension.
   *
   * Data quality dimension this check measures.
   *
   * @return the dimension
   */
  public String dimension() {
    return dimension;
  }

  /**
   * Gets the metric.
   *
   * Metric identifier for library-type checks (ODCS DataQualityLibrary), for example nullValues, missingValues,
   * invalidValues, duplicateValues or rowCount.
   *
   * @return the metric
   */
  public String metric() {
    return metric;
  }

  /**
   * Gets the query.
   *
   * SQL query template for sql-type checks; use ${table} and ${column} as placeholders.
   *
   * @return the query
   */
  public String query() {
    return query;
  }

  /**
   * Gets the mustBe.
   *
   * ODCS operator: result must equal this value.
   *
   * @return the mustBe
   */
  public Double mustBe() {
    return mustBe;
  }

  /**
   * Gets the mustNotBe.
   *
   * ODCS operator: result must not equal this value.
   *
   * @return the mustNotBe
   */
  public Double mustNotBe() {
    return mustNotBe;
  }

  /**
   * Gets the mustBeGreaterThan.
   *
   * ODCS operator: result must be greater than this value.
   *
   * @return the mustBeGreaterThan
   */
  public Double mustBeGreaterThan() {
    return mustBeGreaterThan;
  }

  /**
   * Gets the mustBeGreaterOrEqualTo.
   *
   * ODCS operator: result must be greater than or equal to this value.
   *
   * @return the mustBeGreaterOrEqualTo
   */
  public Double mustBeGreaterOrEqualTo() {
    return mustBeGreaterOrEqualTo;
  }

  /**
   * Gets the mustBeLessThan.
   *
   * ODCS operator: result must be less than this value.
   *
   * @return the mustBeLessThan
   */
  public Double mustBeLessThan() {
    return mustBeLessThan;
  }

  /**
   * Gets the mustBeLessOrEqualTo.
   *
   * ODCS operator: result must be less than or equal to this value.
   *
   * @return the mustBeLessOrEqualTo
   */
  public Double mustBeLessOrEqualTo() {
    return mustBeLessOrEqualTo;
  }

  /**
   * Gets the mustBeBetween.
   *
   * ODCS operator: result must be between these two values (inclusive).
   *
   * @return the mustBeBetween
   */
  public List<Double> mustBeBetween() {
    return mustBeBetween;
  }

  /**
   * Gets the mustNotBeBetween.
   *
   * ODCS operator: result must not be between these two values.
   *
   * @return the mustNotBeBetween
   */
  public List<Double> mustNotBeBetween() {
    return mustNotBeBetween;
  }

  /**
   * Gets the businessImpact.
   *
   * Business impact level if this check fails.
   *
   * @return the businessImpact
   */
  public String businessImpact() {
    return businessImpact;
  }

  /**
   * Gets the severity.
   *
   * Severity of a failure for this check.
   *
   * @return the severity
   */
  public String severity() {
    return severity;
  }

  /**
   * Gets the unit.
   *
   * Unit of the check result values.
   *
   * @return the unit
   */
  public String unit() {
    return unit;
  }

  /**
   * Gets the results.
   *
   * Execution result details for a single data quality check.
   *
   * @return the results
   */
  public DQCheckResultDetails results() {
    return results;
  }

  /**
   * Gets the dataQualityRule.
   *
   * Data quality rule information.
   *
   * @return the dataQualityRule
   */
  public DQRule dataQualityRule() {
    return dataQualityRule;
  }
}

