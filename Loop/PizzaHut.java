class PizzaHut{
	public static void main(String[] args){
		int choice = 1;
		do{
			System.out.println("1: select veg or non veg");
			System.out.println("2: select pizza");
			System.out.println("3: select side dish");
			System.out.println("4: select offer");
			System.out.println("5: total bill");
			System.out.println("6: payment method");
			System.out.println("7: place order and exit");

			if(choice == 1){
				System.out.println("------------");
				System.out.println("1: select veg or non veg");
			}
			else if(choice == 2){
				System.out.println("------------");
				System.out.println("2: select pizza");
			}
			else if(choice == 3){
				System.out.println("------------");
				System.out.println("3: select side dish");
			}
			else if(choice == 4){
				System.out.println("------------");
				System.out.println("4: select offer");
			}
			else if(choice == 5){
				System.out.println("------------");
				System.out.println("5: total bill");
			}
			else if(choice == 6){
				System.out.println("------------");
				System.out.println("6: payment method");
			}
			else if(choice == 7){
				System.out.println("------------");
				System.out.println("place order and exit");
			}
			else{
				System.out.println("invalid input");
			}
			choice++;
		}
		while(choice <= 7);
	}
}