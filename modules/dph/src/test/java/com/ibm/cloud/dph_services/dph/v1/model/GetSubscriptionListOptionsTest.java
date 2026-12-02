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

import com.ibm.cloud.dph_services.dph.v1.model.GetSubscriptionListOptions;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetSubscriptionListOptions model.
 */
public class GetSubscriptionListOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetSubscriptionListOptions() throws Throwable {
    GetSubscriptionListOptions getSubscriptionListOptionsModel = new GetSubscriptionListOptions.Builder()
      .containerId("testString")
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .onlyMyWork(false)
      .includeItemProperties(false)
      .build();
    assertEquals(getSubscriptionListOptionsModel.containerId(), "testString");
    assertEquals(getSubscriptionListOptionsModel.dateFrom(), DateUtils.parseAsDate("2019-01-01"));
    assertEquals(getSubscriptionListOptionsModel.dateTo(), DateUtils.parseAsDate("2019-01-01"));
    assertEquals(getSubscriptionListOptionsModel.onlyMyWork(), Boolean.valueOf(false));
    assertEquals(getSubscriptionListOptionsModel.includeItemProperties(), Boolean.valueOf(false));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetSubscriptionListOptionsError() throws Throwable {
    new GetSubscriptionListOptions.Builder().build();
  }

}