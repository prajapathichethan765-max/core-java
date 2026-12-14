class TestMatchTicketRunner{
	public static void main(String[] kug){
		TestMatchTicket.seatsReserved("mafiya");
		TestMatchTicket.seatsReserved("amershpuri");
		TestMatchTicket.seatsReserved("anli");
		TestMatchTicket.seatsReserved("dhonii");
		TestMatchTicket.seatsReserved("msd");
		TestMatchTicket.seatsReserved("ms dhoni");
		TestMatchTicket.seatsReserved("mahender shing dhoni");
		TestMatchTicket.seat();
		
		
		TestMatchTicket.updateNames(0 , "golu");
				TestMatchTicket.updateNames(1 , "lipu");
				TestMatchTicket.updateNames(2 , "jagan");
				TestMatchTicket.updateNames(3 , "alexa");
				TestMatchTicket.updateNames(4 , "uday");
				TestMatchTicket.updateNames(5 , "chandan");
				TestMatchTicket.updateNames(6 , "gagana");
				TestMatchTicket.updateNames(7 , "harshita");
				TestMatchTicket.seat();
				
				TestMatchTicket.deleteName(3);
				TestMatchTicket.seat();
				TestMatchTicket.selectSeat(3 , "virat");
								TestMatchTicket.seat();


	
	}
}
