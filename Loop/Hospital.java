
class Hospital {
    static String[] patients = new String[20];
    static int count = 0;

    static void addPatient(String name) {
        if (count < 20) {
            patients[count] = name;
            System.out.println("Patientt added: " + name);
            count++;
        }
    }

    static void display() {
        for (int i = 0; i < 20; i++) {
            System.out.println("Patient " + (i + 1) + " ------ " + patients[i]);
        }
    }

    static void update(int id, String name) {
        if (id > 0 && id <= 20 && patients[id - 1] != null) {
            patients[id - 1] = name;
        }
    }

    static void delete(int id) {
        if (id > 0 && id <= 20 && patients[id - 1] != null) {
            patients[id - 1] = null;
            System.out.println("Patient deleted");
        } else {
            System.out.println("Patient not found");
        }
    }

    static void select(int id, String name) {
        if (id > 0 && id <= 20 && patients[id - 1] == null) {
            patients[id - 1] = name;
            System.out.println("Patient selected");
        } else {
            System.out.println("Bed unavailable");
        }
    }

    static void shiftThenDelete(int id) {
        int index = id - 1;

        if (id > 0 && id <= count && patients[index] != null) {
            for (int i = index; i < count - 1; i++) {
                patients[i] = patients[i + 1];
            }
            patients[count - 1] = null;
            count--;
        }
    }
}
