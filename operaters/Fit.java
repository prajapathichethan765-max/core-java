class Fit{
public static void main(String[] args){
System.out.println("shop name");
Fit.shopName();
System.out.println("total products");
int products=Fit.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Fit.sales();
System.out.println(sales);
System.out.println("product types");
Fit.types("Dumbbell","Mat","Cycle");
System.out.println("product IDs");
Fit.ids(191L,302L,413L);
System.out.println("shop owner");
Fit.owner("Rakesh");
System.out.println("available products");
System.out.println(Fit.available(200,45));
System.out.println("product size");
System.out.println(Fit.screen(22.5));
}
static void shopName(){System.out.println("Fitness Shop");}
static int productCount(){return 200;}
static float sales(){return 24000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}