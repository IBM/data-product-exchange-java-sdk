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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Aggregated subscription counts grouped by delivery status.
 */
public class SubscriptionStatisticsCounts extends GenericModel {

  @SerializedName("total_subscriptions_default_state")
  protected Long totalSubscriptionsDefaultState;
  @SerializedName("total_subscriptions_draft")
  protected Long totalSubscriptionsDraft;
  @SerializedName("total_subscriptions_submitted")
  protected Long totalSubscriptionsSubmitted;
  @SerializedName("total_subscriptions_not_started")
  protected Long totalSubscriptionsNotStarted;
  @SerializedName("total_subscriptions_ready_to_deliver")
  protected Long totalSubscriptionsReadyToDeliver;
  @SerializedName("total_subscriptions_redeliver")
  protected Long totalSubscriptionsRedeliver;
  @SerializedName("total_subscriptions_reattempt")
  protected Long totalSubscriptionsReattempt;
  @SerializedName("total_subscriptions_received")
  protected Long totalSubscriptionsReceived;
  @SerializedName("total_subscriptions_in_progress")
  protected Long totalSubscriptionsInProgress;
  @SerializedName("total_subscriptions_delivered")
  protected Long totalSubscriptionsDelivered;
  @SerializedName("total_subscriptions_partially_delivered")
  protected Long totalSubscriptionsPartiallyDelivered;
  @SerializedName("total_subscriptions_succeeded")
  protected Long totalSubscriptionsSucceeded;
  @SerializedName("total_subscriptions_failed")
  protected Long totalSubscriptionsFailed;
  @SerializedName("total_subscriptions_under_review")
  protected Long totalSubscriptionsUnderReview;
  @SerializedName("total_subscriptions_rerequest")
  protected Long totalSubscriptionsRerequest;
  @SerializedName("total_subscriptions_cancelled")
  protected Long totalSubscriptionsCancelled;
  @SerializedName("total_subscriptions_rejected")
  protected Long totalSubscriptionsRejected;
  @SerializedName("total_subscriptions_workflow_exception")
  protected Long totalSubscriptionsWorkflowException;
  @SerializedName("total_subscriptions_access_revoked")
  protected Long totalSubscriptionsAccessRevoked;

  protected SubscriptionStatisticsCounts() { }

  /**
   * Gets the totalSubscriptionsDefaultState.
   *
   * Number of subscriptions in default_state status.
   *
   * @return the totalSubscriptionsDefaultState
   */
  public Long getTotalSubscriptionsDefaultState() {
    return totalSubscriptionsDefaultState;
  }

  /**
   * Gets the totalSubscriptionsDraft.
   *
   * Number of subscriptions in draft status.
   *
   * @return the totalSubscriptionsDraft
   */
  public Long getTotalSubscriptionsDraft() {
    return totalSubscriptionsDraft;
  }

  /**
   * Gets the totalSubscriptionsSubmitted.
   *
   * Number of subscriptions in submitted status.
   *
   * @return the totalSubscriptionsSubmitted
   */
  public Long getTotalSubscriptionsSubmitted() {
    return totalSubscriptionsSubmitted;
  }

  /**
   * Gets the totalSubscriptionsNotStarted.
   *
   * Number of subscriptions not yet started.
   *
   * @return the totalSubscriptionsNotStarted
   */
  public Long getTotalSubscriptionsNotStarted() {
    return totalSubscriptionsNotStarted;
  }

  /**
   * Gets the totalSubscriptionsReadyToDeliver.
   *
   * Number of subscriptions ready to deliver.
   *
   * @return the totalSubscriptionsReadyToDeliver
   */
  public Long getTotalSubscriptionsReadyToDeliver() {
    return totalSubscriptionsReadyToDeliver;
  }

  /**
   * Gets the totalSubscriptionsRedeliver.
   *
   * Number of subscriptions queued for redelivery.
   *
   * @return the totalSubscriptionsRedeliver
   */
  public Long getTotalSubscriptionsRedeliver() {
    return totalSubscriptionsRedeliver;
  }

