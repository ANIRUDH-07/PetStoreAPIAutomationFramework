package com.api.base;

import io.restassured.response.Response;

public class UserService extends baseService {

	public Response createuser(Object payload) {
		return postrequest(payload, "/user");
	}
	public Response getuser() {
		return getrequest("/user/logout");
	}
}
