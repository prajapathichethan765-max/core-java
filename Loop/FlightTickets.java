class FlightTickets{

		static String[] seats = new String[15];
		static int count = 0;
		
		static void seatsReserved(String name){
			if(count<15){
				seats[count] = name;
				System.out.println("seat is reserved to="+name);
				count++;
			}
			else{
				System.out.println("seats are full");
			}
		}
		static void seat(){
			for(int i=0; i<count; i++){
				int a =i+1;
				
			System.out.println("seat number is ="+ a + " " + seats[i]);
		}
	}
	static void updateName(int seatNum , String newName){
		if(seatNum!=0 && seatNum<=15){
			System.out.println("-----------before updateing");
			int index = seatNum-1;
			seats[index] = newName;
			index++;
			System.out.println(newName);
			System.out.println("----------after updateing ----------");
		}
	}
	static void shiftThenDelet(int seatNum){
		
	int a = seatNum-1;
	if(seatNum>0 && seatNum<=count-1 && seats[seatNum-1]!=null){
	
	for(int i = 1 ; i<=count-1 ; i++){
		seats[i] = seats[i+1];
		
	}
	seats[count-1]= null;
	}
	}
}