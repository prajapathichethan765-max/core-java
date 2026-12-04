class SmartMart{
	public static void main(String[] kdugf){
		int steps = 1;
		do{
			System.out.println("1: select the item ");
			System.out.println("2: remove the item ");
			System.out.println("3: pay the amount");
			System.out.println("4: get the recipt");
			System.out.println("5: exit");
			
			switch(steps){
				case 1:
				System.out.println("------------------");
				System.out.println("1: select the item");
				System.out.println("------------------");
				break;
				case 2:
				System.out.println("------------------");
				System.out.println("2: remove the item");
				System.out.println("------------------");
				break;
				case 3:
				System.out.println("------------------");
				System.out.println("3: pay the amount");
				System.out.println("------------------");
				break;
				case 4:
				System.out.println("------------------");
				System.out.println("4: get the recipt");
				System.out.println("------------------");
				break;
				case 5:
				System.out.println("------------------");
				System.out.println("exit");
				System.out.println("------------------");
				break;
				default:
				System.out.println("------------------");
				System.out.println("invalid input");
				System.out.println("------------------");
			}
			steps++;
		}
		while(steps <= 5);
	}
}
				