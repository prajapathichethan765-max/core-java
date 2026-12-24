class BookShop{
	static String[] bookNames = new String[10];
	static int  count = 0;
	
	static void addBookNames(String bookName){
		if(count<=10){
			bookNames[count] = bookName ;
			System.out.println(bookNames[count]);
			count++;
		}
	}
	
	static void diplay(){
		for(int i =0 ; i<count ; i++){
			int a = 1+i;
			System.out.println("books number is " + a + "book name is =" + bookNames[i]);
		}
	}
	
	static void deleteBookName(int bookNum ){
		
		if(bookNum>0 && count<=10 && bookNames[bookNum - 1] != null){
			bookNames[bookNum -1] = null;
		//	System.out.println(bookNames[bookNum -1]);
			
		}
		else{
			System.out.println("book Num not found ");
		}
	}
}
	