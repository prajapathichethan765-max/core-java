class Bag{
	Bag(){
		
		System.out.println("constractor with argument");
		new Bag(2000);
		new Bag("wrong", "yelahanka");
		new Bag("black");
		new Bag(5 , 'M');
		new Bag("college bag" , true);
	}
	
	Bag(int price){
		System.out.println("constractor with argument");
		System.out.println("price of the bag is="+ price);
		
	}
	Bag(String brandOfBag , String location){
		System.out.println("constractor with argument");
		System.out.println("brand of the constractor is = " + brandOfBag);
		System.out.println("location os the shop is =" + location);
	}
	Bag(String colorOfBag){
		System.out.println("constractor with argument");
		System.out.println("color Of Bag is = " + colorOfBag);
	}
	Bag(int numOfZips , char sizeOfBag ){
		System.out.println("constractor with argument");
		System.out.println("number of zips = " +numOfZips );
		System.out.println("size is = " + sizeOfBag);
		
	}
	Bag(String typeOfBag , boolean iswaterProfe){
		System.out.println("constractor with argument");
		System.out.println("type bag is =" +typeOfBag);
		System.out.println("is it water profe =" + iswaterProfe );
	}
}
	