package com.api.base;

import io.restassured.response.Response;

public class StoreService extends baseService {

	public Response returnpetinventoriesbystatus() {
		return getrequest("/store/inventory");
	}
	public Response placeanorderforpet(Object payload) {
		return postrequest(payload,"/store/order");
	}
	public Response findpurchaseorderbyid(int orderId) {
		return getrequestwithparaparamters("orderId", "/store/order/{orderId}", orderId);
	}
}
