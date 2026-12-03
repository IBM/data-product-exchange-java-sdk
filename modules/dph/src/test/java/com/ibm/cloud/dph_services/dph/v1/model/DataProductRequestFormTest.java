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

import com.ibm.cloud.dph_services.dph.v1.model.DataProductRequestForm;
import com.ibm.cloud.dph_services.dph.v1.model.FieldValidation;
import com.ibm.cloud.dph_services.dph.v1.model.FormField;
import com.ibm.cloud.dph_services.dph.v1.model.FormSection;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DataProductRequestForm model.
 */
public class DataProductRequestFormTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDataProductRequestForm() throws Throwable {
    FieldValidation fieldValidationModel = new FieldValidation.Builder()
      .minValue(Long.valueOf("0"))
      .maxValue(Long.valueOf("0"))
      .minDate(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .maxDate(DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"))
      .build();
    assertEquals(fieldValidationModel.minValue(), Long.valueOf("0"));
    assertEquals(fieldValidationModel.maxValue(), Long.valueOf("0"));
    assertEquals(fieldValidationModel.minDate(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));
    assertEquals(fieldValidationModel.maxDate(), DateUtils.parseAsDateTime("2019-01-01T12:00:00.000Z"));

    FormField formFieldModel = new FormField.Builder()
      .label("testString")
      .type("short_text")
      .required(true)
      .description("testString")
      .options(java.util.Arrays.asList("testString"))
      .validation(fieldValidationModel)
      .build();
    assertEquals(formFieldModel.label(), "testString");
    assertEquals(formFieldModel.type(), "short_text");
    assertEquals(formFieldModel.required(), Boolean.valueOf(true));
    assertEquals(formFieldModel.description(), "testString");
    assertEquals(formFieldModel.options(), java.util.Arrays.asList("testString"));
    assertEquals(formFieldModel.validation(), fieldValidationModel);

    FormSection formSectionModel = new FormSection.Builder()
      .name("testString")
      .fields(java.util.Arrays.asList(formFieldModel))
      .build();
    assertEquals(formSectionModel.name(), "testString");
    assertEquals(formSectionModel.fields(), java.util.Arrays.asList(formFieldModel));

    DataProductRequestForm dataProductRequestFormModel = new DataProductRequestForm.Builder()
      .formSections(java.util.Arrays.asList(formSectionModel))
      .build();
    assertEquals(dataProductRequestFormModel.formSections(), java.util.Arrays.asList(formSectionModel));

    String json = TestUtilities.serialize(dataProductRequestFormModel);

    DataProductRequestForm dataProductRequestFormModelNew = TestUtilities.deserialize(json, DataProductRequestForm.class);
    assertTrue(dataProductRequestFormModelNew instanceof DataProductRequestForm);
  }
}