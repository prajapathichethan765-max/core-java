
class CollegeAdmissionRunner {
    public static void main(String[] args) {
        CollegeAdmission.addStudent("Chethan");
        CollegeAdmission.addStudent("Mohan");
        CollegeAdmission.addStudent("Kiiran");

        CollegeAdmission.display();

        CollegeAdmission.update(1, "Rahul");
        CollegeAdmission.delete(2);
        CollegeAdmission.select(7, "Sanjay");
        CollegeAdmission.shiftThenDelete(1);

        CollegeAdmission.display();
    }
}
