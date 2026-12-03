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

import com.ibm.cloud.dph_services.dph.v1.model.DQColumnUnique;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQColumnUnique model.
 */
public class DQColumnUniqueTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQColumnUnique() throws Throwable {
    DQColumnUnique dqColumnUniqueModel = new DQColumnUnique.Builder()
      .expectedUnique(true)
      .duplicateCount(Long.valueOf("0"))
      .status("pass")
      .build();
    assertEquals(dqColumnUniqueModel.expectedUnique(), Boolean.valueOf(true));
    assertEquals(dqColumnUniqueModel.duplicateCount(), Long.valueOf("0"));
    assertEquals(dqColumnUniqueModel.status(), "pass");

    String json = TestUtilities.serialize(dqColumnUniqueModel);

    DQColumnUnique dqColumnUniqueModelNew = TestUtilities.deserialize(json, DQColumnUnique.class);
    assertTrue(dqColumnUniqueModelNew instanceof DQColumnUnique);
    assertEquals(dqColumnUniqueModelNew.expectedUnique(), Boolean.valueOf(true));
    assertEquals(dqColumnUniqueModelNew.duplicateCount(), Long.valueOf("0"));
    assertEquals(dqColumnUniqueModelNew.status(), "pass");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQColumnUniqueError() throws Throwable {
    new DQColumnUnique.Builder().build();
  }

}