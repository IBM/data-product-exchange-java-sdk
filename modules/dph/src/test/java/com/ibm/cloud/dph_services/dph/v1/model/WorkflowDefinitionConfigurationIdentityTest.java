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

import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionConfigurationIdentity;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the WorkflowDefinitionConfigurationIdentity model.
 */
public class WorkflowDefinitionConfigurationIdentityTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testWorkflowDefinitionConfigurationIdentity() throws Throwable {
    WorkflowDefinitionConfigurationIdentity workflowDefinitionConfigurationIdentityModel = new WorkflowDefinitionConfigurationIdentity.Builder()
      .id("b38df608-d34b-4d58-8136-ed25e6c6684e")
      .build();
    assertEquals(workflowDefinitionConfigurationIdentityModel.id(), "b38df608-d34b-4d58-8136-ed25e6c6684e");

    String json = TestUtilities.serialize(workflowDefinitionConfigurationIdentityModel);

    WorkflowDefinitionConfigurationIdentity workflowDefinitionConfigurationIdentityModelNew = TestUtilities.deserialize(json, WorkflowDefinitionConfigurationIdentity.class);
    assertTrue(workflowDefinitionConfigurationIdentityModelNew instanceof WorkflowDefinitionConfigurationIdentity);
    assertEquals(workflowDefinitionConfigurationIdentityModelNew.id(), "b38df608-d34b-4d58-8136-ed25e6c6684e");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testWorkflowDefinitionConfigurationIdentityError() throws Throwable {
    new WorkflowDefinitionConfigurationIdentity.Builder().build();
  }

}