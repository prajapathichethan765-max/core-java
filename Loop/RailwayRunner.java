class RailwayRunner {
    public static void main(String[] args) {
        RailwayStation.reserveTicket("Arun");
        RailwayStation.reserveTicket("Rakesh");
        RailwayStation.reserveTicket("Naveen");
        RailwayStation.reserveTicket("Divya");
        RailwayStation.showTickets();
		RailwayStation.updateName(1 , "mukesh");
		RailwayStation.updateName(2, "chodry");
		RailwayStation.updateName(3 , "chohan");
		RailwayStation.updateName(4 , "kumar");
    }
}