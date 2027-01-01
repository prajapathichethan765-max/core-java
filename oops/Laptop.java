class Laptop{
	static void laptopInfo(){
		System.out.println("laptop infomation");
		System.out.println(Laptop.laptopInfo("dell" , "silver"));
		System.out.println(Laptop.laptopInfo(10500 , 15));
		System.out.println(Laptop.laptopInfo(85 , "5.5' x 4.5"));
		System.out.println(Laptop.laptopInfo(12.32f , 24.23f));
	}
	static String laptopInfo(String barndName , String color){
		return "barnd Name & color" + " " + barndName + " " + color;
	}
	static int laptopInfo(int price , int noOfPorts){
		System.out.println(price);
		return noOfPorts;
	}
	static int laptopInfo(int noOfButtons , String displaySize){
		System.out.println(displaySize);
		return noOfButtons;
	}
	static float laptopInfo(float height , float width){
		System.out.println(height);
		return width;
	}
}

		