class TripTicket{
	static String[] seats=new String[15];
	static int count = 0;
	
	static void seatReservation(String name){ // creat := booking seat
		if(count<15){
		//int count = 0;
		seats[count]=name;
		System.out.println("seat is reserved to ="+name);
		count++;
		}
		else{
			System.out.println("seat is not reserved");
			}
	}
	static void dispay(){ // dispaying the booked seats
		for(int i = 0; i<15 ; i++){
			int a = i+1;
			System.out.println("seat number is ="+a + "seat is reserved to ="+ seats[i]);
		}
	}
	
	
	static void updateName(int seatNo , String name){ // updateing the names it mean i cancle the ticket the other can book that
		if(seatNo!=0 && seatNo<=15 && seatNo<count){
		seats[seatNo-1] = name;
		System.out.println("seat updated");
		
	}
	else{
		System.out.println("seat not found");
	}
	}
	static void deleteName(int seatNo){ // cancleing the ticket
		if(seatNo!=0 && seatNo<=15 && seatNo<count && seats[seatNo-1] != null){
		
		seats[seatNo-1] = null;
		System.out.println("ticket is cancled");
	}
	else{
		System.out.println("seat not found");
	}
	}
	
	static void selectSeat(int seatNo , String name){
		if(seatNo>count){
		if(seatNo!=0 && seatNo<=15 && seats[seatNo-1] == null){
			
		
		seats[seatNo-1] = name;
		System.out.println("seat is booked");
	}
		}
	else{
		System.out.println("seat is already booked");
	}
	}
}
	
	
	