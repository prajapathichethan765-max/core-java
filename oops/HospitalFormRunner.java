class HospitalFormRunner {
    public static void main(String[] args) {
        HospitalForm h1 = new HospitalForm();
        System.out.println(HospitalForm.hospitalName);
        System.out.println(HospitalForm.hospitalAddress);
        System.out.println(h1.patientName);
        System.out.println(h1.roomNumber);
        System.out.println(h1.bloodGroup);
        System.out.println(h1.phoneNumber);
        System.out.println(h1.isAdmitted);
        System.out.println(h1.age);
        System.out.println(h1.temperature);
        System.out.println(h1.billAmount);

        HospitalForm h2 = new HospitalForm();
        HospitalForm h3 = new HospitalForm();
        HospitalForm h4 = new HospitalForm();
        HospitalForm h5 = new HospitalForm();
    }
}