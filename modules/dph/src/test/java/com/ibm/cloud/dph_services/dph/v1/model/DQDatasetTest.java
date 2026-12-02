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

import com.ibm.cloud.dph_services.dph.v1.model.DQDataset;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQDataset model.
 */
public class DQDatasetTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQDataset() throws Throwable {
    DQDataset dqDatasetModel = new DQDataset.Builder()
      .name("BNFT_PKG_PRCP")
      .assetId("019fd636-3693-453c-b857-ad857ddc9642")
      .field("CLAIM_ID")
      .build();
    assertEquals(dqDatasetModel.name(), "BNFT_PKG_PRCP");
    assertEquals(dqDatasetModel.assetId(), "019fd636-3693-453c-b857-ad857ddc9642");
    assertEquals(dqDatasetModel.field(), "CLAIM_ID");

    String json = TestUtilities.serialize(dqDatasetModel);

    DQDataset dqDatasetModelNew = TestUtilities.deserialize(json, DQDataset.class);
    assertTrue(dqDatasetModelNew instanceof DQDataset);
    assertEquals(dqDatasetModelNew.name(), "BNFT_PKG_PRCP");
    assertEquals(dqDatasetModelNew.assetId(), "019fd636-3693-453c-b857-ad857ddc9642");
    assertEquals(dqDatasetModelNew.field(), "CLAIM_ID");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQDatasetError() throws Throwable {
    new DQDataset.Builder().build();
  }

}