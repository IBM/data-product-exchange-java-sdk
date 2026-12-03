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

import com.ibm.cloud.dph_services.dph.v1.model.DQColumnPrimaryKey;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnRequired;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnSchemaValidation;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnType;
import com.ibm.cloud.dph_services.dph.v1.model.DQColumnUnique;
import com.ibm.cloud.dph_services.dph.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DQColumnSchemaValidation model.
 */
public class DQColumnSchemaValidationTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDQColumnSchemaValidation() throws Throwable {
    DQColumnType dqColumnTypeModel = new DQColumnType.Builder()
      .expectedLogicalType("string")
      .actualLogicalType("string")
      .expectedPhysicalType("VARCHAR(36)")
      .actualPhysicalType("VARCHAR(36)")
      .status("pass")
      .build();
    assertEquals(dqColumnTypeModel.expectedLogicalType(), "string");
    assertEquals(dqColumnTypeModel.actualLogicalType(), "string");
    assertEquals(dqColumnTypeModel.expectedPhysicalType(), "VARCHAR(36)");
    assertEquals(dqColumnTypeModel.actualPhysicalType(), "VARCHAR(36)");
    assertEquals(dqColumnTypeModel.status(), "pass");

    DQColumnRequired dqColumnRequiredModel = new DQColumnRequired.Builder()
      .expectedRequired(true)
      .actualNullable(false)
      .nullCount(Long.valueOf("0"))
      .status("pass")
      .build();
    assertEquals(dqColumnRequiredModel.expectedRequired(), Boolean.valueOf(true));
    assertEquals(dqColumnRequiredModel.actualNullable(), Boolean.valueOf(false));
    assertEquals(dqColumnRequiredModel.nullCount(), Long.valueOf("0"));
    assertEquals(dqColumnRequiredModel.status(), "pass");

    DQColumnPrimaryKey dqColumnPrimaryKeyModel = new DQColumnPrimaryKey.Builder()
      .expectedPrimaryKey(true)
      .actualPrimaryKey(true)
      .expectedPosition(Long.valueOf("1"))
      .actualPosition(Long.valueOf("1"))
      .status("pass")
      .build();
    assertEquals(dqColumnPrimaryKeyModel.expectedPrimaryKey(), Boolean.valueOf(true));
    assertEquals(dqColumnPrimaryKeyModel.actualPrimaryKey(), Boolean.valueOf(true));
    assertEquals(dqColumnPrimaryKeyModel.expectedPosition(), Long.valueOf("1"));
    assertEquals(dqColumnPrimaryKeyModel.actualPosition(), Long.valueOf("1"));
    assertEquals(dqColumnPrimaryKeyModel.status(), "pass");

    DQColumnUnique dqColumnUniqueModel = new DQColumnUnique.Builder()
      .expectedUnique(true)
      .duplicateCount(Long.valueOf("0"))
      .status("pass")
      .build();
    assertEquals(dqColumnUniqueModel.expectedUnique(), Boolean.valueOf(true));
    assertEquals(dqColumnUniqueModel.duplicateCount(), Long.valueOf("0"));
    assertEquals(dqColumnUniqueModel.status(), "pass");

    DQColumnSchemaValidation dqColumnSchemaValidationModel = new DQColumnSchemaValidation.Builder()
      .status("pass")
      .exists(true)
      .type(dqColumnTypeModel)
      .required(dqColumnRequiredModel)
      .primaryKey(dqColumnPrimaryKeyModel)
      .unique(dqColumnUniqueModel)
      .build();
    assertEquals(dqColumnSchemaValidationModel.status(), "pass");
    assertEquals(dqColumnSchemaValidationModel.exists(), Boolean.valueOf(true));
    assertEquals(dqColumnSchemaValidationModel.type(), dqColumnTypeModel);
    assertEquals(dqColumnSchemaValidationModel.required(), dqColumnRequiredModel);
    assertEquals(dqColumnSchemaValidationModel.primaryKey(), dqColumnPrimaryKeyModel);
    assertEquals(dqColumnSchemaValidationModel.unique(), dqColumnUniqueModel);

    String json = TestUtilities.serialize(dqColumnSchemaValidationModel);

    DQColumnSchemaValidation dqColumnSchemaValidationModelNew = TestUtilities.deserialize(json, DQColumnSchemaValidation.class);
    assertTrue(dqColumnSchemaValidationModelNew instanceof DQColumnSchemaValidation);
    assertEquals(dqColumnSchemaValidationModelNew.status(), "pass");
    assertEquals(dqColumnSchemaValidationModelNew.exists(), Boolean.valueOf(true));
    assertEquals(dqColumnSchemaValidationModelNew.type().toString(), dqColumnTypeModel.toString());
    assertEquals(dqColumnSchemaValidationModelNew.required().toString(), dqColumnRequiredModel.toString());
    assertEquals(dqColumnSchemaValidationModelNew.primaryKey().toString(), dqColumnPrimaryKeyModel.toString());
    assertEquals(dqColumnSchemaValidationModelNew.unique().toString(), dqColumnUniqueModel.toString());
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDQColumnSchemaValidationError() throws Throwable {
    new DQColumnSchemaValidation.Builder().build();
  }

}