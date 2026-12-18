class Instagram{
	Instagram(){
		new Instagram("chethanPrajapathi");
		new Instagram(7325);
		new Instagram(false);
		new Instagram(7653317L);
		
	}
	Instagram(String id){
		System.out.println("id" + id);
		
	}
	Instagram(int password){
		System.out.println(password);
		
	}
	
	Instagram(boolean isSecure){
		System.out.println(isSecure);
		
	}
	Instagram(long phoneNum){
		System.out.println(phoneNum);
	}
}