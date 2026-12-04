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
	  System.out.println(seats[i]);
  
  }
  }
}
 

  