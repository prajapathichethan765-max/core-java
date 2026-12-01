class Increment{
	public static void main(String[] kjgd){
		int a= 10;
		int b= 17;
		int c = 27;
		
		int d = --c - ++a; //26 - 11 = 15
		int e = --d + b++; // 14 + 17 = 31
		int f = --b + ++c - --d + ++a; // 17 + 27 - 13+12 = 44 - 1 = 43
		int g= --b + ++c - --d + ++a; // 16 + 28 - 12 + 13 = 29 +16 = 45
		System.out.println( a);
		System.out.println( b);
		System.out.println( c);
		System.out.println( d);
		System.out.println( e);
		System.out.println( f);
		System.out.println( g); 
	}
}