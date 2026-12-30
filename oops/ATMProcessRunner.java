class  ATMProcessRunner{
	public static void main(String[] iu){
		ATMProcess.nameOfBank();
		   int pin = ATMProcess.atmPin();
		   System.out.println(pin);
		   ATMProcess.pinProcess();
		   String amount = ATMProcess.withDroeProcess(2500);
		   System.out.println(amount);
	}
}