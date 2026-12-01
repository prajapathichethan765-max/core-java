class Chair{
	public static void main(String[] kjsd){
		int chairPrice = 100;
		System.out.println(chairPrice);//100
		
		++chairPrice;
		System.out.println(chairPrice);//99
		
		int chairPrice2 = chairPrice--;
		System.out.println(chairPrice2);//99
		System.out.println(chairPrice);//98
	}
}