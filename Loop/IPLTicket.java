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
			System.out.println(iplSeats[i]);
		}
		}
}