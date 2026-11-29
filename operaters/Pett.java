class Pet{
public static void main(String[] args){
System.out.println("shop name");
Pet.shopName();
System.out.println("total products");
int products=Pet.productCount();
System.out.println(products);
System.out.println("daily sales");
float sales=Pet.sales();
System.out.println(sales);
System.out.println("product types");
Pet.types("Dog Food","Leash","Toy");
System.out.println("product IDs");
Pet.ids(201L,312L,423L);
System.out.println("shop owner");
Pet.owner("Sanjay");
System.out.println("available products");
System.out.println(Pet.available(220,50));
System.out.println("product size");
System.out.println(Pet.screen(10.5));
}
static void shopName(){System.out.println("Pet Store");}
static int productCount(){return 220;}
static float sales(){return 17500.5f;}
static void types(String a,String b,String c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void ids(long a,long b,long c){
System.out.println(a);System.out.println(b);System.out.println(c);}
static void owner(String name){System.out.println(name);}
static int available(int total,int sold){return total-sold;}
static double screen(double value){return value;}
}