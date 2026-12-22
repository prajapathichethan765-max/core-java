class SchoolBell{
	SchoolBell(){
		new SchoolBell("Bajaj");
		new SchoolBell(500);
		new SchoolBell(true);
		new SchoolBell("Round", 1200);
		new SchoolBell(2.5f);
	}
	SchoolBell(String brand){
		System.out.println("brand of bell = "+brand);
	}
	SchoolBell(int price){
		System.out.println("price of bell = "+price);
	}
	SchoolBell(boolean isAutomatic){
		System.out.println("is automatic = "+isAutomatic);
	}
	SchoolBell(String shape, int soundLevel){
		System.out.println("shape of bell = "+shape);
		System.out.println("sound level = "+soundLevel);
	}
	SchoolBell(float weight){
		System.out.println("weight of bell = "+weight+" kg");
	}
}
