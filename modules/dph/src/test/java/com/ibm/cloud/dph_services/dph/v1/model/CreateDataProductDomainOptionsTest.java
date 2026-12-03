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

import com.ibm.cloud.dph_services.dph.v1.model.ContainerIdentity;
import com.ibm.cloud.dph_services.dph.v1.model.ContainerReference;
import com.ibm.cloud.dph_services.dph.v1.model.CreateDataProductDomainOptions;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorExtraResource;
import com.ibm.cloud.dph_services.dph.v1.model.ErrorModelResource;
import com.ibm.cloud.dph_services.dph.v1.model.InitializeSubDomain;
import com.ibm.cloud.dph_services.dph.v1.model.MemberRolesSchema;
import com.ibm.cloud.dph_services.dph.v1.model.PropertiesSchema;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the CreateDataProductDomainOptions model.
 */
public class CreateDataProductDomainOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testCreateDataProductDomainOptions() throws Throwable {
    ContainerReference containerReferenceModel = new ContainerReference.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .type("catalog")
      .build();
    assertEquals(containerReferenceModel.id(), "d29c42eb-7100-4b7a-8257-c196dbcca1cd");
    assertEquals(containerReferenceModel.type(), "catalog");

    ErrorExtraResource errorExtraResourceModel = new ErrorExtraResource.Builder()
      .id("testString")
      .timestamp(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .environmentName("testString")
      .httpStatus(Long.valueOf("0"))
      .sourceCluster(Long.valueOf("0"))
      .sourceComponent(Long.valueOf("0"))
      .transactionId(Long.valueOf("0"))
      .build();
    assertEquals(errorExtraResourceModel.id(), "testString");
    assertEquals(errorExtraResourceModel.timestamp(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(errorExtraResourceModel.environmentName(), "testString");
    assertEquals(errorExtraResourceModel.httpStatus(), Long.valueOf("0"));
    assertEquals(errorExtraResourceModel.sourceCluster(), Long.valueOf("0"));
    assertEquals(errorExtraResourceModel.sourceComponent(), Long.valueOf("0"));
    assertEquals(errorExtraResourceModel.transactionId(), Long.valueOf("0"));

    ErrorModelResource errorModelResourceModel = new ErrorModelResource.Builder()
      .code("request_body_error")
      .message("testString")
      .extra(errorExtraResourceModel)
      .moreInfo("testString")
      .build();
    assertEquals(errorModelResourceModel.code(), "request_body_error");
    assertEquals(errorModelResourceModel.message(), "testString");
    assertEquals(errorModelResourceModel.extra(), errorExtraResourceModel);
    assertEquals(errorModelResourceModel.moreInfo(), "testString");

    MemberRolesSchema memberRolesSchemaModel = new MemberRolesSchema.Builder()
      .userIamId("testString")
      .roles(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(memberRolesSchemaModel.userIamId(), "testString");
    assertEquals(memberRolesSchemaModel.roles(), java.util.Arrays.asList("testString"));

    PropertiesSchema propertiesSchemaModel = new PropertiesSchema.Builder()
      .value("testString")
      .build();
    assertEquals(propertiesSchemaModel.value(), "testString");

    InitializeSubDomain initializeSubDomainModel = new InitializeSubDomain.Builder()
      .name("Operations")
      .id("testString")
      .description("testString")
      .build();
    assertEquals(initializeSubDomainModel.name(), "Operations");
    assertEquals(initializeSubDomainModel.id(), "testString");
    assertEquals(initializeSubDomainModel.description(), "testString");

    ContainerIdentity containerIdentityModel = new ContainerIdentity.Builder()
      .id("d29c42eb-7100-4b7a-8257-c196dbcca1cd")
      .build();
    assertEquals(containerIdentityModel.id(), "d29c42eb-7100-4b7a-8257-c196dbcca1cd");

    CreateDataProductDomainOptions createDataProductDomainOptionsModel = new CreateDataProductDomainOptions.Builder()
      .container(containerReferenceModel)
      .trace("testString")
      .errors(java.util.Arrays.asList(errorModelResourceModel))
      .name("Operations")
      .description("This is a description of the data product domain.")
      .id("testString")
      .createdBy("testString")
      .lastUpdatedAt(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .lastUpdatedBy("testString")
      .memberRoles(memberRolesSchemaModel)
      .xProperties(propertiesSchemaModel)
      .subDomains(java.util.Arrays.asList(initializeSubDomainModel))
      .subContainer(containerIdentityModel)
      .linkToSubcontainers(false)
      .build();
    assertEquals(createDataProductDomainOptionsModel.container(), containerReferenceModel);
    assertEquals(createDataProductDomainOptionsModel.trace(), "testString");
    assertEquals(createDataProductDomainOptionsModel.errors(), java.util.Arrays.asList(errorModelResourceModel));
    assertEquals(createDataProductDomainOptionsModel.name(), "Operations");
    assertEquals(createDataProductDomainOptionsModel.description(), "This is a description of the data product domain.");
    assertEquals(createDataProductDomainOptionsModel.id(), "testString");
    assertEquals(createDataProductDomainOptionsModel.createdBy(), "testString");
    assertEquals(createDataProductDomainOptionsModel.lastUpdatedAt(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(createDataProductDomainOptionsModel.lastUpdatedBy(), "testString");
    assertEquals(createDataProductDomainOptionsModel.memberRoles(), memberRolesSchemaModel);
    assertEquals(createDataProductDomainOptionsModel.xProperties(), propertiesSchemaModel);
    assertEquals(createDataProductDomainOptionsModel.subDomains(), java.util.Arrays.asList(initializeSubDomainModel));
    assertEquals(createDataProductDomainOptionsModel.subContainer(), containerIdentityModel);
    assertEquals(createDataProductDomainOptionsModel.linkToSubcontainers(), Boolean.valueOf(false));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testCreateDataProductDomainOptionsError() throws Throwable {
    new CreateDataProductDomainOptions.Builder().build();
  }

}