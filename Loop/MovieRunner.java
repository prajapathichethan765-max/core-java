class MovieRunner {
    public static void main(String[] args) {
        MovieTheatre.ticketReserved("Chethan");
        MovieTheatre.ticketReserved("Sanjana");
        MovieTheatre.ticketReserved("Sachin");
        MovieTheatre.ticketReserved("Mira");
        MovieTheatre.showTickets();
		
		MovieTheatre.updateName(1 , "chethan prajapathi");
		MovieTheatre.updateName(2 , "sanjana prajapathi");
		MovieTheatre.updateName(3 , "Sachin prajapathi");
		MovieTheatre.updateName(4 , "mira prajapathi");
    }
}
