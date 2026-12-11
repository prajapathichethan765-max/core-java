class DominosBookingRunner{
	public static void main(String[] jg){
		DominosBooking.orderNumbers(10);
		DominosBooking.orderNumbers(20);
		DominosBooking.orderNumbers(30);
		DominosBooking.orderNumbers(40);
		DominosBooking.orderNumbers(50);
		DominosBooking.orderNumbers(60);
		DominosBooking.orderNumbers(70);
        DominosBooking.displayTheOrder();
		
		 DominosBooking.updateTheOrder( 1 , 90);
		 DominosBooking.displayTheOrder();
		 
		 DominosBooking.deleteOrder(5);
		 DominosBooking.displayTheOrder();
	/*	DominosBooking.selectTheOrderNumberAndOrder(11 , 100);
			 DominosBooking.displayTheOrder();*/
	}
}



