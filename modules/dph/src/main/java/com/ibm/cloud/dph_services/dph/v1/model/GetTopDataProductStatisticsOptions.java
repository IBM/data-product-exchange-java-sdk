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
 * The getTopDataProductStatistics options.
 */
public class GetTopDataProductStatisticsOptions extends GenericModel {

  /**
   * Time granularity for aggregating subscription counts. Use 'hour' for hourly data, 'date' for daily, 'month' for
   * monthly, or 'year' for yearly aggregation.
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
  protected Date dateFrom;
  protected Date dateTo;
  protected String resolution;
  protected Boolean onlyMyWork;
  protected String sort;

  /**
   * Builder.
   */
  public static class Builder {
    private String containerId;
    private Date dateFrom;
    private Date dateTo;
    private String resolution;
    private Boolean onlyMyWork;
    private String sort;

    /**
     * Instantiates a new Builder from an existing GetTopDataProductStatisticsOptions instance.
     *
     * @param getTopDataProductStatisticsOptions the instance to initialize the Builder with
     */
    private Builder(GetTopDataProductStatisticsOptions getTopDataProductStatisticsOptions) {
      this.containerId = getTopDataProductStatisticsOptions.containerId;
      this.dateFrom = getTopDataProductStatisticsOptions.dateFrom;
      this.dateTo = getTopDataProductStatisticsOptions.dateTo;
      this.resolution = getTopDataProductStatisticsOptions.resolution;
      this.onlyMyWork = getTopDataProductStatisticsOptions.onlyMyWork;
      this.sort = getTopDataProductStatisticsOptions.sort;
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
     * Builds a GetTopDataProductStatisticsOptions.
     *
     * @return the new GetTopDataProductStatisticsOptions instance
     */
    public GetTopDataProductStatisticsOptions build() {
      return new GetTopDataProductStatisticsOptions(this);
    }

    /**
     * Set the containerId.
     *
     * @param containerId the containerId
     * @return the GetTopDataProductStatisticsOptions builder
     */
    public Builder containerId(String containerId) {
      this.containerId = containerId;
      return this;
    }

    /**
     * Set the dateFrom.
     *
     * @param dateFrom the dateFrom
     * @return the GetTopDataProductStatisticsOptions builder
     */
    public Builder dateFrom(Date dateFrom) {
      this.dateFrom = dateFrom;
      return this;
    }

    /**
     * Set the dateTo.
     *
     * @param dateTo the dateTo
     * @return the GetTopDataProductStatisticsOptions builder
     */
    public Builder dateTo(Date dateTo) {
      this.dateTo = dateTo;
      return this;
    }

    /**
     * Set the resolution.
     *
     * @param resolution the resolution
     * @return the GetTopDataProductStatisticsOptions builder
     */
    public Builder resolution(String resolution) {
      this.resolution = resolution;
      return this;
    }

    /**
     * Set the onlyMyWork.
     *
     * @param onlyMyWork the onlyMyWork
     * @return the GetTopDataProductStatisticsOptions builder
     */
    public Builder onlyMyWork(Boolean onlyMyWork) {
      this.onlyMyWork = onlyMyWork;
      return this;
    }

    /**
     * Set the sort.
     *
     * @param sort the sort
     * @return the GetTopDataProductStatisticsOptions builder
     */
    public Builder sort(String sort) {
      this.sort = sort;
      return this;
    }
  }

  protected GetTopDataProductStatisticsOptions() { }

  protected GetTopDataProductStatisticsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.containerId,
      "containerId cannot be null");
    containerId = builder.containerId;
    dateFrom = builder.dateFrom;
    dateTo = builder.dateTo;
    resolution = builder.resolution;
    onlyMyWork = builder.onlyMyWork;
    sort = builder.sort;
  }

  /**
   * New builder.
   *
   * @return a GetTopDataProductStatisticsOptions builder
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
   * Time granularity for aggregating subscription counts. Use 'hour' for hourly data, 'date' for daily, 'month' for
   * monthly, or 'year' for yearly aggregation.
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
   * Gets the sort.
   *
   * Field name to sort results by. Example values: 'name', 'subscription_count'. Prefix with '-' for descending order
   * (e.g., '-subscription_count').
   *
   * @return the sort
   */
  public String sort() {
    return sort;
  }
}

