package com.api.base;

import java.io.File;

import io.restassured.response.Response;

public class PetService extends baseService {

	public Response updateanexistingpet(Object payload) {
		return putrequest(payload, "/pet");
	}

	public Response addanewpetothestore(Object payload) {
		return postrequest(payload, "/pet");
	}

	public Response findpetsbystatus(String paramname, String paramvalue) {
		return getrequestwithqueryparamters(paramname, "/pet/findByStatus", paramvalue);
	}

	public Response findpetsbytags(String paramname, String paramvalue) {
		return getrequestwithqueryparamters(paramname, "/pet/findByTags", paramvalue);
	}

	public Response findpetsbyId(int paramvalue) {
		return getrequestwithparaparamters("petId", "/pet/{petId}", paramvalue);
	}

	public Response updateexistingdatawithnewdata(String paramvalue1, String paramvalue2, int id) {
		return postrequestwithupdatedformdata("name",paramvalue1,"status",paramvalue2,"/pet/{petId}",id,"petId");
	}
	public Response uploadimage(File file,int id) {
		return postrequestforimageupload(file,id,"petId","/pet/{petId}/uploadImage");
	}
}
