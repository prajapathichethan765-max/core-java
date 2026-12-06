
class MovieTheatre {
    static String[] tickets = {"A1","A2","A3","A4","A5","A6","A7","A8","A9","A10"};
    static int count = 0;

    static void ticketReserved(String name) {
        if(count < 10) {
            tickets[count] = name;
            System.out.println("Movie ticket reserved to = " + name);
            count++;
        }
        else {
            System.out.println("Tickets are full");
        }
    }

    static void showTickets() {
        for(int i = 0; i < 10; i++) {
            System.out.println(tickets[i]);
        }
    }
}


    public static void main(String[] args) {
        MovieTheatre.ticketReserved("Chethan");
        MovieTheatre.ticketReserved("Sanjana");
        MovieTheatre.ticketReserved("Sachin");
        MovieTheatre.ticketReserved("Mira");
        MovieTheatre.showTickets();
    }
}
