class InstaMartBooking{
	static String[] items=new String[12];
	static int count = 0;
	
	static void Iteams(String itemName){
		if(count>=0){
		items[count] = itemName;
		System.out.println("iteam added");
	}
	else{
		System.out.println("iteam not avilable");
	}
}
static void displayItems(){
	for(int  i = 0 ; i<=count ; i++){
		System.out.println(items[i]);
	}
}
static void updateItems(String newItemName , int itemNo){
	if(itemNo!=0 && itemNo<=count ){
		items[itemNo-1] = newItemName;
		System.out.println("item added");
		System.out.println(items[i]);
	}
	else{
		System.out.println("item not found");
	}
}
static void deleteItem(int itemNo){
	if(itemNo!=0 && itemNo<=count && items[itemNo-1] != null){
		items[itemNo-1] = null;
	}
	else{
		System.out.println("item alredy deleted");
	}
}
}

	
		