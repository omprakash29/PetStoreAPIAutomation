package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DPTest {

		@Test(priority = 1, dataProvider = "Data" , dataProviderClass = DataProviders.class)
		public void testPost(
				String userId,
				String userName,
				String fname,
				String lname,
				String userMail,
				String pasword,
				String phone
				)
		{
			User payload = new User();
			payload.setId(Integer.parseInt(userId));
			payload.setUsername(userName);
			payload.setFirstname(fname);
			payload.setLastname(lname);
			payload.setEmail(userMail);
			payload.setPassword(pasword);
			payload.setPhone(phone);
			
			Response res = UserEndpoints.createUser(payload);
			res.then().log().all();
			Assert.assertEquals(res.getStatusCode(), 200);
		}
		
		@Test(priority = 2, dataProvider = "UserNames" , dataProviderClass = DataProviders.class)
		public void deleteRequest(String username)
		{
			System.out.println(username);
			Response response=UserEndpoints.deleteUser(username);
			Assert.assertEquals(response.getStatusCode(),200);
		}
		
}
