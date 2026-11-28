class BkS{
public static void main(String[] args){
System.out.println("shop name");
BkS.shopName();
System.out.println("total books");
int products=BkS.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=BkS.sales();
System.out.println(sales);
System.out.println("book types");
BkS.types("Novel","Textbook","Comics");
System.out.println("book IDs");
BkS.ids(131L,242L,353L);
System.out.println("shop owner");
BkS.owner("Anil");
System.out.println("available books");
System.out.println(BkS.available(800,125));
System.out.println("book size");
System.out.println(BkS.screen(8.5));
}
static void shopName(){System.out.println("Book Store");}
static int productCount(){return 800;}
static float sales(){return 15000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}