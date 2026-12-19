class MobliePhone{
	MobliePhone(){
	new	MobliePhone("redmi note 13pro 5g");
	new	MobliePhone("black" , 264);
	new	MobliePhone("12 gb" , 8);
	new	MobliePhone(300000L);
		
	}
	MobliePhone(String modleName){
		System.out.println("mobile modle name = " + modleName);
	}
	MobliePhone(String color , int storage){
		System.out.println("color of mobile is ="+color);
		System.out.println("storage of mobile is ="+storage);
	}
	
	MobliePhone(String ram  , short rom){
		System.out.println("ram is = "+ ram);
		System.out.println("rom is = "+ rom);
	}
	MobliePhone(long price){
		System.out.println( "price of mobile is ="+price);
	}
}

	
		