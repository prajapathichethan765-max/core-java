class BurgerKing{
	public static void main(String[] hgs){
		int choice = 1;
		do{
			System.out.println("1:enter veg or non veg");
			System.out.println("2:select the item");
			System.out.println("3:select combo");
			System.out.println("4:select offer");
			System.out.println("5: total bill");
			System.out.println("6: payment format");
			System.out.println("place order and exit");
			
			if(choice == 1){
				System.out.println("------------");
							System.out.println("1:enter veg or non veg");
			}
			else if(choice == 2){
								System.out.println("------------");
			System.out.println("2:select the item");
			}
			else if(choice==3){
												System.out.println("------------");
			System.out.println("3:select combo");
			}
			else if(choice==4){
															System.out.println("------------");
				System.out.println("4:select offer");
			}
			else if(choice==5){
																	System.out.println("------------");
					System.out.println("5: total bill");
			}
			else if (choice==6){
																		System.out.println("------------");
						System.out.println("6: payment format");
			}
			else if(choice==7){
																						System.out.println("------------");
			System.out.println("place order and exit");
			}
			else{
				System.out.println("invalid input");
			}
			choice++;
		}
		while(choice<=7);
	}
}
