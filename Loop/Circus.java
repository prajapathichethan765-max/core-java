class Circus{
	static String[] seats={"chethan" , "sanjana","sachin","lovkush","mira","sunita","kusam","sher singh","pankaj","sunita","babitha"};
	static int count = 0;
	static void seatsReaserved(String name){
		if(count<10){
			seats[0]= name;
			System.out.println("seat is resereved to="+name);
			count++;
		}
		else{
			System.out.println("seats are full");
		}
	}
	static void seat(){
		for(int i=0; i<=10; i++){
			System.out.println(seats[i]);
		}
	}
}
	