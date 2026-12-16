class AirportRunner{
    public static void main(String[] args){
        Airport.airportInfo("Kempegowda Airport");
        Airport.airportInfo("Bangalore", "India");
        Airport.airportInfo(4, 2, 45);
        Airport.airportInfo(300, 50000, 4.8f, true);
        Airport.airportInfo("Ravi", "Indigo", "Bangalore", 123456L, true);
    }
}