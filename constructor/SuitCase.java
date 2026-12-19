class SuitCase{
	
	SuitCase(){
		new SuitCase("SKY");
		new SuitCase(20);
		new SuitCase("CREAM" , 5000);
		new SuitCase(true , false);
		
	}
	SuitCase(String brandName){
		System.out.println("brand Name =" + brandName);
		
	}
	SuitCase(int capacity){
		System.out.println("capacitty of suitcase ="+capacity + "KG");
	}
	SuitCase(String color , int price){
		
		System.out.println("color of suitcase="+color);
		System.out.println("price of suitcase="+price);
	}
	SuitCase(boolean isConfortable , boolean isWheelAvilable){
		System.out.println("is Confortable ="+isConfortable);
		System.out.println("is Wheel Avilable ="+isWheelAvilable);
	}
}
		