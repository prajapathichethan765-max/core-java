class Mob{
public static void main(String[] args){
System.out.println("shop name");
Mob.shopName();
System.out.println("total mobiles");
int products=Mob.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Mob.sales();
System.out.println(sales);
System.out.println("mobile types");
Mob.types("Samsung","Apple","OnePlus");
System.out.println("mobile IDs");
Mob.ids(101L,202L,303L);
System.out.println("shop owner");
Mob.owner("Rahul");
System.out.println("available mobiles");
System.out.println(Mob.available(420,65));
System.out.println("screen size");
System.out.println(Mob.screen(6.7));
}
static void shopName(){System.out.println("Mobile Hub");}
static int productCount(){return 420;}
static float sales(){return 28000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}