class LunchBox{
	LunchBox(){
		new LunchBox("Cello");
		new LunchBox(3);
		new LunchBox(true);
		new LunchBox("Square", 450);
		new LunchBox(0.5f);
	}
	LunchBox(String brand){
		System.out.println("brand of lunch box = "+brand);
	}
	LunchBox(int compartments){
		System.out.println("number of compartments = "+compartments);
	}
	LunchBox(boolean isMicrowaveSafe){
		System.out.println("is microwave safe = "+isMicrowaveSafe);
	}
	LunchBox(String shape, int price){
		System.out.println("shape of lunch box = "+shape);
		System.out.println("price of lunch box = "+price);
	}
	LunchBox(float weight){
		System.out.println("weight of lunch box = "+weight+" kg");
	}
}
