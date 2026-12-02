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

import com.ibm.cloud.dph_services.dph.v1.model.FieldValidation;
import com.ibm.cloud.dph_services.dph.v1.model.FormField;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the FormField model.
 */
public class FormFieldTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testFormField() throws Throwable {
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

    String json = TestUtilities.serialize(formFieldModel);

    FormField formFieldModelNew = TestUtilities.deserialize(json, FormField.class);
    assertTrue(formFieldModelNew instanceof FormField);
    assertEquals(formFieldModelNew.label(), "testString");
    assertEquals(formFieldModelNew.type(), "short_text");
    assertEquals(formFieldModelNew.required(), Boolean.valueOf(true));
    assertEquals(formFieldModelNew.description(), "testString");
    assertEquals(formFieldModelNew.validation().toString(), fieldValidationModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testFormFieldError() throws Throwable {
    new FormField.Builder().build();
  }

}