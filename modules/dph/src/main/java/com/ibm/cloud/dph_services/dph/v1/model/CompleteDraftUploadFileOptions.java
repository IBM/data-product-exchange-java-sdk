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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The completeDraftUploadFile options.
 */
public class CompleteDraftUploadFileOptions extends GenericModel {

  protected String dataProductId;
  protected String draftId;
  protected String attachmentId;

  /**
   * Builder.
   */
  public static class Builder {
    private String dataProductId;
    private String draftId;
    private String attachmentId;

    /**
     * Instantiates a new Builder from an existing CompleteDraftUploadFileOptions instance.
     *
     * @param completeDraftUploadFileOptions the instance to initialize the Builder with
     */
    private Builder(CompleteDraftUploadFileOptions completeDraftUploadFileOptions) {
      this.dataProductId = completeDraftUploadFileOptions.dataProductId;
      this.draftId = completeDraftUploadFileOptions.draftId;
      this.attachmentId = completeDraftUploadFileOptions.attachmentId;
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
     * @param attachmentId the attachmentId
     */
    public Builder(String dataProductId, String draftId, String attachmentId) {
      this.dataProductId = dataProductId;
      this.draftId = draftId;
      this.attachmentId = attachmentId;
    }

    /**
     * Builds a CompleteDraftUploadFileOptions.
     *
     * @return the new CompleteDraftUploadFileOptions instance
     */
    public CompleteDraftUploadFileOptions build() {
      return new CompleteDraftUploadFileOptions(this);
    }

    /**
     * Set the dataProductId.
     *
     * @param dataProductId the dataProductId
     * @return the CompleteDraftUploadFileOptions builder
     */
    public Builder dataProductId(String dataProductId) {
      this.dataProductId = dataProductId;
      return this;
    }

    /**
     * Set the draftId.
     *
     * @param draftId the draftId
     * @return the CompleteDraftUploadFileOptions builder
     */
    public Builder draftId(String draftId) {
      this.draftId = draftId;
      return this;
    }

    /**
     * Set the attachmentId.
     *
     * @param attachmentId the attachmentId
     * @return the CompleteDraftUploadFileOptions builder
     */
    public Builder attachmentId(String attachmentId) {
      this.attachmentId = attachmentId;
      return this;
    }
  }

  protected CompleteDraftUploadFileOptions() { }

  protected CompleteDraftUploadFileOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.dataProductId,
      "dataProductId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.draftId,
      "draftId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.attachmentId,
      "attachmentId cannot be empty");
    dataProductId = builder.dataProductId;
    draftId = builder.draftId;
    attachmentId = builder.attachmentId;
  }

  /**
   * New builder.
   *
   * @return a CompleteDraftUploadFileOptions builder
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
   * Gets the attachmentId.
   *
   * Attachment id.
   *
   * @return the attachmentId
   */
  public String attachmentId() {
    return attachmentId;
  }
}

