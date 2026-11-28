class Bag{
public static void main(String[] args){
System.out.println("shop name");
Bag.shopName();
System.out.println("total bags");
int products=Bag.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Bag.sales();
System.out.println(sales);
System.out.println("bag types");
Bag.types("School","Travel","Laptop");
System.out.println("bag IDs");
Bag.ids(181L,292L,403L);
System.out.println("shop owner");
Bag.owner("Suma");
System.out.println("available bags");
System.out.println(Bag.available(450,70));
System.out.println("bag size");
System.out.println(Bag.screen(30.5));
}
static void shopName(){System.out.println("Bag Store");}
static int productCount(){return 450;}
static float sales(){return 19000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}