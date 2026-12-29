class GasRunner{
	public static void main(String[] yg){
	   Gas gasOne = new Gas("HP" , 1999 , 23.5f , "red" , "methain");
	   System.out.println(gasOne.brand);
	   System.out.println(gasOne.price);
	   System.out.println(gasOne.weightInKG);
	   System.out.println(gasOne.color);
	   System.out.println(gasOne.gasUsed);
	   
	   
	   Gas gasTwo = new Gas("INDIAN" , 2900 , 75.5f , "DRAK RED" , "ethan  & methain");
	   System.out.println(gasTwo.brand + " " + gasTwo.price + " " + gasTwo.weightInKG+ " " + gasTwo.color + " " + gasTwo.gasUsed);
	   
	}
}