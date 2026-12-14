class IPLTicketRunner{
	public static void main(String[] lih){
		IPLTicket.seats("cheethan");
		IPLTicket.seats("mohan");
		IPLTicket.seats("ankit");
		IPLTicket.seats("chiru");
		IPLTicket.seats("dilip");
		IPLTicket.seats("sachin");
		IPLTicket.seats("lovkush");
		IPLTicket.seats("yadav");
		
		IPLTicket.nameOfGuys();
		
		IPLTicket.updateNames(1 , "chethan prajapathi");
		IPLTicket.nameOfGuys();
		
		IPLTicket.deleteName(3);
		IPLTicket.nameOfGuys();
		
		IPLTicket.selectSeat(1 , "ambuja");
				IPLTicket.nameOfGuys();

		

	}
}