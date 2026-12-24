class HotelRoomRunner {
    public static void main(String[] args) {
        HotelRoom r1 = new HotelRoom();
        System.out.println(HotelRoom.hotelName);
        System.out.println(HotelRoom.city);
        System.out.println(r1.customerName);
        System.out.println(r1.roomNumber);
        System.out.println(r1.roomType);
        System.out.println(r1.bookingNumber);
        System.out.println(r1.isAvailable);
        System.out.println(r1.days);
        System.out.println(r1.roomRating);
        System.out.println(r1.roomPrice);

        HotelRoom r2 = new HotelRoom();
        HotelRoom r3 = new HotelRoom();
        HotelRoom r4 = new HotelRoom();
        HotelRoom r5 = new HotelRoom();
    }
}