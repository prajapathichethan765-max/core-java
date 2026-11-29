class Mus{
public static void main(String[] args){
System.out.println("shop name");
Mus.shopName();
System.out.println("total instruments");
int products=Mus.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Mus.sales();
System.out.println(sales);
System.out.println("instrument types");
Mus.types("Guitar","Piano","Drums");
System.out.println("instrument IDs");
Mus.ids(251L,362L,473L);
System.out.println("shop owner");
Mus.owner("Shreya");
System.out.println("available instruments");
System.out.println(Mus.available(180,45));
System.out.println("instrument size");
System.out.println(Mus.screen(12.5));
}
static void shopName(){System.out.println("Music Store");}
static int productCount(){return 180;}
static float sales(){return 27000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}