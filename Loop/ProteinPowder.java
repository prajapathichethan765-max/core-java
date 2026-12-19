class ProteinPowder{
	ProteinPowder(){
		System.out.println("default constructor");
		new ProteinPowder()
	}
	ProteinPowder(String brand){
		System.out.println("brand of Protein Powder = "+brand);
	}
	ProteinPowder(int price){
		System.out.println("price of Protein Powder = "+price);
	}
	ProteinPowder(boolean isAvailable){
		System.out.println("is available = "+isAvailable);
	}
	ProteinPowder(long calories){
		System.out.println("calories per scoop = "+calories);
	}
	ProteinPowder(byte numOfProtein){
		System.out.println("protein per scoop = "+numOfProtein);
	}
}