package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.GoogleMapPOJO;
import pojo.Location;

public class TestDataBuild {
	
	public GoogleMapPOJO addPlacePayLoad(String name, String language, String address) {
		
		GoogleMapPOJO googleMapBody = new GoogleMapPOJO();

		Location location = new Location(); //create  Class object of child POJO class to set value of Nested JSON location. 
		location.setLat(-38.383494);
		location.setLng(33.427362);
		googleMapBody.setLocation(location);

		googleMapBody.setAccuracy(50);
		googleMapBody.setName(name);
		googleMapBody.setPhone_number("(+91) 983 893 3937");
		googleMapBody.setAddress(address);

		List<String> addList = new ArrayList<String>();//create List object of Nested Array. 
		addList.add("shoe park");
		addList.add("shop");
		googleMapBody.setTypes(addList);

		googleMapBody.setWebsite("http://google.com");
		googleMapBody.setLanguage(language);
		
		return googleMapBody;
		
	}
	
	public String deletePlacePayload(String placeID) {
		
		
			return "{\r\n    \"place_id\":\""+placeID+"\"\r\n}";
		
	}
	

}
