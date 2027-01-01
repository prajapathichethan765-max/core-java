class ElecticityBill{
	static void electicBillInfo(){
		System.out.println("electic Bill Info");
		System.out.println(electicBillInfo("BSCOM"));
		System.out.println(electicBillInfo(64));
		System.out.println(electicBillInfo(4 , 456.32f));
		System.out.println(electicBillInfo(67243527L));
	}
	static String electicBillInfo(String companyName){
		return "company Name" +  "  :" + companyName ;
	}
	static int electicBillInfo(int wat){
		return wat;
	}
	static float electicBillInfo(int unit , float totalBill){
		System.out.println(unit);
		return totalBill;
	}
	static long electicBillInfo(long billNo){
		return billNo;
	}
}
