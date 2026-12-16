class Laptop{
    static void laptopInfo(String name){
        System.out.println(name);
    }
    static void laptopInfo(String model, long price){
        System.out.println(model);
        System.out.println(price);
    }
    static void laptopInfo(String color, boolean isGaming, boolean isTouchScreen){
        System.out.println(color);
        System.out.println(isGaming);
        System.out.println(isTouchScreen);
    }
    static void laptopInfo(int ram, int storage, int battery, char grade){
        System.out.println(ram);
        System.out.println(storage);
        System.out.println(battery);
        System.out.println(grade);
    }
    static void laptopInfo(int year, int cores, int ports, boolean isWifi){
        System.out.println(year);
        System.out.println(cores);
        System.out.println(ports);
        System.out.println(isWifi);
    }
}
