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

import com.ibm.cloud.dph_services.dph.v1.model.GetDataSharesOverTimeStatisticsOptions;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetDataSharesOverTimeStatisticsOptions model.
 */
public class GetDataSharesOverTimeStatisticsOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetDataSharesOverTimeStatisticsOptions() throws Throwable {
    GetDataSharesOverTimeStatisticsOptions getDataSharesOverTimeStatisticsOptionsModel = new GetDataSharesOverTimeStatisticsOptions.Builder()
      .containerId("testString")
      .deliveryMethodId("aaff9159-8ba4-4ae5-a9d7-3e59d5903d72")
      .ownerId("IBMid-6930005O66")
      .includeSubscriptions(false)
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .resolution("hour")
      .onlyMyWork(false)
      .start("testString")
      .build();
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.containerId(), "testString");
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.deliveryMethodId(), "aaff9159-8ba4-4ae5-a9d7-3e59d5903d72");
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.ownerId(), "IBMid-6930005O66");
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.includeSubscriptions(), Boolean.valueOf(false));
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.dateFrom(), DateUtils.parseAsDate("2019-01-01"));
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.dateTo(), DateUtils.parseAsDate("2019-01-01"));
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.resolution(), "hour");
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.onlyMyWork(), Boolean.valueOf(false));
    assertEquals(getDataSharesOverTimeStatisticsOptionsModel.start(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataSharesOverTimeStatisticsOptionsError() throws Throwable {
    new GetDataSharesOverTimeStatisticsOptions.Builder().build();
  }

}