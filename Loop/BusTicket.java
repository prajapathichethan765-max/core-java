class BusTicket{
	public static void main(String[] ahs){
		int steps= 1;
		do{
			System.out.println("1: choose pick up location");
			System.out.println("2: choose destination");
			System.out.println("3: choose date ");
			System.out.println("4:choose bus ac or non ac");
			System.out.println("5:choose travles");
			System.out.println("6:chick amount");
			System.out.println("7:book and exit");
			
			if(steps == 1){
				System.out.println("---------------------");

			System.out.println("1: choose pick up location");
		System.out.println("------------------------");
			}
			else if(steps == 2){
				System.out.println("------------------");
			
			System.out.println("2: choose destination");
			System.out.println("--------------------------");
			}
			else if(steps == 3){
				System.out.println("------------------------");

			System.out.println("3: choose date ");
			System.out.println("--------------------------");
			}
			else if(steps == 4){
				System.out.println("-------------------------");
				
			System.out.println("4:choose bus ac or non ac");
			System.out.println("-------------------------");
			}
			else if(steps == 5){
			System.out.println("---------------------------");
			
			System.out.println("5:choose travles");
		}
		else if(steps == 6){
			System.out.println("---------------------------");
			
			System.out.println("6:chick amount");
			System.out.println("---------------------");
		}
		else {
			System.out.println("-------------------");
			System.out.println("book and exit");
		}
		steps++;
		}
		while(steps<=7);
	}
}

			
			