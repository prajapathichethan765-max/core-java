class LaptopRunner{
    public static void main(String[] args){
        Laptop.laptopInfo("Dell");
        Laptop.laptopInfo("Inspiron", 65000L);
        Laptop.laptopInfo("Black", true, true);
        Laptop.laptopInfo(16, 512, 8, 'A');
        Laptop.laptopInfo(2025, 8, 4, true);
    }
}