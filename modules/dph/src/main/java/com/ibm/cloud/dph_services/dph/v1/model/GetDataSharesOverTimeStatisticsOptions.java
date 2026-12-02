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

import java.util.Date;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The getDataSharesOverTimeStatistics options.
 */
public class GetDataSharesOverTimeStatisticsOptions extends GenericModel {

  /**
   * Time granularity for aggregating share counts. Use 'hour' for hourly data, 'date' for daily, 'month' for monthly,
   * or 'year' for yearly aggregation.
   */
  public interface Resolution {
    /** hour. */
    String HOUR = "hour";
    /** date. */
    String DATE = "date";
    /** month. */
    String MONTH = "month";
    /** year. */
    String YEAR = "year";
  }

  protected String containerId;
  protected String deliveryMethodId;
  protected String ownerId;
  protected Boolean includeSubscriptions;
  protected Date dateFrom;
  protected Date dateTo;
  protected String resolution;
  protected Boolean onlyMyWork;
  protected String start;

  /**
   * Builder.
   */
  public static class Builder {
    private String containerId;
    private String deliveryMethodId;
    private String ownerId;
    private Boolean includeSubscriptions;
    private Date dateFrom;
    private Date dateTo;
    private String resolution;
    private Boolean onlyMyWork;
    private String start;

    /**
     * Instantiates a new Builder from an existing GetDataSharesOverTimeStatisticsOptions instance.
     *
     * @param getDataSharesOverTimeStatisticsOptions the instance to initialize the Builder with
     */
    private Builder(GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptions) {
      this.containerId = getDataSharesOverTimeStatisticsOptions.containerId;
      this.deliveryMethodId = getDataSharesOverTimeStatisticsOptions.deliveryMethodId;
      this.ownerId = getDataSharesOverTimeStatisticsOptions.ownerId;
      this.includeSubscriptions = getDataSharesOverTimeStatisticsOptions.includeSubscriptions;
      this.dateFrom = getDataSharesOverTimeStatisticsOptions.dateFrom;
      this.dateTo = getDataSharesOverTimeStatisticsOptions.dateTo;
      this.resolution = getDataSharesOverTimeStatisticsOptions.resolution;
      this.onlyMyWork = getDataSharesOverTimeStatisticsOptions.onlyMyWork;
      this.start = getDataSharesOverTimeStatisticsOptions.start;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param containerId the containerId
     */
    public Builder(String containerId) {
      this.containerId = containerId;
    }

    /**
     * Builds a GetDataSharesOverTimeStatisticsOptions.
     *
     * @return the new GetDataSharesOverTimeStatisticsOptions instance
     */
    public GetDataSharesOverTimeStatisticsOptions build() {
      return new GetDataSharesOverTimeStatisticsOptions(this);
    }

    /**
     * Set the containerId.
     *
     * @param containerId the containerId
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder containerId(String containerId) {
      this.containerId = containerId;
      return this;
    }

    /**
     * Set the deliveryMethodId.
     *
     * @param deliveryMethodId the deliveryMethodId
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder deliveryMethodId(String deliveryMethodId) {
      this.deliveryMethodId = deliveryMethodId;
      return this;
    }

    /**
     * Set the ownerId.
     *
     * @param ownerId the ownerId
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder ownerId(String ownerId) {
      this.ownerId = ownerId;
      return this;
    }

    /**
     * Set the includeSubscriptions.
     *
     * @param includeSubscriptions the includeSubscriptions
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder includeSubscriptions(Boolean includeSubscriptions) {
      this.includeSubscriptions = includeSubscriptions;
      return this;
    }

    /**
     * Set the dateFrom.
     *
     * @param dateFrom the dateFrom
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder dateFrom(Date dateFrom) {
      this.dateFrom = dateFrom;
      return this;
    }

    /**
     * Set the dateTo.
     *
     * @param dateTo the dateTo
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder dateTo(Date dateTo) {
      this.dateTo = dateTo;
      return this;
    }

    /**
     * Set the resolution.
     *
     * @param resolution the resolution
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder resolution(String resolution) {
      this.resolution = resolution;
      return this;
    }

    /**
     * Set the onlyMyWork.
     *
     * @param onlyMyWork the onlyMyWork
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder onlyMyWork(Boolean onlyMyWork) {
      this.onlyMyWork = onlyMyWork;
      return this;
    }

    /**
     * Set the start.
     *
     * @param start the start
     * @return the GetDataSharesOverTimeStatisticsOptions builder
     */
    public Builder start(String start) {
      this.start = start;
      return this;
    }
  }

  protected GetDataSharesOverTimeStatisticsOptions() { }

  protected GetDataSharesOverTimeStatisticsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.containerId,
      "containerId cannot be null");
    containerId = builder.containerId;
    deliveryMethodId = builder.deliveryMethodId;
    ownerId = builder.ownerId;
    includeSubscriptions = builder.includeSubscriptions;
    dateFrom = builder.dateFrom;
    dateTo = builder.dateTo;
    resolution = builder.resolution;
    onlyMyWork = builder.onlyMyWork;
    start = builder.start;
  }

  /**
   * New builder.
   *
   * @return a GetDataSharesOverTimeStatisticsOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the containerId.
   *
   * Container ID of the data product catalog.
   *
   * @return the containerId
   */
  public String containerId() {
    return containerId;
  }

  /**
   * Gets the deliveryMethodId.
   *
   * Filter results to only include shares using this specific delivery method. Provide the UUID of the delivery method
   * asset.
   *
   * @return the deliveryMethodId
   */
  public String deliveryMethodId() {
    return deliveryMethodId;
  }

  /**
   * Gets the ownerId.
   *
   * Filter results to only include shares owned by this user. Provide the user's IBMid or identity.
   *
   * @return the ownerId
   */
  public String ownerId() {
    return ownerId;
  }

  /**
   * Gets the includeSubscriptions.
   *
   * When true, include detailed subscription information in the response. When false, return only aggregated share
   * counts.
   *
   * @return the includeSubscriptions
   */
  public Boolean includeSubscriptions() {
    return includeSubscriptions;
  }

  /**
   * Gets the dateFrom.
   *
   * Start date for filtering (format: YYYY-MM-DDTHH:mm:ssZ).
   *
   * @return the dateFrom
   */
  public Date dateFrom() {
    return dateFrom;
  }

  /**
   * Gets the dateTo.
   *
   * End date for filtering (format: YYYY-MM-DDTHH:mm:ssZ).
   *
   * @return the dateTo
   */
  public Date dateTo() {
    return dateTo;
  }

  /**
   * Gets the resolution.
   *
   * Time granularity for aggregating share counts. Use 'hour' for hourly data, 'date' for daily, 'month' for monthly,
   * or 'year' for yearly aggregation.
   *
   * @return the resolution
   */
  public String resolution() {
    return resolution;
  }

  /**
   * Gets the onlyMyWork.
   *
   * When true, only include statistics for data products owned by the authenticated user. When false, include all data
   * products in the catalog.
   *
   * @return the onlyMyWork
   */
  public Boolean onlyMyWork() {
    return onlyMyWork;
  }

  /**
   * Gets the start.
   *
   * Token for pagination indicating the start of the next page of results.
   *
   * @return the start
   */
  public String start() {
    return start;
  }
}

