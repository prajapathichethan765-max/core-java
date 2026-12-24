class MovieTicketRunner {
    public static void main(String[] args) {
        MovieTicket t1 = new MovieTicket();
        System.out.println(MovieTicket.theatreName);
        System.out.println(MovieTicket.location);
        System.out.println(t1.movieName);
        System.out.println(t1.seatNumber);
        System.out.println(t1.screen);
        System.out.println(t1.ticketNumber);
        System.out.println(t1.isBooked);
        System.out.println(t1.age);
        System.out.println(t1.rating);
        System.out.println(t1.ticketPrice);

        MovieTicket t2 = new MovieTicket();
        MovieTicket t3 = new MovieTicket();
        MovieTicket t4 = new MovieTicket();
        MovieTicket t5 = new MovieTicket();
    }
}