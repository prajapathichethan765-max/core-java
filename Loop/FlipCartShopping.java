class FlipCartShopping{
	public static void main(String[] hg){
		int steps = 1;
		do{
			System.out.println("1: click on search bar");
			System.out.println("2:select the iteam ");
			System.out.println("3:chick the amount");
			System.out.println("4:select the address");
			System.out.println("5:pay the amount");
			System.out.println("6:place the order");
			System.out.println("5:exit");
			
			switch(steps){
				case 1:
				System.out.println("------------------");
				System.out.println("1: click on search bar");
				System.out.println("------------------");
				break;
				case 2:
				System.out.println("------------------");
				System.out.println("2:select the iteam");
				System.out.println("------------------");
				break;
				case 3:
				System.out.println("------------------");
				System.out.println("3:chick the amountr");
				System.out.println("------------------");
				break;
				case 4:
				System.out.println("------------------");
				System.out.println("4:select the addressr");
				System.out.println("------------------");
				break;
				case 5:
				System.out.println("------------------");
				System.out.println("5:pay the amount");
				System.out.println("------------------");
				break;
				case 6:
				System.out.println("------------------");
				System.out.println("6:place the order");
				System.out.println("------------------");
				break;
				case 7:
				System.out.println("------------------");
				System.out.println("6:exit");
				System.out.println("------------------");
				break;
			}
			steps++;
		}
		while(steps<=7);
	}
}