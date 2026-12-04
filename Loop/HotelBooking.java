class HotelBooking{
	public static void main(String[] sjef){
		int steps = 1;
		do{
			System.out.println("1: select the location");
			System.out.println("2: select the room type");
			System.out.println("3: give the details");
			System.out.println("4: pay the amount");
			System.out.println("5: take the recipt");
			System.out.println("6: exit");
			
			if(steps == 1){
				System.out.println("------------------");
		System.out.println("1: select the location");
			System.out.println("------------------");
			}
			else if(steps == 2){
				System.out.println("----------------");
				
			System.out.println("2: select the room type");
			
			System.out.println("---------------------");
			}
			else if(steps == 3){
			System.out.println("-----------------------");
			
			System.out.println("3: give the details");
			
			System.out.println("---------------------");
			}
			else if(steps == 4){
				System.out.println("------------------");
			
			System.out.println("----------------------");
			
			System.out.println("----------------------");
			}
			else if(steps == 5){
				System.out.println("---------------");
			
			System.out.println("5: take the recipt");
			System.out.println("---------------");
			}
			else if(steps == 6){
				
			System.out.println("------------------------");
			System.out.println("6: exit");
			System.out.println("-------------------------");
			}
			else {
				
			System.out.println("invalid");
			System.out.println("---------------------");
			}
			steps++;
		}
		while(steps <=6);
	}
}
