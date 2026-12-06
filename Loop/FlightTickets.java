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
			System.out.println(seats[i]);
		}
	}
}