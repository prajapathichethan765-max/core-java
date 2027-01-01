class Pakisthan{
	static void countryName(String countryName){
		System.out.println(countryName);
		
	String state = Pakisthan.states("lohor" , "karachi " , "sind" , "balochiatn");
	System.out.println(state);
	String distics = Pakisthan.distries("dera" , "dadu" , "thatta");
	System.out.println(distics);
	}
	static String states(String stateOne , String stateTwo , String stateThree , String stateFour){
		System.out.println(stateOne);
		System.out.println(stateTwo);
		System.out.println(stateThree);
		System.out.println(stateFour);
		return stateOne + " " + stateTwo + " " + stateThree + " " + stateFour;
	}
	static String distries(String districOne , String districTwo , String districThree){
		System.out.println(districOne);
		System.out.println(districTwo);
		System.out.println(districThree);
		return districOne+ " " + districTwo + " "+ districThree;
		
	}
}