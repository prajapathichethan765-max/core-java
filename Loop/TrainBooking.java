class TrainBooking{
		static String[] seats = new String[15];
	static int count = 0;
	
	
	static void seatsReserved(String name){
		if(count<14){
			seats[count] = name;
System.out.println("seat is reserved to"+name);
count++;
		}
else{
System.out.println("seats are full");
}
	}
static void seat(){
for(int i=0 ; i<count ; i++){
	int a = i+1;                //  this is giving becouse to show the seat number and by increasing by one does not effec the index value becouse be are assinging to another veriable
System.out.println("seat number is ="+ a + " " +seats[i]);
}
}
static void updateName(int seatNum , String newName){
	System.out.println("----------after updateing-----");
	if(seatNum!=0 && seatNum<=15){
		
		int index = seatNum - 1 ;
		seats[index] = newName;
		System.out.println(seats[index]);
		System.out.println("-----after updateing------");
		index++;
		
	}
}

	
}	
	