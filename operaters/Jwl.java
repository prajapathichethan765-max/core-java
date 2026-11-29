class Jwl{
public static void main(String[] args){
System.out.println("shop name");
Jwl.shopName();
System.out.println("total jewellery");
int products=Jwl.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Jwl.sales();
System.out.println(sales);
System.out.println("jewellery types");
Jwl.types("Gold","Silver","Diamond");
System.out.println("product IDs");
Jwl.ids(231L,342L,453L);
System.out.println("shop owner");
Jwl.owner("Neha");
System.out.println("available jewellery");
System.out.println(Jwl.available(500,95));
System.out.println("jewellery weight");
System.out.println(Jwl.screen(18.5));
}
static void shopName(){System.out.println("Jewellery Shop");}
static int productCount(){return 500;}
static float sales(){return 45000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}