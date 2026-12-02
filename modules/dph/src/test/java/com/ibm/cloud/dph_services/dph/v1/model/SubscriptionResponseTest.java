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

import com.ibm.cloud.dph_services.dph.v1.model.ColumnInput;
import com.ibm.cloud.dph_services.dph.v1.model.ContainerReference;
import com.ibm.cloud.dph_services.dph.v1.model.DeliveryMethodReference;
import com.ibm.cloud.dph_services.dph.v1.model.EngineDetailsModel;
import com.ibm.cloud.dph_services.dph.v1.model.QueryValue;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionConnection;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionItemProperties;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionItemPropertiesConsumerInput;
import com.ibm.cloud.dph_services.dph.v1.model.SubscriptionResponse;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the SubscriptionResponse model.
 */
public class SubscriptionResponseTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testSubscriptionResponse() throws Throwable {
    SubscriptionResponse subscriptionResponseModel = new SubscriptionResponse();
    assertNull(subscriptionResponseModel.getName());
    assertNull(subscriptionResponseModel.getDescription());
    assertNull(subscriptionResponseModel.getDataProductVersionId());
    assertNull(subscriptionResponseModel.getBusinessJustification());
    assertNull(subscriptionResponseModel.getItemProperties());
    assertNull(subscriptionResponseModel.getId());
    assertNull(subscriptionResponseModel.getState());
  }
}