class Board{
	public static void main(String[] khef){
		int boardPrice= 100;
		System.out.println(boardPrice);//100
		boardPrice++;
		System.out.println(boardPrice);//101
		
		
		int boardPrice2= boardPrice++;
		System.out.println(boardPrice2);//101
		System.out.println(boardPrice);//102
	}
}