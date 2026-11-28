class Fur{
public static void main(String[] args){
System.out.println("shop name");
Fur.shopName();
System.out.println("total furniture");
int products=Fur.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Fur.sales();
System.out.println(sales);
System.out.println("furniture types");
Fur.types("Chair","Table","Sofa");
System.out.println("furniture IDs");
Fur.ids(161L,272L,383L);
System.out.println("shop owner");
Fur.owner("Deepa");
System.out.println("available furniture");
System.out.println(Fur.available(250,35));
System.out.println("furniture size");
System.out.println(Fur.screen(48.5));
}
static void shopName(){System.out.println("Furniture House");}
static int productCount(){return 250;}
static float sales(){return 42000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}