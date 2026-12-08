
class RailwayStation {
    static String[] tickets = {"R201","R202","R203","R204","R205","R206","R207","R208","R209","R210"};
    static int count = 0;

    static void reserveTicket(String name) {
        if(count < 10) {
            tickets[count] = name;
            System.out.println("Train ticket reserved to = " + name);
            count++;
        }
        else {
            System.out.println("Train tickets are full");
        }
    }

    static void showTickets() {
        for(int i = 0; i < 10; i++) {
            System.out.println(tickets[i]);
        }
    }
	static void updateName(int seatNum , String newName){
		if(seatNum!=0 && seatNum<=10){
			int index = seatNum-1;
			tickets[index] = newName;
			System.out.println(newName);
			System.out.println("---------after updateing------");
		}
	}
	
}

