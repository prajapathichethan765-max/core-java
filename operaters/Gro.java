class Gro{
public static void main(String[] args){
System.out.println("shop name");
Gro.shopName();
System.out.println("total items");
int products=Gro.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Gro.sales();
System.out.println(sales);
System.out.println("product types");
Gro.types("Rice","Milk","Vegetables");
System.out.println("product IDs");
Gro.ids(151L,262L,373L);
System.out.println("shop owner");
Gro.owner("Arun");
System.out.println("available items");
System.out.println(Gro.available(1000,210));
System.out.println("product size");
System.out.println(Gro.screen(14.5));
}
static void shopName(){System.out.println("Fresh Grocery");}
static int productCount(){return 1000;}
static float sales(){return 35000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}