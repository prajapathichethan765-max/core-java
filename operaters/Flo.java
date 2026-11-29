class Flo{
public static void main(String[] args){
System.out.println("shop name");
Flo.shopName();
System.out.println("total bouquets");
int products=Flo.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Flo.sales();
System.out.println(sales);
System.out.println("flower types");
Flo.types("Rose","Lily","Tulip");
System.out.println("flower IDs");
Flo.ids(211L,322L,433L);
System.out.println("shop owner");
Flo.owner("Asha");
System.out.println("available flowers");
System.out.println(Flo.available(120,30));
System.out.println("flower size");
System.out.println(Flo.screen(15.5));
}
static void shopName(){System.out.println("Flower Shop");}
static int productCount(){return 120;}
static float sales(){return 9500.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}