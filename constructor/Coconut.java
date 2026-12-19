class Coconut{
	Coconut(){
		new Coconut(10.356f);
		new Coconut("green");
		new Coconut(true);
		new Coconut("magneshum", "pure water");
		
	}
	Coconut(float weightOfCoconut){
		System.out.println("weight of Coconut ="+weightOfCoconut);
	}
	Coconut(String colorOfCoconut){
		System.out.println("color Of Coconut ="+colorOfCoconut);
	}
	Coconut(boolean isHealthhy){
		System.out.println("is Healthhy ="+isHealthhy);
	}
	Coconut(String nutrisenOne , String nutrisenTwo){
		System.out.println("nutrisen found =" + nutrisenOne + " , " + nutrisenTwo);
	}
}
		