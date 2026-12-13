class InstaMartBookingRunner{
	public static void main(String[] yg){
		InstaMartBooking.Iteams("chips");
		InstaMartBooking.Iteams("lays");
		InstaMartBooking.Iteams("juise");
		InstaMartBooking.Iteams("fruit");
		InstaMartBooking.Iteams("cake");
		InstaMartBooking.Iteams("chhocolate");
		InstaMartBooking.Iteams("icw-Cream");
		InstaMartBooking.displayItems();
		InstaMartBooking.updateItems("cup-cake" , 3);
		InstaMartBooking.displayItems();
		InstaMartBooking.deleteItem(6);
		InstaMartBooking.displayItems();
	}
}

