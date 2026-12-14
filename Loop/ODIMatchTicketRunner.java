class ODIMatchTicketRunner{
	public static void main(String[] kshd){
		ODIMatchTicket.seatsReserved("chethan");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("mohan");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("ankit");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("yadav");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("tharun");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("tharun.R");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("varn");
		ODIMatchTicket.seat();
		ODIMatchTicket.seatsReserved("dilep");
		ODIMatchTicket.seat();
		
		ODIMatchTicket.updateName( 0 , "chethan prajapathi");
		ODIMatchTicket.updateName( 1 , "mohgan readdy");
		ODIMatchTicket.updateName( 2 , "ankit yadav");
		ODIMatchTicket.updateName( 3 , "yaduvanshi");
		ODIMatchTicket.updateName( 4 , "tharun kumar");
		ODIMatchTicket.updateName( 5 , "tharun.r rajau");
		ODIMatchTicket.updateName( 6 , "varun kumar");
		ODIMatchTicket.seat();
		
		ODIMatchTicket.deleteName(4);
		ODIMatchTicket.seat();
		ODIMatchTicket.selectSeat(11 , "gopal");
		ODIMatchTicket.seat();

	}
}