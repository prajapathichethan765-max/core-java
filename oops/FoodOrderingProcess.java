class FoodOrderingProcess{
	public static void main(String[] kjh){
		System.out.println(FoodOrderingProcess.iteam("pani puri" , "janum " , " ice cream" , "gola"));
		FoodOrderingProcess.iteam("golgapa " , "biryani" , "ice cream" , "magi" , "noodels");
		
		
		
	}
	static String iteam(String iteamOne , String iteamTwo , String iteamThree , String iteamFour ){
	switch(iteamOne){
		case "biyani":
		return "biryani is avilable";
		case "kabab":
		return"kabab is avilable";
		case  "ice cream":
		return"ice-cream is avilable";
		
		case "pani puri":
        return"pani puri is avilable";
	
		default :
	    return "iteam not avilable";
	}
	
	
	}
	static void iteam(String iteamOne , String iteamTwo , String iteamThree , String iteamFour , String iteamFive){
	if(iteamOne == "biryani"){
		System.out.println("biryani is avilable");
	}
	else if(iteamTwo == "golgapa"){
		System.out.println("golgapa is avilable");
	}
	else if(iteamThree == "ice cream"){
		System.out.println("ice-cream is avilable");
	}
	else if(iteamFour == "gola"){
		System.out.println("gola is avilable");
	}
	else{
		System.out.println("iteam not avilable");
	}
	}
	
	
}