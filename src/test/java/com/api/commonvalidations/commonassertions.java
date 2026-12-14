package com.api.commonvalidations;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.concurrent.TimeUnit;

import com.api.pojos.requestpojo.updateanexistingpet;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class commonassertions {

	public void statuscode(Response response, int statuscode) {
		assertEquals(response.getStatusCode(), statuscode);
	}

	public void content_type(Response response) {
		assertTrue(response.getContentType().contains("application/json"));
	}

	public void validateid(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getId(), actualresponse.getId());
	}

	public void validate_name(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getName(), actualresponse.getName());
	}

	public void validate_category_id(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getCategory().getId(), actualresponse.getCategory().getId());
	}

	public void validate_category_name(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getCategory().getName(), actualresponse.getCategory().getName());
	}

	public void validate_stauts(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getStatus(), actualresponse.getStatus());
	}

	public void validate_photoUrls(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getPhotoUrls(), actualresponse.getPhotoUrls());
	}

	public void validate_tags_length(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getTags().length, actualresponse.getTags().length);
	}

	public void validate_tags_name(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getTags()[0].getName(), actualresponse.getTags()[0].getName());
	}
	public void validate_tags_id(updateanexistingpet response, updateanexistingpet actualresponse) {
		assertEquals(response.getTags()[0].getId(), actualresponse.getTags()[0].getId());
	}
	public static void validate_Schema(Response response, String schemaFile) {
 
		response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaFile));
		
	}
	public static void validate_response_time(Response response,long TimeInMs) {
		long actualtime=response.timeIn(TimeUnit.MILLISECONDS);
		assertTrue(actualtime<TimeInMs);
	}
	public void validate_header_present(Response response, String headerName) {
	    assertTrue(response.getHeaders().hasHeaderWithName(headerName),
	            "Expected header '" + headerName + "' is missing from the response");
	}
	public void validate_header_value(Response response, String headerName, String expectedValue) {
	    String actualValue = response.getHeader(headerName);
	   assertEquals(actualValue, expectedValue,
	            "Header '" + headerName + "' has an unexpected value");
	}
}
