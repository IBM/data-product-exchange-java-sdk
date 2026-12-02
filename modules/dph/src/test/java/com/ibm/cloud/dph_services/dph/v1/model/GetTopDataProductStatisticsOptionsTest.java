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

import com.ibm.cloud.dph_services.dph.v1.model.GetTopDataProductStatisticsOptions;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetTopDataProductStatisticsOptions model.
 */
public class GetTopDataProductStatisticsOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetTopDataProductStatisticsOptions() throws Throwable {
    GetTopDataProductStatisticsOptions getTopDataProductStatisticsOptionsModel = new GetTopDataProductStatisticsOptions.Builder()
      .containerId("testString")
      .dateFrom(DateUtils.parseAsDate("2019-01-01"))
      .dateTo(DateUtils.parseAsDate("2019-01-01"))
      .resolution("hour")
      .onlyMyWork(false)
      .sort("testString")
      .build();
    assertEquals(getTopDataProductStatisticsOptionsModel.containerId(), "testString");
    assertEquals(getTopDataProductStatisticsOptionsModel.dateFrom(), DateUtils.parseAsDate("2019-01-01"));
    assertEquals(getTopDataProductStatisticsOptionsModel.dateTo(), DateUtils.parseAsDate("2019-01-01"));
    assertEquals(getTopDataProductStatisticsOptionsModel.resolution(), "hour");
    assertEquals(getTopDataProductStatisticsOptionsModel.onlyMyWork(), Boolean.valueOf(false));
    assertEquals(getTopDataProductStatisticsOptionsModel.sort(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetTopDataProductStatisticsOptionsError() throws Throwable {
    new GetTopDataProductStatisticsOptions.Builder().build();
  }

}