  /**
   * Gets the totalSubscriptionsReattempt.
   *
   * Number of subscriptions queued for reattempt.
   *
   * @return the totalSubscriptionsReattempt
   */
  public Long getTotalSubscriptionsReattempt() {
    return totalSubscriptionsReattempt;
  }

  /**
   * Gets the totalSubscriptionsReceived.
   *
   * Number of subscriptions received.
   *
   * @return the totalSubscriptionsReceived
   */
  public Long getTotalSubscriptionsReceived() {
    return totalSubscriptionsReceived;
  }

  /**
   * Gets the totalSubscriptionsInProgress.
   *
   * Number of subscriptions currently in progress.
   *
   * @return the totalSubscriptionsInProgress
   */
  public Long getTotalSubscriptionsInProgress() {
    return totalSubscriptionsInProgress;
  }

  /**
   * Gets the totalSubscriptionsDelivered.
   *
   * Number of subscriptions that have been delivered.
   *
   * @return the totalSubscriptionsDelivered
   */
  public Long getTotalSubscriptionsDelivered() {
    return totalSubscriptionsDelivered;
  }

  /**
   * Gets the totalSubscriptionsPartiallyDelivered.
   *
   * Number of subscriptions that have been partially delivered.
   *
   * @return the totalSubscriptionsPartiallyDelivered
   */
  public Long getTotalSubscriptionsPartiallyDelivered() {
    return totalSubscriptionsPartiallyDelivered;
  }

  /**
   * Gets the totalSubscriptionsSucceeded.
   *
   * Number of subscriptions that have succeeded.
   *
   * @return the totalSubscriptionsSucceeded
   */
  public Long getTotalSubscriptionsSucceeded() {
    return totalSubscriptionsSucceeded;
  }

  /**
   * Gets the totalSubscriptionsFailed.
   *
   * Number of subscriptions that have failed.
   *
   * @return the totalSubscriptionsFailed
   */
  public Long getTotalSubscriptionsFailed() {
    return totalSubscriptionsFailed;
  }

  /**
   * Gets the totalSubscriptionsUnderReview.
   *
   * Number of subscriptions currently under review.
   *
   * @return the totalSubscriptionsUnderReview
   */
  public Long getTotalSubscriptionsUnderReview() {
    return totalSubscriptionsUnderReview;
  }

  /**
   * Gets the totalSubscriptionsRerequest.
   *
   * Number of subscriptions queued for re-request.
   *
   * @return the totalSubscriptionsRerequest
   */
  public Long getTotalSubscriptionsRerequest() {
    return totalSubscriptionsRerequest;
  }

  /**
   * Gets the totalSubscriptionsCancelled.
   *
   * Number of subscriptions that have been cancelled.
   *
   * @return the totalSubscriptionsCancelled
   */
  public Long getTotalSubscriptionsCancelled() {
    return totalSubscriptionsCancelled;
  }

  /**
   * Gets the totalSubscriptionsRejected.
   *
   * Number of subscriptions that have been rejected.
   *
   * @return the totalSubscriptionsRejected
   */
  public Long getTotalSubscriptionsRejected() {
    return totalSubscriptionsRejected;
  }

  /**
   * Gets the totalSubscriptionsWorkflowException.
   *
   * Number of subscriptions that encountered a workflow exception.
   *
   * @return the totalSubscriptionsWorkflowException
   */
  public Long getTotalSubscriptionsWorkflowException() {
    return totalSubscriptionsWorkflowException;
  }

  /**
   * Gets the totalSubscriptionsAccessRevoked.
   *
   * Number of subscriptions whose access has been revoked.
   *
   * @return the totalSubscriptionsAccessRevoked
   */
  public Long getTotalSubscriptionsAccessRevoked() {
    return totalSubscriptionsAccessRevoked;
  }
}

