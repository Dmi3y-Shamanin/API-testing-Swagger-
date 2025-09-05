import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSwagger {

        private static final String BASE_URL = "https://petstore.swagger.io/v2";
        private static final String PET_ENDPOINT = "/pet";
        private Long petId;

        @BeforeEach
        public void setUp() {
                RestAssured.baseURI = BASE_URL;
                String petJson = Bady.PET_JSON;
                Response response = RestAssured.given()
                        .contentType(ContentType.JSON)
                        .body(petJson)
                        .post(PET_ENDPOINT);

                petId = response.jsonPath().getLong("id");
                System.out.println("Создан питомец с ID: " + petId);
        }

        @Test // Проверка создания питомца по ID
        public void testGetInfByID() {
                Response response = RestAssured.given()
                        .get(PET_ENDPOINT + "/" + petId);
                assertEquals(200, response.getStatusCode(), "Не удалось получить питомца по ID, код ответа не 200");
                assertEquals("Yaicen Klac-Klac", response.jsonPath().getString("name"), "Имя питомца не соответствует");
                assertEquals("available", response.jsonPath().getString("status"), "Статус питомца не 'available'");
        }

        @Test // Проверка обновления информации о питомце
        public void testUpdatePet() {
                String updatedPetJson = BadyUpdate.PET_JSON_TEMPLATE;
                Response response = RestAssured.given()
                        .contentType(ContentType.JSON)
                        .body(updatedPetJson)
                        .put(PET_ENDPOINT);
                assertEquals(200, response.getStatusCode(), "Не удалось обновить питомца, код ответа не 200");
                assertEquals("Dobryak", response.jsonPath().getString("name"), "Обновленное имя питомца не совпадает");
                assertEquals("sold", response.jsonPath().getString("status"), "Обновленный статус питомца не совпадает");
        }

        @Test // Проверка удаления питомца
        public void testDeletePet() {
                // Удаляем питомца
                Response response = RestAssured.given()
                        .delete(PET_ENDPOINT + "/" + petId);
                assertEquals(200, response.getStatusCode(), "Не удалось удалить питомца, код ответа не 200");
                System.out.println("Удален питомец с ID: " + petId);
        }

        
        @AfterEach
        public void cleanup() {
        }
}