class Wat{
public static void main(String[] args){
System.out.println("shop name");
Wat.shopName();
System.out.println("total watches");
int products=Wat.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Wat.sales();
System.out.println(sales);
System.out.println("watch types");
Wat.types("Digital","Analog","Smart");
System.out.println("watch IDs");
Wat.ids(171L,282L,393L);
System.out.println("shop owner");
Wat.owner("Vijay");
System.out.println("available watches");
System.out.println(Wat.available(350,55));
System.out.println("watch size");
System.out.println(Wat.screen(1.5));
}
static void shopName(){System.out.println("Watch Point");}
static int productCount(){return 350;}
static float sales(){return 18000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}