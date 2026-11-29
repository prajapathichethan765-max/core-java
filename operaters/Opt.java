class Opt{
public static void main(String[] args){
System.out.println("shop name");
Opt.shopName();
System.out.println("total frames");
int products=Opt.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Opt.sales();
System.out.println(sales);
System.out.println("product types");
Opt.types("Goggles","Frames","Lenses");
System.out.println("product IDs");
Opt.ids(221L,332L,443L);
System.out.println("shop owner");
Opt.owner("Varun");
System.out.println("available frames");
System.out.println(Opt.available(400,85));
System.out.println("lens size");
System.out.println(Opt.screen(2.5));
}
static void shopName(){System.out.println("Optical Store");}
static int productCount(){return 400;}
static float sales(){return 26000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}