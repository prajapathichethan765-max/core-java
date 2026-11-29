class Clt{
public static void main(String[] args){
System.out.println("shop name");
Clt.shopName();
System.out.println("total clothes");
int products=Clt.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Clt.sales();
System.out.println(sales);
System.out.println("clothing types");
Clt.types("Shirt","Jeans","Jacket");
System.out.println("product IDs");
Clt.ids(281L,392L,503L);
System.out.println("shop owner");
Clt.owner("Manoj");
System.out.println("available clothes");
System.out.println(Clt.available(900,200));
System.out.println("cloth size");
System.out.println(Clt.screen(32.5));
}
static void shopName(){System.out.println("Clothing Store");}
static int productCount(){return 900;}
static float sales(){return 38000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}