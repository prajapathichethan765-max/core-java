class Shoes{
	Shoes(){
		new Shoes("Nike");
		new Shoes(2500);
		new Shoes(true);
		new Shoes("Sports", 9);
		new Shoes(0.7f);
	}
	Shoes(String brand){
		System.out.println("brand of shoes = "+brand);
	}
	Shoes(int price){
		System.out.println("price of shoes = "+price);
	}
	Shoes(boolean isWaterproof){
		System.out.println("is waterproof = "+isWaterproof);
	}
	Shoes(String type, int size){
		System.out.println("type of shoes = "+type);
		System.out.println("shoe size = "+size);
	}
	Shoes(float weight){
		System.out.println("weight of shoes = "+weight+" kg");
	}
}
