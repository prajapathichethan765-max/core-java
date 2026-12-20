class Cable{
	Cable(){
		new Cable(23.34f);
		new Cable(2.3d);
		new Cable("bajaj");
		new Cable("black" , 90);
		new Cable(false);
		new Cable("copper" , "rubber");
		
	}
	Cable(float lenghtOfCable){
		System.out.println("lenght Of Cable is ="+lenghtOfCable);
	}
	Cable(double thiknessOfCable){
		System.out.println("thikness Of Cable is="+thiknessOfCable);
	}
	Cable(String brand){
		System.out.println("brand Of cable="+brand);
	}
	Cable(String color , int price){
		System.out.println("color and price of cable ="+color + " , " + price);
	}
	Cable(boolean isdeangeros){
		System.out.println("is cable is dangerous="+isdeangeros);
	}
	Cable(String materialUsedOne , String materialUsedTwo ){
		System.out.println("material used ="+materialUsedOne +" , " + materialUsedTwo);
	}
		
}
	
		