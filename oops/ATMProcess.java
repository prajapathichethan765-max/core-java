class ATMProcess{
	static int pin = 1209;
	static void nameOfBank(){
		String bankName = "union bank of india";
		System.out.println(bankName);
	}
	static int atmPin(){
		int pin = 1209;
		return pin;
	}
	static void pinProcess(  ){
		System.out.println(ATMProcess.pin);
		
		System.out.println("insert the card");
		System.out.println("enter the correct pin");
		
		if(pin == 1209){
			System.out.println("pin is correct and proced for next step");
		}
		else{
			System.out.println("pin is incorect");
		}
	}
	static String withDroeProcess(int amount){
		if(amount <= 10000){
			return"processing your amount";
		}
		else {
			return "inavlid input";
		}
	}
}
			
		