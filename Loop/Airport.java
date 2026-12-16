class Airport{
    static void airportInfo(String name){
        System.out.println(name);
    }
    static void airportInfo(String location, String country){
        System.out.println(location);
        System.out.println(country);
    }
    static void airportInfo(int runways, int terminals, int gates){
        System.out.println(runways);
        System.out.println(terminals);
        System.out.println(gates);
    }
    static void airportInfo(int flights, int passengers, float rating, boolean isInternational){
        System.out.println(flights);
        System.out.println(passengers);
        System.out.println(rating);
        System.out.println(isInternational);
    }
    static void airportInfo(String manager, String airline, String city, long airportCode, boolean isActive){
        System.out.println(manager);
        System.out.println(airline);
        System.out.println(city);
        System.out.println(airportCode);
        System.out.println(isActive);
    }
}
