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

import com.ibm.cloud.dph_services.dph.v1.model.GetDataProductDraftContractTermsOptions;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetDataProductDraftContractTermsOptions model.
 */
public class GetDataProductDraftContractTermsOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetDataProductDraftContractTermsOptions() throws Throwable {
    GetDataProductDraftContractTermsOptions getDataProductDraftContractTermsOptionsModel = new GetDataProductDraftContractTermsOptions.Builder()
      .dataProductId("testString")
      .draftId("testString")
      .contractTermsId("testString")
      .accept("application/json")
      .includeContractDocuments(true)
      .autopopulateServerInformation(false)
      .serverId("testString")
      .triggerDqMigration(false)
      .autopopulateSchemaInformation(true)
      .build();
    assertEquals(getDataProductDraftContractTermsOptionsModel.dataProductId(), "testString");
    assertEquals(getDataProductDraftContractTermsOptionsModel.draftId(), "testString");
    assertEquals(getDataProductDraftContractTermsOptionsModel.contractTermsId(), "testString");
    assertEquals(getDataProductDraftContractTermsOptionsModel.accept(), "application/json");
    assertEquals(getDataProductDraftContractTermsOptionsModel.includeContractDocuments(), Boolean.valueOf(true));
    assertEquals(getDataProductDraftContractTermsOptionsModel.autopopulateServerInformation(), Boolean.valueOf(false));
    assertEquals(getDataProductDraftContractTermsOptionsModel.serverId(), "testString");
    assertEquals(getDataProductDraftContractTermsOptionsModel.triggerDqMigration(), Boolean.valueOf(false));
    assertEquals(getDataProductDraftContractTermsOptionsModel.autopopulateSchemaInformation(), Boolean.valueOf(true));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetDataProductDraftContractTermsOptionsError() throws Throwable {
    new GetDataProductDraftContractTermsOptions.Builder().build();
  }

}