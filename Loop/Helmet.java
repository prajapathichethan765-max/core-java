class Helmet{
	Helmet(){
		System.out.println("construtor without argument or default construtor");
		
		new Helmet(true);
		
	}
	Helmet(boolean isCertified){

     System.out.println("is Certified =  "+ isCertified);	
	new Helmet("dot , ece");
	}
	
	Helmet(String nameOfCertificetion){
	System.out.println("name Of Certificetion is ="+nameOfCertificetion);
	new Helmet(10000);
	
	}
	Helmet(int priceOfHelmet){
	System.out.println("price Of Helmet = "+priceOfHelmet);
	new Helmet(true , "black");	
	}
	Helmet(boolean iswaterProfe , String colorOfHelmet){
		System.out.println("is helmet is water profe="+iswaterProfe);
		System.out.println("color of helmet = " + colorOfHelmet);
		new Helmet(2L);
	}

	Helmet(long numOfVisers){
		System.out.println("num Of Visers ="+numOfVisers);
	}
		
	
	}
		