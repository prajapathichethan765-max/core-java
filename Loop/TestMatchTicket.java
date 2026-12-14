class TestMatchTicket{
	static String[] seats = new String[16];
	static int count = 0;
	
	static void seatsReserved(String name){
		if(count<15){
		seats[count] = name;
		System.out.println("seat is reserved to = "+name);
		count++;
		}
		else{
			System.out.println("seats are full");
		}
	}
	static void seat(){
		for(int i=0 ; i<count ; i++){
			int a = i+1;
			
			System.out.println("seat no is="+a + " " + seats[i]);
		}
	}
		static void updateNames(int seatNO , String newName){
			if(seatNO>=0 && seatNO<=16){
				System.out.println("-----before updateing-------");
				seats[count] = newName;
				System.out.println(newName);
				count++;
				System.out.println("-----after updateing-------");
			}
		}
		
		static void deleteName(int seatNO){
			if(seatNO !=0 && seatNO <=16 && seatNO<count && seats[seatNO-1] !=null){
				
				seats[seatNO-1] = null;
				System.out.println("seat hhas been deleted");
				
			}
			else{
			System.out.println("seat not found");
			}
		}
		
		static void selectSeat(int seatNO ,  String name){
			if(seats[seatNO-1] == null){
			
			seats[seatNO-1] = name;
			System.out.println("seat is booked");
		}
		else{
			System.out.println("seat is all ready booked");
		}
}
}

	
	