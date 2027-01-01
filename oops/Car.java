class Car{
	static void carInfo(String brandOfCar ){
		System.out.println(brandOfCar);
	System.out.println(	Car.carInfo(200000.23d));
		System.out.println(Car.carInfo("white" , "TUV 300 T8"));
		System.out.println(Car.carInfo(2000 , 3500));
		System.out.println(Car.carInfo("cart" , 10500));
	}
	static double carInfo(double price ){
		return price;
	}
	static String carInfo(String color , String modeName){
		return color + " " + modeName;
	}
	static int carInfo(int enginePower , int fuleTankCapacity){
		System.out.println(enginePower);
		return fuleTankCapacity;
	}
	static String carInfo(String tireBrand , int priceOfTire){
		System.out.println(priceOfTire);
		return tireBrand;
	}
}
	