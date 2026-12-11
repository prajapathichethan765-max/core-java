class DominosBooking{
	
	static int[] orderNumbers=new int[15];
	static int count = 0;
	
	static void orderNumbers(int order){
		if(count<=15){
		orderNumbers[count] = order;
		count++;
		}
else{
System.out.println("invalid number");
}
	}
static void displayTheOrder(){
for(int i = 0; i<=count ; i++){
	int a = i+1;
	System.out.println( "order number  ="+ a + "  is   " +orderNumbers[i]);
}
}
static void updateTheOrder(int orderOn , int newOrder){
	if(orderOn<=count && orderOn!=0){
		orderNumbers[orderOn - 1] = newOrder;
		System.out.println("order replaced successfully");
	}
	else{
		System.out.println("order number not found");
	}
}
static void deleteOrder(int orderOn){
	if(orderOn<=count && orderOn!=0 && orderNumbers[orderOn-1] != 0){
		orderNumbers[orderOn-1]= 0;
		System.out.println("order cancled");
	}
	else{
		System.out.println("order already cancled");
	}
}
/*static void selectTheOrderNumberAndOrder(int orderNumber, int newOrder ){
	
	if(orderNumber>0 && orderNumbers[orderNumber-1] == 0){
	orderNumbers[orderNumber-1] = newOrder;
	System.out.println("order selected and ordered successfully");
	}
	else{
		System.out.println("order already booked");
	}
}*/
}
		
	
		
	