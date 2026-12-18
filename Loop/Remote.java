class Remote{
	Remote(){
		System.out.println("construtor without argument");
		new Remote("TATA SKY");
	}
	Remote(String brandOfRemote){
		System.out.println("brand Of Remote is =" + brandOfRemote );
		new Remote(35);
	}
	Remote(int numOfButtons){
		System.out.println("num Of Buttons = " + numOfButtons);
		new Remote("black" , 3.5f);
	}
	Remote(String colorOfRemote , float height){
		System.out.println("color Of Remote = " + colorOfRemote);
		System.out.println("height of Remote = " + height +"cm");
		new Remote(2L);
	}
	Remote(long numOfCells){
		System.out.println("num Of Cells = "+numOfCells);
		new Remote(false);
	}
	Remote(boolean isWireLess){
		System.out.println("is it wireless" + isWireLess);
	}
}

		