
class CollegeAdmission {
    static String[] students = new String[20];
    static int count = 0;

    static void addStudent(String name) {
        if (count < 20) {
            students[count] = name;
            System.out.println("Admission compleeted: " + name);
            count++;
        }
    }

    static void display() {
        for (int i = 0; i < 20; i++) {
            System.out.println("Admission " + (i + 1) + " ------ " + students[i]);
        }
    }

    static void update(int id, String name) {
        if (id > 0 && id <= 20 && students[id - 1] != null) {
            students[id - 1] = name;
        }
    }

    static void delete(int id) {
        if (id > 0 && id <= 20 && students[id - 1] != null) {
            students[id - 1] = null;
            System.out.println("Admission deleted");
        } else {
            System.out.println("Student not found");
        }
    }

    static void select(int id, String name) {
        if (id > 0 && id <= 20 && students[id - 1] == null) {
            students[id - 1] = name;
            System.out.println("Admission selected");
        } else {
            System.out.println("Seat unavailable");
        }
    }

    static void shiftThenDelete(int id) {
        int index = id - 1;

        if (id > 0 && id <= count && students[index] != null) {
            for (int i = index; i < count - 1; i++) {
                students[i] = students[i + 1];
            }
            students[count - 1] = null;
            count--;
        }
    }
}