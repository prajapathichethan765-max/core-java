class PVRTicket{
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
	int a = i+1;
System.out.println("seat number is = "+ a +  " "  +seats[i]);
}
}
static void updateNames(int seatNum , String newName){
	System.out.println("-------------before updateing --------------");
	if(seatNum!=0 && seatNum<=15){
		int index = seatNum-1;
		seats[index] = newName;
				System.out.println(newName);

		index++;
		System.out.println("---------------afterr updateing----------");
	}
}

static void deleteName(int seatNum){
	if( seatNum!=0 && seatNum<=15 && seatNum<count && seats[seatNum-1] !=null){
		
		seats[seatNum-1] = null;
		System.out.println("seat is deleted");
	}
	else{
		System.out.println("seat not found");
	}
}

}