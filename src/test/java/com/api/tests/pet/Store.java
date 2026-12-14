package com.api.tests.pet;

import static org.testng.Assert.assertEquals;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.StoreService;

import com.api.pojos.requestpojo.order;
import com.api.testdata.testdata;

import io.restassured.response.Response;
import static com.api.testdata.testdata.*;
@Listeners(com.api.TestListener.testlistener.class)
public class Store {
	
	
	public StoreService store = new StoreService();
	
	//public final static testdata petdata = new testdata();

	@Test(description = "return pet inventories by status")
	public void return_pet_inventory_by_status() {
		Response response = store.returnpetinventoriesbystatus();
		System.out.println(response.asPrettyString());
		
	}

	@Test(description = "place an order for a pet")
	public void place_an_order_for_a_pet() {
		order neworder=place_a_order_for_a_pet();
				Response response = store.placeanorderforpet(neworder);
		// System.out.println(response.asPrettyString());
		order actualresponse = response.as(order.class);
		assertEquals(actualresponse.getId(), neworder.getId());
		assertEquals(actualresponse.getPetId(), neworder.getPetId());
		assertEquals(actualresponse.getQuantity(), neworder.getQuantity());

		String actualDate = actualresponse.getShipDate().substring(0, 10);
		assertEquals(actualDate, neworder.getShipDate());

		assertEquals(actualresponse.getStatus(), neworder.getStatus());
	}

	@Test(description = "find purchase order by id")
	public void find_purchase_order_by_id() {
		Response response = store.findpurchaseorderbyid(10);
		// System.out.println(response.asPrettyString());
		
	}
}
