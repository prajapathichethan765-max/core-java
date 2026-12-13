
class HotelRoom {
    static String[] rooms = new String[15];
    static int count = 0;

    static void bookRoom(String name) {
        if (count < 15) {
            rooms[count] = name;
            System.out.println("Room booked: " + name);
            count++;
        }
    }

    static void display() {
        for (int i = 0; i < 15; i++) {
            System.out.println("Room " + (i + 1) + " ------ " + rooms[i]);
        }
    }

    static void update(int roomNo, String name) {
        if (roomNo > 0 && roomNo <= 15 && rooms[roomNo - 1] != null) {
            rooms[roomNo - 1] = name;
        }
    }

    static void delete(int roomNo) {
        if (roomNo > 0 && roomNo <= 15 && rooms[roomNo - 1] != null) {
            rooms[roomNo - 1] = null;
            System.out.println("Room booking deleted");
        } else {
            System.out.println("Room not found");
        }
    }

    static void select(int roomNo, String name) {
        if (roomNo > 0 && roomNo <= 15 && rooms[roomNo - 1] == null) {
            rooms[roomNo - 1] = name;
            System.out.println("Room selected");
        } else {
            System.out.println("Roomm already booked");
        }
    }

    static void shiftThenDelete(int roomNo) {
        int index = roomNo - 1;

        if (roomNo > 0 && roomNo <= count && rooms[index] != null) {
            for (int i = index; i < count - 1; i++) {
                rooms[i] = rooms[i + 1];
            }
            rooms[count - 1] = null;
            count--;
        }
    }
}

