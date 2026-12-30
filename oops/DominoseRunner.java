class DominoseRunner{
	public static void main(String[] ku){
		  String list = Dominose.avilablePizza();
		  System.out.println(list);
		  Dominose.price();
		  Dominose.billAmount(365.7f);
		  boolean isDeliverd = Dominose.isDeliverd(true , false);
		  System.out.println(isDeliverd);
	}
}
		  