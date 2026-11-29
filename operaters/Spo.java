class Spo{
public static void main(String[] args){
System.out.println("shop name");
Spo.shopName();
System.out.println("total products");
int products=Spo.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Spo.sales();
System.out.println(sales);
System.out.println("product types");
Spo.types("Ball","Bat","Racket");
System.out.println("product IDs");
Spo.ids(261L,372L,483L);
System.out.println("shop owner");
Spo.owner("Ajay");
System.out.println("available products");
System.out.println(Spo.available(350,75));
System.out.println("product size");
System.out.println(Spo.screen(24.5));
}
static void shopName(){System.out.println("Sports Store");}
static int productCount(){return 350;}
static float sales(){return 32000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}