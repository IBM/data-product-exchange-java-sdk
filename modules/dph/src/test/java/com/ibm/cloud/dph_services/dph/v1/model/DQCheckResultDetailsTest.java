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

import com.ibm.cloud.dph_services.dph.v1.model.DQCheckResultDetails;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQCheckResultDetails model.
 */
public class DQCheckResultDetailsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQCheckResultDetails() throws Throwable {
    DQCheckResultDetails dqCheckResultDetailsModel = new DQCheckResultDetails.Builder()
      .testedRecordCount(Long.valueOf("1500000"))
      .passedRecordCount(Long.valueOf("1500000"))
      .failedRecordCount(Long.valueOf("0"))
      .failurePercentage(Double.valueOf("0.0"))
      .status("pass")
      .build();
    assertEquals(dqCheckResultDetailsModel.testedRecordCount(), Long.valueOf("1500000"));
    assertEquals(dqCheckResultDetailsModel.passedRecordCount(), Long.valueOf("1500000"));
    assertEquals(dqCheckResultDetailsModel.failedRecordCount(), Long.valueOf("0"));
    assertEquals(dqCheckResultDetailsModel.failurePercentage(), Double.valueOf("0.0"));
    assertEquals(dqCheckResultDetailsModel.status(), "pass");

    String json = TestUtilities.serialize(dqCheckResultDetailsModel);

    DQCheckResultDetails dqCheckResultDetailsModelNew = TestUtilities.deserialize(json, DQCheckResultDetails.class);
    assertTrue(dqCheckResultDetailsModelNew instanceof DQCheckResultDetails);
    assertEquals(dqCheckResultDetailsModelNew.testedRecordCount(), Long.valueOf("1500000"));
    assertEquals(dqCheckResultDetailsModelNew.passedRecordCount(), Long.valueOf("1500000"));
    assertEquals(dqCheckResultDetailsModelNew.failedRecordCount(), Long.valueOf("0"));
    assertEquals(dqCheckResultDetailsModelNew.failurePercentage(), Double.valueOf("0.0"));
    assertEquals(dqCheckResultDetailsModelNew.status(), "pass");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQCheckResultDetailsError() throws Throwable {
    new DQCheckResultDetails.Builder().build();
  }

}