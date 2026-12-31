class WaterBottelRunner{
	public static void main(String[] ku){
		WaterBottel.nameOfBrand();
		System.out.println(WaterBottel.priceOfBottel());
		WaterBottel.quntityOfBottels("500ml" , "1000ml" , "2000ml");
		System.out.println(WaterBottel.pricesOfBottles(10 , 15 , 20));
	}
}