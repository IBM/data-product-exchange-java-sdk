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
 * The getDataProductStatistics options.
 */
public class GetDataProductStatisticsOptions extends GenericModel {

  protected String containerId;
  protected Date dateFrom;
  protected Date dateTo;
  protected Boolean onlyMyWork;

  /**
   * Builder.
   */
  public static class Builder {
    private String containerId;
    private Date dateFrom;
    private Date dateTo;
    private Boolean onlyMyWork;

    /**
     * Instantiates a new Builder from an existing GetDataProductStatisticsOptions instance.
     *
     * @param getDataProductStatisticsOptions the instance to initialize the Builder with
     */
    private Builder(GetDataProductStatisticsOptions getDataProductStatisticsOptions) {
      this.containerId = getDataProductStatisticsOptions.containerId;
      this.dateFrom = getDataProductStatisticsOptions.dateFrom;
      this.dateTo = getDataProductStatisticsOptions.dateTo;
      this.onlyMyWork = getDataProductStatisticsOptions.onlyMyWork;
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
     * Builds a GetDataProductStatisticsOptions.
     *
     * @return the new GetDataProductStatisticsOptions instance
     */
    public GetDataProductStatisticsOptions build() {
      return new GetDataProductStatisticsOptions(this);
    }

    /**
     * Set the containerId.
     *
     * @param containerId the containerId
     * @return the GetDataProductStatisticsOptions builder
     */
    public Builder containerId(String containerId) {
      this.containerId = containerId;
      return this;
    }

    /**
     * Set the dateFrom.
     *
     * @param dateFrom the dateFrom
     * @return the GetDataProductStatisticsOptions builder
     */
    public Builder dateFrom(Date dateFrom) {
      this.dateFrom = dateFrom;
      return this;
    }

    /**
     * Set the dateTo.
     *
     * @param dateTo the dateTo
     * @return the GetDataProductStatisticsOptions builder
     */
    public Builder dateTo(Date dateTo) {
      this.dateTo = dateTo;
      return this;
    }

    /**
     * Set the onlyMyWork.
     *
     * @param onlyMyWork the onlyMyWork
     * @return the GetDataProductStatisticsOptions builder
     */
    public Builder onlyMyWork(Boolean onlyMyWork) {
      this.onlyMyWork = onlyMyWork;
      return this;
    }
  }

  protected GetDataProductStatisticsOptions() { }

  protected GetDataProductStatisticsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.containerId,
      "containerId cannot be null");
    containerId = builder.containerId;
    dateFrom = builder.dateFrom;
    dateTo = builder.dateTo;
    onlyMyWork = builder.onlyMyWork;
  }

  /**
   * New builder.
   *
   * @return a GetDataProductStatisticsOptions builder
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
   * Start date for filtering data products (format: YYYY-MM-DDTHH:mm:ssZ).
   *
   * @return the dateFrom
   */
  public Date dateFrom() {
    return dateFrom;
  }

  /**
   * Gets the dateTo.
   *
   * End date for filtering data products (format: YYYY-MM-DDTHH:mm:ssZ).
   *
   * @return the dateTo
   */
  public Date dateTo() {
    return dateTo;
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
}

