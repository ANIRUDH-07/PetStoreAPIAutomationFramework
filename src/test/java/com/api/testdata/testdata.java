package com.api.testdata;

import com.api.pojos.requestpojo.Category;
import com.api.pojos.requestpojo.Tags;
import com.api.pojos.requestpojo.order;
import com.api.pojos.requestpojo.updateanexistingpet;

public class testdata {

	public static updateanexistingpet pet_test_data() {
		Category c1 = new Category(1, "DOGS");
		String[] photos = { "photo1.jpg", "photo2.jpg" };

		Tags[] tags = { new Tags(1, "Friendly"), new Tags(2, "Trained") };

		return new updateanexistingpet.Builder().id(10).category(c1).photoUrls(photos).Tags(tags).name("JOJO")
				.status("not-available").build();
	}

	public static updateanexistingpet add_new_pet() {
		Category c3 = new Category(3, "LABRADOR");
		String[] photos = { "photo5.jpg", "photo6.jpg" };

		Tags[] tags = { new Tags(10, "Aggressive"), new Tags(11, "Aggressive") };
		return new updateanexistingpet.Builder().id(1).category(c3).photoUrls(photos).Tags(tags).name("PICKSY")
				.status("available").build();
	}

	public static order place_a_order_for_a_pet() {
		return new order.Builder().id(10).petId(198772).quantity(7).shipDate("2026-12-11").status("approved")
				.complete(true).build();
	}
}
