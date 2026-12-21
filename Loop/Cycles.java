class Cycles{
	static void  cycles(){
		System.out.println("THIS ARE THE BANDS OF CYCLES AND THERE PRICE");
		
		String indianBrand = Cycles.indianBrand("avone");
		System.out.println(indianBrand);
		
		String afganistanBrand = Cycles.afganistanBrand("hero");
		System.out.println(afganistanBrand);
		
		String chinaBrand = Cycles.chinaBrand("bitwin");
		System.out.println(chinaBrand);
		
		
		
	}
	
	static String indianBrand(String indianCycleBrand){
		
		if(indianCycleBrand == "avone"){
			int price = 10000;
			System.out.println(price);
		}
		else{
			System.out.println("it is not an indian brand");
		}
		
		return indianCycleBrand;
	}
	static String afganistanBrand(String afganistanCycleBrand){
		if(afganistanCycleBrand == "hero"){
			int price = 5000;
			System.out.println(price);
		}
		else{
			System.out.println("it is not an afganistan Brand");
		}
		return afganistanCycleBrand;
	}
	static String chinaBrand(String chinaCycleBrand){
		
		if(chinaCycleBrand == "bitwin"){
			int price = 4000;
			System.out.println(price);
		}
		else{
			System.out.println("it is not an china Brand");
		}
		return chinaCycleBrand;
	}
}
