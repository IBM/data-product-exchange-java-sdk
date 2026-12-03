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

import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionStatisticsCounts;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the SubscriptionStatisticsCounts model.
 */
public class SubscriptionStatisticsCountsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testSubscriptionStatisticsCounts() throws Throwable {
    SubscriptionStatisticsCounts subscriptionStatisticsCountsModel = new SubscriptionStatisticsCounts();
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsDefaultState());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsDraft());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsSubmitted());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsNotStarted());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsReadyToDeliver());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsRedeliver());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsReattempt());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsReceived());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsInProgress());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsDelivered());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsPartiallyDelivered());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsSucceeded());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsFailed());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsUnderReview());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsRerequest());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsCancelled());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsRejected());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsWorkflowException());
    assertNull(subscriptionStatisticsCountsModel.getTotalSubscriptionsAccessRevoked());
  }
}