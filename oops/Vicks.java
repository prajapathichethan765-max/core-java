class Vicks{
	String brand ;
	int price;
	String bodyType;
	String bodyColor;
	boolean isStrong;
	boolean canBabiesuse;
	Vicks(String brand , int price , String bodyType , String bodyColor , boolean isStrong , boolean canBabiesuse){
		System.out.println(brand + " " + price + " " + bodyType + " " + bodyColor + " " + isStrong + " " + canBabiesuse);
		System.out.println(this.brand + "  , " + this.bodyType + "  "  + this.price +  " " + this.bodyColor + " " + isStrong + " " +canBabiesuse);
        this.brand = brand ;
		this.price = price;
		this.bodyType = bodyType ;
		this.bodyColor = bodyColor;
		this.isStrong = isStrong;
		this.canBabiesuse = canBabiesuse;
		System.out.println(brand + " " + price + " " + bodyType + " " + bodyColor + " " + isStrong + " " + canBabiesuse);
		System.out.println(this.brand + "  , " + this.bodyType + "  "  + this.price +  " " + this.bodyColor + " " + isStrong + " " +canBabiesuse);
       
 		
	}
	
}