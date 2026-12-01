class SmartTv{
	public static void main(String[] jhgf){
		int a = 1;
		int b= 2;
		int c= 1;
		a++;//2
		b++;//3
		c++;//2
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		c= a+b; //5
		System.out.println(c); //5
		int d= c-- + --a;//4
		System.out.println(d);//
		System.out.println(c);//4
		System.out.println(b);//3
		System.out.println(a);//1
	}
}