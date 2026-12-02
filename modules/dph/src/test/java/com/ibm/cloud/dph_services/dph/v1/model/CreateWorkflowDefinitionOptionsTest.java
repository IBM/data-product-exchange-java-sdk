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

import com.ibm.cloud.dph_services.dph.v1.model.CreateWorkflowDefinitionOptions;
import com.ibm.cloud.dph_services.dph.v1.model.WorkflowDefinitionConfigurationIdentity;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the CreateWorkflowDefinitionOptions model.
 */
public class CreateWorkflowDefinitionOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testCreateWorkflowDefinitionOptions() throws Throwable {
    WorkflowDefinitionConfigurationIdentity workflowDefinitionConfigurationIdentityModel = new WorkflowDefinitionConfigurationIdentity.Builder()
      .id("b38df608-d34b-4d58-8136-ed25e6c6684e")
      .build();
    assertEquals(workflowDefinitionConfigurationIdentityModel.id(), "b38df608-d34b-4d58-8136-ed25e6c6684e");

    CreateWorkflowDefinitionOptions createWorkflowDefinitionOptionsModel = new CreateWorkflowDefinitionOptions.Builder()
      .name("Financial Approval Flow")
      .workflowConfiguration(workflowDefinitionConfigurationIdentityModel)
      .description("This is a custom workflow")
      .limit(Long.valueOf("200"))
      .start("testString")
      .build();
    assertEquals(createWorkflowDefinitionOptionsModel.name(), "Financial Approval Flow");
    assertEquals(createWorkflowDefinitionOptionsModel.workflowConfiguration(), workflowDefinitionConfigurationIdentityModel);
    assertEquals(createWorkflowDefinitionOptionsModel.description(), "This is a custom workflow");
    assertEquals(createWorkflowDefinitionOptionsModel.limit(), Long.valueOf("200"));
    assertEquals(createWorkflowDefinitionOptionsModel.start(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateWorkflowDefinitionOptionsError() throws Throwable {
    new CreateWorkflowDefinitionOptions.Builder().build();
  }

}