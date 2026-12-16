class Market{
	public static void main(String[] iduv){
		Market.priceOfFish();
	char size = Market.sizeOfFish();
System.out.println(size);

	
	Market.fishBelongTo("indian ocean");
	
	boolean isFishFresh = Market.isFresh(true);
	System.out.println(isFishFresh);
		
		
	}
	
	static void priceOfFish(){
		int price = 200;
		System.out.println(price);
	}
	static char sizeOfFish(){
		char size = 'M';
		return size;
	}
	static void fishBelongTo(String area){
		System.out.println(area);
	}
	static boolean isFresh(boolean isFishFresh){
		
		return isFishFresh;
	}
}

	
	
		