class TextileFactory{
    static void factoryInfo(String name){
        System.out.println(name);
    }
    static void factoryInfo(String location, String manager){
        System.out.println(location);
        System.out.println(manager);
    }
    static void factoryInfo(int machines, int workers, int departments){
        System.out.println(machines);
        System.out.println(workers);
        System.out.println(departments);
    }
    static void factoryInfo(int production, int orders, float rating, boolean isRunning){
        System.out.println(production);
        System.out.println(orders);
        System.out.println(rating);
        System.out.println(isRunning);
    }
    static void factoryInfo(String cloth, String material, String brand, long factoryCode, boolean isExported){
        System.out.println(cloth);
        System.out.println(material);
        System.out.println(brand);
        System.out.println(factoryCode);
        System.out.println(isExported);
    }
}
