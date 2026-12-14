package com.api.tests.pet;

import static org.testng.Assert.assertEquals;
import static com.api.testdata.testdata.*;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import java.io.File;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.PetService;
import com.api.commonvalidations.commonassertions;
import com.api.pojos.requestpojo.Category;
import com.api.pojos.requestpojo.Tags;
import com.api.pojos.requestpojo.updateanexistingpet;
import com.api.testdata.testdata;

import io.restassured.response.Response;

@Listeners(com.api.TestListener.testlistener.class)
public class pet {

	public final static PetService pet = new PetService();
	public commonassertions validation = new commonassertions();

	@Test(description = "update an existing pet")
	public void update_an_existing_pet() {

		updateanexistingpet requestdata = pet_test_data();
		Response response = pet.updateanexistingpet(requestdata);
		//System.out.println("response is ->"+response.asPrettyString());
		updateanexistingpet expectedresponse = response.as(updateanexistingpet.class);
		validation.validate_Schema(response, "pet.json");
		validation.statuscode(response, 200);
		validation.content_type(response);
		// assertFalse(response.getBody().asString().isEmpty());
		validation.validateid(expectedresponse, requestdata);
		validation.validate_name(expectedresponse, requestdata);
		validation.validate_category_id(expectedresponse, requestdata);
		validation.validate_category_name(expectedresponse, requestdata);
		validation.validate_stauts(expectedresponse, requestdata);
		validation.validate_photoUrls(expectedresponse, requestdata);
		validation.validate_tags_length(expectedresponse, requestdata);
		validation.validate_tags_name(expectedresponse, requestdata);
		validation.validate_tags_id(expectedresponse, requestdata);
		validation.validate_response_time(response, 10000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");
	}


	@Test(description = "Add a new pet to the store")
	public void add_a_new_pet() {

		updateanexistingpet requestdata = add_new_pet();

		Response response = pet.addanewpetothestore(requestdata);

		updateanexistingpet expectedresponse = response.as(updateanexistingpet.class);
		validation.validate_Schema(response, "pet.json");
		validation.statuscode(response, 200);
		validation.content_type(response);
		// assertFalse(response.getBody().asString().isEmpty());
		validation.validateid(expectedresponse, requestdata);
		assertEquals(expectedresponse.getName(), requestdata.getName());
		validation.validate_name(expectedresponse, requestdata);
		validation.validate_category_id(expectedresponse, requestdata);
		validation.validate_category_name(expectedresponse, requestdata);
		validation.validate_stauts(expectedresponse, requestdata);
		validation.validate_photoUrls(expectedresponse, requestdata);
		validation.validate_tags_length(expectedresponse, requestdata);
		validation.validate_tags_name(expectedresponse, requestdata);
		validation.validate_response_time(response, 2000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");
	}

	@Test(description = "find pets by status")
	public void find_pets_by_status() {

		Response response = pet.findpetsbystatus("status", "available");
		updateanexistingpet[] responsepet = response.as(updateanexistingpet[].class);
		validation.statuscode(response, 200);
		validation.content_type(response);
		validation.validate_Schema(response, "find_pet_by_status.json");
		for (updateanexistingpet p : responsepet) {
			assertEquals(p.getStatus(), "available");
		}
		validation.validate_response_time(response, 2000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");
	}

	@Test(description = "find by tags")
	public void find_pet_by_tags() {

		Response response = pet.findpetsbytags("tags", "string");
		System.out.println(response.asPrettyString());
		updateanexistingpet[] responsepet = response.as(updateanexistingpet[].class);
		validation.statuscode(response, 200);

		validation.content_type(response);
		for (updateanexistingpet p : responsepet) {
			for (Tags tag : p.getTags()) {

				assertEquals(tag.getName(), "string");
			}
		}
		validation.validate_response_time(response, 2000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");

	}

	@Test(description = "find pet by id")
	public void find_pet_by_id() {

		Response response = pet.findpetsbyId(3);

		updateanexistingpet responsepet = response.as(updateanexistingpet.class);
		validation.statuscode(response, 200);
		validation.content_type(response);
		assertFalse(response.getBody().asString().isEmpty());
		assertEquals(responsepet.getId(), 3);
		assertNotNull(responsepet.getName());
		assertNotNull(responsepet.getCategory());
		assertNotNull(responsepet.getPhotoUrls());
		assertNotNull(responsepet.getTags());
		assertNotNull(responsepet.getStatus());
		validation.validate_response_time(response, 2000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");
	}

	@Test(description = "update pet by id")
	public void update_pet_by_id() {

		Response response = pet.updateexistingdatawithnewdata("Anirudh", "available", 3);
		updateanexistingpet actualresponse = response.as(updateanexistingpet.class);
		validation.statuscode(response, 200);
		validation.validate_Schema(response, "pet.json");
		validation.content_type(response);
		assertEquals(actualresponse.getName(), "Anirudh");
		validation.validate_response_time(response, 2000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");
	}

	@Test(description = "upload pet image ")
	public void upload_pet_image() {
		File file = new File(
				"C:/Users/91807/Desktop/vecteezy_a-colorful-cat-wearing-headphones-and-glasses_60236190.png");
		Response response = pet.uploadimage(file, 1);
		// System.out.println(response.asPrettyString());
		// validation.validateSchema(response,"upload_pet_image.json");
		validation.statuscode(response, 200);
		validation.content_type(response);
		validation.validate_response_time(response, 2000);
		validation.validate_header_present(response, "Date");
		validation.validate_header_present(response, "Server");
		validation.validate_header_value(response, "Access-Control-Allow-Origin", "*");
	}
}
