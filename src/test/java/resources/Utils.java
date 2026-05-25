package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils{

	public static RequestSpecification req;

	public RequestSpecification requestSpecification() throws IOException {

		if (req == null) //This condition is for dynamic log report on .txt
		{

			PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));

			//Create RequestSpecBuilder object to use reusable data
			req = new RequestSpecBuilder()
					.setBaseUri(getGlobalValue("baseURL"))
					.addQueryParam("key", "qaclick123")
					.addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log))
					.setContentType(ContentType.JSON)
					.build();			 
			return req;

		}

		return req;

		//		PrintStream log = new PrintStream(new FileOutputStream("logging.txt")); , responsible to create .txt for logging report
		//		.addFilter(RequestLoggingFilter.logRequestTo(null)) , responsible for logging report to specific external filepath
		//		.addFilter(ResponseLoggingFilter.logRequestTo(null)), responsible for logging report to specific external filepath

	}


	public static String getGlobalValue (String key) throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\RestAssuredCucumberFramework\\src\\test\\java\\stepDefinitions\\global.properties");

		prop.load(fis);

		return prop.getProperty(key);

	}

	public String getJsonPath(Response response, String key) {

		String resp = response.asString();
		JsonPath js = new JsonPath(resp);
		return js.get(key).toString();

	}

}
