class PerfumeRunner{
	public static void main(String[] ku){
		  Perfume objectOne = new Perfume("DENVE" , "ROSE" , 456 , 56.2f , "12 - 2 - 2026" , "11-2 - 2027");
		  System.out.println(objectOne.brand + " " + objectOne.smell + " " + objectOne.price + " " + objectOne.weight+" " + objectOne.madeDate +""+objectOne.expiredDate);
		  
		 Perfume objectTwo = new Perfume("oscar" , "diamond" , 300 , 23.2f , "30 - 2  - 2026 " , "7-3-2027");
		  System.out.println(objectTwo.brand + " " + objectTwo.smell + " " + objectTwo.price + " " + objectTwo.weight+" " + objectTwo.madeDate +""+objectTwo.expiredDate);
		 Perfume objectThree = new Perfume(" fopg " , "fishi" , 340 , 34.5f ,  "31 - 12 - 2026" , "6 -5-2027");
		 System.out.println(objectThree.brand + " " + objectThree.smell + " " + objectThree.price + " " + objectThree.weight+" " + objectThree.madeDate +""+objectThree.expiredDate);
	}
}
