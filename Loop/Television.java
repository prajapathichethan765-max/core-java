class Television{
	Television(){
		new Television("Samsung");
		new Television(35000);
		new Television(true);
		new Television("LED", 43);
		new Television(8.5f);
	}
	Television(String brand){
		System.out.println("brand of TV = "+brand);
	}
	Television(int price){
		System.out.println("price of TV = "+price);
	}
	Television(boolean isSmart){
		System.out.println("is smart TV = "+isSmart);
	}
	Television(String type, int size){
		System.out.println("type of TV = "+type);
		System.out.println("size of TV = "+size+" inches");
	}
	Television(float rating){
		System.out.println("rating of TV = "+rating);
	}
}
