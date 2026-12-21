class MatchBoxx{
	MatchBoxx(){
		new MatchBoxx("meow");
		new MatchBoxx(27);
		new MatchBoxx(true);
		new MatchBoxx("sqare" , 1);
		new MatchBoxx(0.2f);
		
	}
	MatchBoxx(String brandOfMatchBox){
		System.out.println("brand Of Match Box =" + brandOfMatchBox);
		
	}
	MatchBoxx(int noOfSticks){
		System.out.println("noo of sticks in a box =" + noOfSticks);
		
	}
	MatchBoxx(boolean isDengerous){
		System.out.println("is Dengerous =" + isDengerous);
		
	}
	MatchBoxx(String shapeOfBox , int priceOfOneBox){
		System.out.println("shape Of Box = " + shapeOfBox);
		System.out.println("price Of One Box = " + priceOfOneBox);
	}
	MatchBoxx(float sizeOfOneStick){
		System.out.println("size Of One Stick =" + sizeOfOneStick + "gm");
	}
}
	
	
	
	