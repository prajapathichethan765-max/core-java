class ATM{
	public static void main(String[] uhe){
		int chooise = 1;
		
		do{
		
			System.out.println("1:check your bank balance");
			System.out.println("2:change you atm pin");
			System.out.println("3:withdrow cash");
			System.out.println("4:select your langvage");
			System.out.println("5:netbanking");
			System.out.println("6:exit");
			
			System.out.println("your choice is ="+chooise);
			
			if(chooise==1){
				System.out.println("1:check your bank balance");
							System.out.println("-------------------");

			}
			else if(chooise==2){
				System.out.println("2:change your atm pin");
							System.out.println("-------------------");

			}
			else if(chooise==3){
				System.out.println("3:withdrow your cash");
							System.out.println("-------------------");

			}
			else if (chooise==4){
				System.out.println("4:select your langvage");
							System.out.println("-------------------");

			}
			else if (chooise==5){
				System.out.println("5:netbanking");
							System.out.println("-------------------");

			}
			else if(chooise==6){
				System.out.println("6:exit");
							System.out.println("-------------------");

			}
			else {
				System.out.println("ivalid input");
			}
			chooise++;
		}
		
		while(chooise<=6);
	}
}