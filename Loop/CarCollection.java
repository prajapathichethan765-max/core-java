class CarCollection{
	static void cars(){
		System.out.println("this are the differnt types of cars ");
		
		String cars = CarCollection.ausCars("farari" , "rolse royal" , "defender");
		
		System.out.println(cars);
	}
	static String ausCars(String carName , String secondCarName , String thiredCarName){
		
		
		long price = CarCollection.ausCarsPrice(1000000L);
				System.out.println(price);
		return carName + " " + secondCarName +  " " + thiredCarName;		

	}
	
	static long ausCarsPrice(long price){
		
		
		String cars = CarCollection.indianCars("tata" , "i20" , "thar");
				System.out.println(cars);
return price;
	
	}
	
	static String indianCars(String firstCarName , String secondCarName , String thiredCarName){
		
		long price = CarCollection.indianCarsPrice(200000L);
						System.out.println(price);
		return firstCarName + " " + secondCarName +  " " + thiredCarName;

		
	}
	static long indianCarsPrice(long price){
		return price;
	}
}

		