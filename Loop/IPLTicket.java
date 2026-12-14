class IPLTicket{
	
	
	static	String[] iplSeats = new String[15];
	static int count = 0;
		
		static void seats(String name){
			
			if(count<14){
				iplSeats[0] = name;
				System.out.println("seat is reserved to ="+name);
				
				count++;
			}
			else{
				System.out.println("all seats are reserved");
			}
		}
		static void nameOfGuys(){
		for(int i=0; i<15; i++){
			int a = i+1;
			
			System.out.println("seat number is="+ a + "  " +iplSeats[i]);
		}
		}
		
		static void updateNames(int seatNo ,  String newName){
			System.out.println("----------before updateing-------");
			if(seatNo!=0 && seatNo<=15){
				int index = seatNo-1;
				iplSeats[index]=newName;
				
			}
			System.out.println("---------afterr updating--------");
				
		}
		static void deleteName(int seatNo){
			if(seatNo!=0 && seatNo<=15 && seatNo<count && iplSeats[seatNo - 1] != null   ){
			
			iplSeats[seatNo-1] = null;
			System.out.println("seat is deleted");
			}
			else{
			System.out.println(" seat not found");
		}
		}
static void selectSeat(int seatNo , String name){
//if(seatNo!=0 && seatNo<=15 && seatNo>count){
if(iplSeats[seatNo-1]==null){
iplSeats[seatNo-1] = name;
System.out.println("seat booked");
}
else{
System.out.println("seats are full");		
}
}

}