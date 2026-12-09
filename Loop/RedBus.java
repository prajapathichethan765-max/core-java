class RedBus{
  static String[] seats = new String[20];
  static int count = 0;
  
  static void seatsReaseve(String name){
  
  if(count<20){ // create
	  seats[count] = name;
	
	  System.out.println("seat is reserved to :"+name);
	    count++;
  }
  }
  static void book(){ // read
  
  for(int i=0 ; i<20 ; i++){
	  int a = i+1;
	  
	  System.out.println("seat number is="+a  + "----------" +seats[i]);
  
  }
  }
  static void updateName(int seatNo , String newName){
	  	  System.out.println("-------------------before uppdating-----------");

	  if(seatNo!=0 && seatNo<=20){ // update
		  int a = seatNo-1;
		  seats[a]=newName;
	  }
	  System.out.println("-------------------after uppdating-----------------");
  }
  
  static void deleteSeat(int seatNo){ // delet
	  if(seatNo!=0 && seatNo <= 20 && seatNo<count && seats[seatNo-1] != null){
	  
	  seats[seatNo - 1] = null;
	  System.out.println("seat has deleted");
	  }
	  else{
		  System.out.println("seat not found");
	  }
	  
	  
  }

	  
  //  seats[seatNo-1] != null ;= ye hamne kyu use kiya hai bole to aagar deleted seat ko phir delete comman de to null!=null aayega and else part exceute hojayega
  
  
  static void selectSeat(int seatNo , String newName){  // selecting seat by own
	  if(seatNo>count && seatNo<=20 && seatNo!=0 && seats[seatNo-1]== null){
	  
	  seats[seatNo - 1] = newName;  
	  System.out.println("seat has booked");
	  }
	  else{
		  System.out.println("seat is already booked");
	  }
  }
}
  


  