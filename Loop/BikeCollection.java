class BikeCollection{
	static void bikes(){
		System.out.println("THIS ARE THE BIKES AND THERE PRICE");
		
		String pakistaniBike = BikeCollection.pakistaniBikes("cb honda 75" , "pulser");
		System.out.println(pakistaniBike);
		
		long priceOfPakistaniBike = BikeCollection.priceOfPakistaniBikes(100000L , 200000L);
		System.out.println(priceOfPakistaniBike);
		
		String canadaBike = BikeCollection.canadaBikes("kawasaki" , "bmw 450");
		System.out.println(canadaBike);
		
		long canadaBikePrice = BikeCollection.canadaBikesPrice(200000L , 240000L);	
				System.out.println(canadaBikePrice);


	}
	static String pakistaniBikes(String firstBike , String secondBike){
		return firstBike + " " + secondBike ;
	}
	static long priceOfPakistaniBikes(long firstBikePrice , long secondBikePrice ){
		
		if(firstBikePrice > 75000){
			System.out.println( "first Bike is more expensive ");
		}
		else{
			System.out.println( "second Bike is more expensive");
		}
		return firstBikePrice;
		
	}
	static String canadaBikes(String firstBike , String secondBike){
		return firstBike + " " + secondBike;
	}
	static long canadaBikesPrice(long firstBikePrice , long secondBikePrice){
		
if(firstBikePrice > 15000){
			System.out.println( "first Bike is more expensive ");
		}
		else{
			System.out.println( "second Bike is more expensive");
		}
		return firstBikePrice;
	}
}