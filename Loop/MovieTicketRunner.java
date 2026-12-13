class MovieTicketRunner {
    public static void main(String[] args) {
        MovieTicket.reserve("Chethan");
        MovieTicket.reserve("Mohan");
        MovieTicket.reserve("Kirran");

        MovieTicket.display();

        MovieTicket.update(1, "Rahul");
        MovieTicket.delete(2);
        MovieTicket.select(5, "Sanjay");
        MovieTicket.shiftThenDelete(1);

        MovieTicket.display();
    }
}
