
class CricketStadium {
    static String[] tickets = {"C301","C302","C303","C304","C305","C306","C307","C308","C309","C310"};
    static int count = 0;

    static void stadiumTicket(String name) {
        if(count < 10) {
            tickets[count] = name;
            System.out.println("Cricket ticket reserved to = " + name);
            count++;
        }
        else {
            System.out.println("Stadium tickets are full");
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


