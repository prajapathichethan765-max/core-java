class Belt{
	Belt(){
		new Belt("men ware");
		new Belt(true);
		new Belt(true , 150);
		new Belt(true , "black");
		
	}
	Belt(String brandName){
		System.out.println("brand Name os belt="+brandName);
	}
	Belt(boolean isMetalUsed){
		System.out.println("is Metal Used="+isMetalUsed);
	}
	Belt(boolean isLeyderUsed , int price){
		System.out.println("is LeyderUsed and price ="+isLeyderUsed + " , " + price);
	}
	Belt(boolean isusedInPant , String color){
		System.out.println("is used In Pant="+isusedInPant+ " , " + color );
	}
}
	
		