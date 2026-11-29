class Cos{
public static void main(String[] args){
System.out.println("shop name");
Cos.shopName();
System.out.println("total products");
int products=Cos.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Cos.sales();
System.out.println(sales);
System.out.println("product types");
Cos.types("Cream","Perfume","Lipstick");
System.out.println("product IDs");
Cos.ids(271L,382L,493L);
System.out.println("shop owner");
Cos.owner("Pooja");
System.out.println("available products");
System.out.println(Cos.available(550,110));
System.out.println("product size");
System.out.println(Cos.screen(5.5));
}
static void shopName(){System.out.println("Cosmetic Shop");}
static int productCount(){return 550;}
static float sales(){return 21000.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}