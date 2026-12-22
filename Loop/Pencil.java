class Pencil{
	Pencil(){
		new Pencil("Apsara");
		new Pencil(10);
		new Pencil(true);
		new Pencil("Round", 5);
		new Pencil(7.5f);
	}
	Pencil(String brand){
		System.out.println("brand of pencil = "+brand);
	}
	Pencil(int price){
		System.out.println("price of pencil = "+price);
	}
	Pencil(boolean isSharp){
		System.out.println("is sharp = "+isSharp);
	}
	Pencil(String shape, int quantity){
		System.out.println("shape of pencil = "+shape);
		System.out.println("quantity = "+quantity);
	}
	Pencil(float length){
		System.out.println("length of pencil = "+length+" cm");
	}
}
