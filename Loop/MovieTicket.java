
class MovieTicket {
    static String[] seats = new String[20];
    static int count = 0;

    static void reserve(String name) {
        if (count < 20) {
            seats[count] = name;
            System.out.println("Tickett reserved: " + name);
            count++;
        }
    }

    static void display() {
        for (int i = 0; i < 20; i++) {
            System.out.println("Seat " + (i + 1) + " ------ " + seats[i]);
        }
    }

    static void update(int seatNo, String name) {
        if (seatNo > 0 && seatNo <= 20 && seats[seatNo - 1] != null) {
            seats[seatNo - 1] = name;
        }
    }

    static void delete(int seatNo) {
        if (seatNo > 0 && seatNo <= 20 && seats[seatNo - 1] != null) {
            seats[seatNo - 1] = null;
            System.out.println("Ticket deleted");
        } else {
            System.out.println("Ticket not found");
        }
    }

    static void select(int seatNo, String name) {
        if (seatNo > 0 && seatNo <= 20 && seats[seatNo - 1] == null) {
            seats[seatNo - 1] = name;
            System.out.println("Seat selected");
        } else {
            System.out.println("Seat unavailable");
        }
    }

    static void shiftThenDelete(int seatNo) {
        int index = seatNo - 1;

        if (seatNo > 0 && seatNo <= count && seats[index] != null) {
            for (int i = index; i < count - 1; i++) {
                seats[i] = seats[i + 1];
            }
            seats[count - 1] = null;
            count--;
        }
    }
}

