class Laptopp{
	Laptopp(){
		new Laptopp("dell");
		new Laptopp(100000L);
		new Laptopp("silver" , true);
		new Laptopp(true);
		new Laptopp(10);
		new Laptopp(true , 564);
		
	}
	Laptopp(String brandName){
		System.out.println("latop name="+brandName);
		
	}
	Laptopp(long price){
		System.out.println("price of latop"+price);
	}
	Laptopp(String color , boolean isWireless){
		System.out.println("color of latop="+color);
		System.out.println("is Wireless="+isWireless);
	}
	Laptopp(boolean isCameraAvilable){
		System.out.println("is Camera Avilable="+isCameraAvilable);
	}
	Laptopp(int noOfPorts){
		System.out.println("no Of Ports="+noOfPorts);
	}
	Laptopp(boolean isFanAvilable , int storagreCapacity ){
		System.out.println("is Fan Avilable ="+isFanAvilable);
		System.out.println("storagre Capacity ="+storagreCapacity);
	}
}
		