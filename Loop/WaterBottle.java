class WaterBottle{
	WaterBottle(){
		new WaterBottle("Milton");
		new WaterBottle(1000);
		new WaterBottle(true);
		new WaterBottle("Steel", 250);
		new WaterBottle(25.5f);
	}
	WaterBottle(String brand){
		System.out.println("brand of bottle = "+brand);
	}
	WaterBottle(int capacity){
		System.out.println("capacity = "+capacity+" ml");
	}
	WaterBottle(boolean isLeakProof){
		System.out.println("is leak proof = "+isLeakProof);
	}
	WaterBottle(String material, int price){
		System.out.println("material = "+material);
		System.out.println("price = "+price);
	}
	WaterBottle(float weight){
		System.out.println("weight = "+weight+" gm");
	}
}
