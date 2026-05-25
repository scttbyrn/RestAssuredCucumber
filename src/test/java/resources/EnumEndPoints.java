package resources;

public enum EnumEndPoints {
	/**
	 * ReadME
	 * 
	 * This enum is to hold multiple response endpoints of servers
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * */
	
	AddPlaceAPI("/maps/api/place/add/json"),
	GetPlaceAPI("/maps/api/place/get/json"),
	DeletePlaceAPI("/maps/api/place/delete/json");
	
	private String resources;
	
	EnumEndPoints (String resources){
		
		this.resources = resources;
		
	}
	
	
	public String getResources () {
		
		return resources;
		
	}
	
	

}
