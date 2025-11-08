package api.endpoints;

public class Routes {

	public static String base_url = "https://petstore.swagger.io/v2";
	
	//User module
	public static String UserPost_url = base_url + "/user";
	public static String UserGet_url = base_url + "/user/{username}";
	public static String UserUpdate_url = base_url + "/user/{username}";
	public static String UserDelete_url = base_url + "/user/{username}";
	
}
