class RestaurantRunner{
    public static void main(String[] args){
        Restaurant.restaurantInfo("Empire Restaurant");
        Restaurant.restaurantInfo("Bangalore", "Suresh");
        Restaurant.restaurantInfo(50, 30, 5);
        Restaurant.restaurantInfo(250, 100, 4.5f, true);
        Restaurant.restaurantInfo("Biryani", "Rahul", "Kiran", 123456L, true);
    }
}