class TripTicketRunner{
	public static void main(String[] gas){
		TripTicket.seatReservation("DHONI");
		TripTicket.seatReservation("KOHLI");
		TripTicket.seatReservation("RUTU");
		TripTicket.seatReservation("SANJU");
		TripTicket.seatReservation("PANDEYA");
		TripTicket.seatReservation("MILER");
		TripTicket.dispay();
		
		TripTicket.updateName( 2 , "VIRAT");
		TripTicket.updateName(5 , "JADEJA");
		TripTicket.dispay();
		
		TripTicket.deleteName(2);
		TripTicket.dispay();


        TripTicket.selectSeat(8 , "SACHIN");
		TripTicket.dispay();
	}
}

