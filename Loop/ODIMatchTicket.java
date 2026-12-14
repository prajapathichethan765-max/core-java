class ODIMatchTicket{
static String[] seats = new String[16];
	static int count = 0;
	
	static void seatsReserved(String name){
		if(count<10){
		seats[count] = name;
		System.out.println("seat is reserved to="+name);
		count++;
		}
		else{
			System.out.println("seatss are reserved");
		}
	}
	static void seat(){
		for(int i=0 ; i<16 ; i++){
			int a = i+1;
			
		System.out.println("seat number is="+ a +  " " +  seats[i]);
		}
	}
	
	static void updateName(int seatNo , String newName){
		System.out.println("----------before updateing------------");
		if(seatNo>=0 && seatNo<=10){
			
			int index = 0;
			seats[index] = newName;
			System.out.println(newName);
			index++;
			System.out.println("---------after updateing---------");
		}
		
	}
	
	static void deleteName(int seatNo){
		if(seatNo!=0 && seatNo<=10 && seatNo<count && seats[seatNo - 1] != null){
			seats[seatNo-1] = null;
			System.out.println("seatNo number is deleted");
		}
		else{
			System.out.println("seat not found");
		}
	}
	static void selectSeat(int seatNo , String name){
		if(seatNo!=0 && seatNo<15 && seatNo>count && seats[seatNo-1] == null){
		
		seats[seatNo-1] = name;
		System.out.println("seat is booked");
		}
		else{
			System.out.println("seat is alredy booked");
		}
	}
}
	
		