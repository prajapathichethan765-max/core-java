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
		for(int i=0; i<count; i++){
			int a = i+1;
			
			System.out.println("seat number is="+ a + "  " +iplSeats[i]);
		}
		}
		
		static void updateNames(int seatNo ,  String newName){
			System.out.println("----------before updateing-------");
			if(seatNo!=0 && seatNo<=15){
				int index = seatNo-1;
				iplSeats[index]=newName;
				index++;
			}
			System.out.println("---------after updating--------");
				
		}
			
			
			
}