class Mixture{
	Mixture(){
		new Mixture("maya");
		new Mixture(170);
		new Mixture(true);
		
	}
	Mixture(String brand){
		System.out.println("brand of Mixture="+brand);
		
	}
	Mixture(int price){
		System.out.println("price of Mixture="+price);
	}
	Mixture(boolean isHealty){
		System.out.println("is Healty="+isHealty);
	}
}