class RedBus{
  static String[] seats = new String[20];
  static int count = 0;
  
  static void seatsReaseve(String name){
  
  if(count<20){
	  seats[count] = name;
	
	  System.out.println("seat is reserved to :"+name);
	    count++;
  }
  }
  static void book(){
  
  for(int i=0 ; i<count ; i++){
	  int a = i+1;
	  
	  System.out.println("seat number is="+a  + "----------" +seats[i]);
  
  }
  }
  static void updateName(int seatNo , String newName){
	  	  System.out.println("-------------------before uppdating-----------");

	  if(seatNo!=0 && seatNo<=20){
		  int a = seatNo-1;
		  seats[a]=newName;
	  }
	  System.out.println("-------------------after uppdating-----------------");
  }
}
	  
  
  
  


  