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
		
		System.out.println(h1.patientName = "kuku");
		System.out.println(h1.roomNumber = 01);
		System.out.println(h1.bloodGroup = 'A');
		System.out.println(h1.phoneNumber = 879225L);
		System.out.println(h1.age = 9);
		System.out.println(h1.isAdmitted = true);
		System.out.println(h1.temperature = 23.2f);
		System.out.println(h1.billAmount = 23000.00d);
		
			System.out.println(h1.patientName = "papu");
		System.out.println(h1.roomNumber = 02);
		System.out.println(h1.bloodGroup = 'B');
		System.out.println(h1.phoneNumber = 9880922L);
		System.out.println(h1.age = 10);
		System.out.println(h1.isAdmitted = true);
		System.out.println(h1.temperature = 5.3f);
		System.out.println(h1.billAmount = 10000.00d);

        HospitalForm h2 = new HospitalForm();
		
		System.out.println(h2.patientName = "lila");
		System.out.println(h2.roomNumber = 04);
		System.out.println(h2.bloodGroup = 'O');
		System.out.println(h2.phoneNumber = 983425L);
		System.out.println(h2.age = 10);
		System.out.println(h2.isAdmitted = true);
		System.out.println(h2.temperature = 10.4f);
		System.out.println(h2.billAmount = 20000.00d);
		
        HospitalForm h3 = new HospitalForm();
		
		System.out.println(h3.patientName = "lipa");
		System.out.println(h3.roomNumber = 04);
		System.out.println(h3.bloodGroup = 'A');
		System.out.println(h3.phoneNumber = 98785L);
		System.out.println(h3.age = 9);
		System.out.println(h3.isAdmitted = true);
		System.out.println(h3.temperature = 2.34f);
		System.out.println(h3.billAmount = 25000.00f);
		
        HospitalForm h4 = new HospitalForm();
		System.out.println(h4.patientName = "kuku");
		System.out.println(h4.roomNumber = 01);
		System.out.println(h4.bloodGroup = 'A');
		System.out.println(h4.phoneNumber = 879225L);
		System.out.println(h4.age = 9);
		System.out.println(h4.isAdmitted = true);
		System.out.println(h4.temperature = 23.2f);
		System.out.println(h4.billAmount = 23000.00f);
        //HospitalForm h5 = new HospitalForm();
    }
}