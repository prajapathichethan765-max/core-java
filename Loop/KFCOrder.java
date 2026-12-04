class KFCOrder{
	public static void main(String[] kdjf){
		int steps = 1;
		do{
			System.out.println("1: select the items");
			System.out.println("2: select the offer");
			System.out.println("3: add to chart");
			System.out.println("4: pay the bill");
			System.out.println("5: exit");
			
			switch(steps){
				
				case 1:
				System.out.println("-------------");
				System.out.println("1: select the iteams");
				System.out.println("--------------------");
				break;
				case 2:
				System.out.println("-------------");
				System.out.println("2: select the offer");
				System.out.println("--------------------");
				break;
				case 3:
				System.out.println("-------------");
				System.out.println("3: add to chart");
				System.out.println("--------------------");
				break;
				case 4:
				System.out.println("-------------");
				System.out.println("4: pay the amount");
				System.out.println("--------------------");
				break;
				case 5:
				System.out.println("-------------");
				System.out.println("exit");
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