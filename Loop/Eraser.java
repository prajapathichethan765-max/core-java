class Eraser{
	Eraser(){
		new Eraser("Camlin");
		new Eraser(5);
		new Eraser(true);
		new Eraser("Rectangle", 10);
		new Eraser(2.5f);
	}
	Eraser(String brand){
		System.out.println("brand of eraser = "+brand);
	}
	Eraser(int price){
		System.out.println("price of eraser = "+price);
	}
	Eraser(boolean isSoft){
		System.out.println("is soft = "+isSoft);
	}
	Eraser(String shape, int quantity){
		System.out.println("shape of eraser = "+shape);
		System.out.println("quantity = "+quantity);
	}
	Eraser(float weight){
		System.out.println("weight of eraser = "+weight+" gm");
	}
}
