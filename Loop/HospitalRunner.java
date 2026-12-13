class HospitalRunner {
    public static void main(String[] args) {
        Hospital.addPatient("Cchethan");
        Hospital.addPatient("Mohan");
        Hospital.addPatient("Sachin");

        Hospital.display();

        Hospital.update(1, "Rahul");
        Hospital.delete(2);
        Hospital.select(10, "Kiran");
        Hospital.shiftThenDelete(1);

        Hospital.display();
    }
}