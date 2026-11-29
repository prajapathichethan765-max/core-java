class Sta{
public static void main(String[] args){
System.out.println("shop name");
Sta.shopName();
System.out.println("total items");
int products=Sta.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Sta.sales();
System.out.println(sales);
System.out.println("product types");
Sta.types("Pen","Notebook","Pencil");
System.out.println("product IDs");
Sta.ids(241L,352L,463L);
System.out.println("shop owner");
Sta.owner("Ravi");
System.out.println("available items");
System.out.println(Sta.available(700,160));
System.out.println("pen length");
System.out.println(Sta.screen(20.5));
}
static void shopName(){System.out.println("Stationery Shop");}
static int productCount(){return 700;}
static float sales(){return 11000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}