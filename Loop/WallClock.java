class WallClock{
	WallClock(){
		new WallClock("Ajanta");
		new WallClock(12);
		new WallClock(true);
		new WallClock("Circle", 800);
		new WallClock(1.5f);
	}
	WallClock(String brand){
		System.out.println("brand of clock = "+brand);
	}
	WallClock(int numbers){
		System.out.println("numbers on clock = "+numbers);
	}
	WallClock(boolean isDigital){
		System.out.println("is digital = "+isDigital);
	}
	WallClock(String shape, int price){
		System.out.println("shape of clock = "+shape);
		System.out.println("price of clock = "+price);
	}
	WallClock(float size){
		System.out.println("size of clock = "+size+" inches");
	}
}
