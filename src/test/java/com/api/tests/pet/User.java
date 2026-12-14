package com.api.tests.pet;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.UserService;
import com.api.pojos.requestpojo.user;

import io.restassured.response.Response;
@Listeners(com.api.TestListener.testlistener.class)
public class User {
	UserService user=new UserService();
	 @Test(description="create user")
	public void create_user(){
		
		user newuser=new user.Builder().id(11).username("Ani@1234").firstName("John").lastName("Doe")
				.email("johndoe13@gmail.com").password("1234").phone("12345566").userStatus(3).build();
		Response response=user.createuser(newuser);
		System.out.println(response.asPrettyString());
		/*user actualresponse=response.as(user.class);
		assertEquals(response.statusCode(),200);
		assertEquals(actualresponse.getEmail(),newuser.getEmail());
		assertEquals(actualresponse.getUsername(),newuser.getUsername());*/
		
	}
	 @Test(description = "logout user")
	 public void logout() {
		 Response resposne=user.getuser();
		 System.out.println(resposne.asPrettyString());
	 }
}
