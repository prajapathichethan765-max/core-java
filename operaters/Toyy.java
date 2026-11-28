class Toy{
public static void main(String[] args){
System.out.println("shop name");
Toy.shopName();
System.out.println("total toys");
int products=Toy.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Toy.sales();
System.out.println(sales);
System.out.println("toy types");
Toy.types("Car","Doll","Puzzle");
System.out.println("toy IDs");
Toy.ids(121L,232L,343L);
System.out.println("shop owner");
Toy.owner("Kiran");
System.out.println("available toys");
System.out.println(Toy.available(300,80));
System.out.println("toy size");
System.out.println(Toy.screen(25.5));
}
static void shopName(){System.out.println("Toy World");}
static int productCount(){return 300;}
static float sales(){return 12000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}