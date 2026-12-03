class RailwayTicket{
	public static void main(String[] args){
		int choice = 1;
		do{
			System.out.println("1: enter passenger name");
			System.out.println("2: select destination");
			System.out.println("3: select train");
			System.out.println("4: select seat");
			System.out.println("5: total ticket price");
			System.out.println("6: payment method");
			System.out.println("7: confirm ticket and exit");

			if(choice == 1){
				System.out.println("------------");
				System.out.println("1: enter passenger name");
			}
			else if(choice == 2){
				System.out.println("------------");
				System.out.println("2: select destination");
			}
			else if(choice == 3){
				System.out.println("------------");
				System.out.println("3: select train");
			}
			else if(choice == 4){
				System.out.println("------------");
				System.out.println("4: select seat");
			}
			else if(choice == 5){
				System.out.println("------------");
				System.out.println("5: total ticket price");
			}
			else if(choice == 6){
				System.out.println("------------");
				System.out.println("6: payment method");
			}
			else if(choice == 7){
				System.out.println("------------");
				System.out.println("confirm ticket and exit");
			}
			else{
				System.out.println("invalid input");
			}
			choice++;
		}
		while(choice <= 7);
	}
}