class Soap{
	String brand;
	int price;
	String smell;
	float weight ;
	String color;
	char size;
	
	Soap(String brand , int price , String smell , float weight , String color , char size){
		System.out.println(brand + " " + price + " " + smell + " " + weight +  " " + color + " " + size);
		System.out.println(this.brand + " " + this.price + "  "+ this.smell + " " + this.weight + " "+ this.color+ " " +this.size);
		this.brand = brand;
		this.price = price;
		this.size = size ; 
		this.smell = smell ; 
		this.weight = weight;
		this.color = color;
				System.out.println(this.brand + " " + this.price + "  "+ this.smell + " " + this.weight + " "+ this.color+ " " +this.size);
		System.out.println(brand + " " + price + " " + smell + " " + weight +  " " + color + " " + size);

		
		
	}
}