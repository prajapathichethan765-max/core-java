class Keyboard{
	Keyboard(){
		new Keyboard("Logitech");
		new Keyboard(1200);
		new Keyboard(true);
		new Keyboard("Wireless", 104);
		new Keyboard(0.8f);
	}
	Keyboard(String brand){
		System.out.println("brand of keyboard = "+brand);
	}
	Keyboard(int price){
		System.out.println("price of keyboard = "+price);
	}
	Keyboard(boolean isWireless){
		System.out.println("is wireless = "+isWireless);
	}
	Keyboard(String type, int keys){
		System.out.println("type of keyboard = "+type);
		System.out.println("number of keys = "+keys);
	}
	Keyboard(float weight){
		System.out.println("weight of keyboard = "+weight+" kg");
	}
}
