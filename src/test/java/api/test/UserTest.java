package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payloads.User;
import io.restassured.response.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class UserTest {
	
	Faker faker;
	User userPayload;
	Logger logger;
	
	@BeforeClass
	public void setUp()
	{
		faker = new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().fullName());
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().emailAddress());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		logger = LogManager.getLogger(this.getClass());
		
	}
	
	@Test(priority = 1)
	public void testPostUser() 
	{
		logger.info(" ===== Creating User ===== ");
		Response response= UserEndpoints.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info(" ===== User Created ===== ");
	}
	
	@Test(priority = 2)
	public void testGetUser()
	{
		System.out.println(this.userPayload.getUsername());
		logger.info(" ===== Getting User ===== ");
		Response response=UserEndpoints.readUser(this.userPayload.getUsername());
		response.getBody().prettyPrint();
		logger.info(" ===== User info is displayed ===== ");
	}
	
	@Test(priority = 3)
	public void testUpdateUser() 
	{
		userPayload.setUsername(faker.name().fullName());
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
	
		System.out.println(this.userPayload.getUsername());
		Response response= UserEndpoints.updateUser(this.userPayload.getUsername(), userPayload);
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info(" ===== User Updated ===== ");
		response.getBody().prettyPrint();
	}
	
	@Test(priority = 4)
	public void testDeleteUser() {
		System.out.println(this.userPayload.getUsername());
		Response response=UserEndpoints.deleteUser(this.userPayload.getUsername());
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info(" ===== User Deleted ===== ");
	}

}


















