class Helmett{
	Helmet(){
		new Helmet("Vega");
		new Helmet(1500);
		new Helmet(true);
		new Helmet("Black", 2);
		new Helmet(1.5f);
	}
	Helmet(String brand){
		System.out.println("brand of helmet = "+brand);
	}
	Helmet(int price){
		System.out.println("price of helmet = "+price);
	}
	Helmet(boolean isISI){
		System.out.println("is ISI certified = "+isISI);
	}
	Helmet(String color, int size){
		System.out.println("color of helmet = "+color);
		System.out.println("size of helmet = "+size);
	}
	Helmet(float weight){
		System.out.println("weight of helmet = "+weight+" kg");
	}
}
