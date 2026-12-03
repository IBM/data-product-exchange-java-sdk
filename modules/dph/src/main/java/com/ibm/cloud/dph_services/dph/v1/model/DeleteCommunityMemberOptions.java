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
 * The deleteCommunityMember options.
 */
public class DeleteCommunityMemberOptions extends GenericModel {

  /**
   * Member type (user or group).
   */
  public interface MemberType {
    /** user. */
    String USER = "user";
    /** group. */
    String GROUP = "group";
    /** all. */
    String ALL = "all";
  }

  protected String containerId;
  protected String memberId;
  protected String memberType;

  /**
   * Builder.
   */
  public static class Builder {
    private String containerId;
    private String memberId;
    private String memberType;

    /**
     * Instantiates a new Builder from an existing DeleteCommunityMemberOptions instance.
     *
     * @param deleteCommunityMemberOptions the instance to initialize the Builder with
     */
    private Builder(DeleteCommunityMemberOptions deleteCommunityMemberOptions) {
      this.containerId = deleteCommunityMemberOptions.containerId;
      this.memberId = deleteCommunityMemberOptions.memberId;
      this.memberType = deleteCommunityMemberOptions.memberType;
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
     * @param memberId the memberId
     */
    public Builder(String containerId, String memberId) {
      this.containerId = containerId;
      this.memberId = memberId;
    }

    /**
     * Builds a DeleteCommunityMemberOptions.
     *
     * @return the new DeleteCommunityMemberOptions instance
     */
    public DeleteCommunityMemberOptions build() {
      return new DeleteCommunityMemberOptions(this);
    }

    /**
     * Set the containerId.
     *
     * @param containerId the containerId
     * @return the DeleteCommunityMemberOptions builder
     */
    public Builder containerId(String containerId) {
      this.containerId = containerId;
      return this;
    }

    /**
     * Set the memberId.
     *
     * @param memberId the memberId
     * @return the DeleteCommunityMemberOptions builder
     */
    public Builder memberId(String memberId) {
      this.memberId = memberId;
      return this;
    }

    /**
     * Set the memberType.
     *
     * @param memberType the memberType
     * @return the DeleteCommunityMemberOptions builder
     */
    public Builder memberType(String memberType) {
      this.memberType = memberType;
      return this;
    }
  }

  protected DeleteCommunityMemberOptions() { }

  protected DeleteCommunityMemberOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.containerId,
      "containerId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.memberId,
      "memberId cannot be empty");
    containerId = builder.containerId;
    memberId = builder.memberId;
    memberType = builder.memberType;
  }

  /**
   * New builder.
   *
   * @return a DeleteCommunityMemberOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the containerId.
   *
   * Container ID.
   *
   * @return the containerId
   */
  public String containerId() {
    return containerId;
  }

  /**
   * Gets the memberId.
   *
   * Member IAM ID.
   *
   * @return the memberId
   */
  public String memberId() {
    return memberId;
  }

  /**
   * Gets the memberType.
   *
   * Member type (user or group).
   *
   * @return the memberType
   */
  public String memberType() {
    return memberType;
  }
}

