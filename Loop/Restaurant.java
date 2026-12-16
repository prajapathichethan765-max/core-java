class Restaurant{
    static void restaurantInfo(String name){
        System.out.println(name);
    }
    static void restaurantInfo(String location, String owner){
        System.out.println(location);
        System.out.println(owner);
    }
    static void restaurantInfo(int tables, int staff, int branches){
        System.out.println(tables);
        System.out.println(staff);
        System.out.println(branches);
    }
    static void restaurantInfo(int price, int dishes, float rating, boolean isVeg){
        System.out.println(price);
        System.out.println(dishes);
        System.out.println(rating);
        System.out.println(isVeg);
    }
    static void restaurantInfo(String food, String chef, String manager, long license, boolean isOpen){
        System.out.println(food);
        System.out.println(chef);
        System.out.println(manager);
        System.out.println(license);
        System.out.println(isOpen);
    }
}
