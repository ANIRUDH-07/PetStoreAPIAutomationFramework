package com.api.base;

import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.io.File;

import com.api.filters.loggingfilters;
import com.api.pojos.requestpojo.updateanexistingpet;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class baseService {

	static {
		RestAssured.filters(new loggingfilters());
	}
	
	private static final String BASE_URL = "https://petstore3.swagger.io/api/v3";
	public RequestSpecification requestSpecification;

	RequestSpecification getbaseService() {
		return requestSpecification = given().baseUri(BASE_URL);
	}

	public Response putrequest(Object payload, String endpoint) {
		return getbaseService().contentType(ContentType.JSON).body(payload).put(endpoint);
	}

	public Response postrequest(Object payload, String endpoint) {
		return getbaseService().contentType(ContentType.JSON).body(payload).post(endpoint);
	}

	public Response getrequestwithqueryparamters(String paramname, String endpoint, String paramvalue) {
		return getbaseService().contentType(ContentType.JSON).queryParam(paramname, paramvalue).get(endpoint);
	}

	public Response getrequestwithparaparamters(String paramname, String endpoint, int paramvalue) {
		return getbaseService().contentType(ContentType.JSON).pathParam(paramname, paramvalue).get(endpoint);
	}

	public Response postrequestwithupdatedformdata(String paramname1, String paramvalue1, String paramname2,
			String paramvalue2, String endpoint, int id, String pathqueryname) {
		return getbaseService().accept(ContentType.JSON).contentType(ContentType.JSON)
				.queryParam(paramname1, paramvalue1).queryParam(paramname2, paramvalue2).pathParam(pathqueryname, id)
				.post(endpoint);
	}

	public Response postrequestforimageupload(File file, int id, String pathqueryname, String endpoint) {
		return getbaseService().accept(ContentType.JSON).pathParam(pathqueryname, id).multiPart("file", file)
				.post(endpoint);

	}

	public Response getrequest(String endpoint) {
		return getbaseService().contentType(ContentType.JSON).get(endpoint);
	}
}
