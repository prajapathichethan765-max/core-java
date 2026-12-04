class FoodCourt{
	public static void main(String[] uhdf){
		int steps = 1;
		do{
			System.out.println("1:select the iteams");
			System.out.println("2:add to chart");
			System.out.println("3:pay the amount");
			System.out.println("4:get token and exit");
			
			switch(steps){
				case 1:
				System.out.println("-------------");
				System.out.println("1: select the iteams");
				System.out.println("--------------------");
				break;
				case 2:
				System.out.println("-------------");
				System.out.println("2: add to chart");
				System.out.println("--------------------");
				break;
				case 3:
				System.out.println("-------------");
				System.out.println("3: pay the amount");
				System.out.println("--------------------");
				break;
				case 4:
				System.out.println("-------------");
				System.out.println("4: get token and exit");
				System.out.println("--------------------");
				break;
				default:
				System.out.println("-------------");
				System.out.println("invalid input");
				System.out.println("--------------------");
				break;
			}
			steps++;
		}
		while(steps<=5);
	}
}
