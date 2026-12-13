class HotelRoomRunner {
    public static void main(String[] args) {
        HotelRoom.bookRoom("Chethan");
        HotelRoom.bookRoom("Mohan");
        HotelRoom.bookRoom("Sanjay");

        HotelRoom.display();

        HotelRoom.update(1, "Raahul");
        HotelRoom.delete(2);
        HotelRoom.select(8, "Kiran");
        HotelRoom.shiftThenDelete(1);

        HotelRoom.display();
    }
}
