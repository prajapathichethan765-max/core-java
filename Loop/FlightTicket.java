class FlightTicket{
	public static void main(String[] dhf){
		int choice = 1;
		do{
			System.out.println("1: select the destination ");
			System.out.println("2: select the date ");
			System.out.println("3: check the price");
			System.out.println("4: pay the amount");
			System.out.println("5: download the ticket");
			
			if(choice == 1){
				System.out.println("--------------");
				System.out.println("1: select the destination");
			}
			else if(choice == 2){
				System.out.println("--------------");
				System.out.println("2: select the date ");
			}
			else if(choice == 3){
				System.out.println("-----------------");
				System.out.println("3: check the price");
			}
			else if(choice == 4){
				System.out.println("-----------------");
				System.out.println("4: pay the amount");
			}
			else if (choice == 5){
				System.out.println("----------------");
				System.out.println("5: download the ticket");
			}
			else{
				System.out.println("invalid input");
			}
			choice++;
		}
		while(choice<=5);
	}
}

