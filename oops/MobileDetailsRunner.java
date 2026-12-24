class MobileDetailsRunner {
    public static void main(String[] args) {
        MobileDetails m1 = new MobileDetails();
        System.out.println(MobileDetails.companyName);
        System.out.println(MobileDetails.country);
        System.out.println(m1.modelName);
        System.out.println(m1.cameraCount);
        System.out.println(m1.modelGrade);
        System.out.println(m1.imeiNumber);
        System.out.println(m1.isAvailable);
        System.out.println(m1.warranty);
        System.out.println(m1.screenSize);
        System.out.println(m1.price);

        MobileDetails m2 = new MobileDetails();
        MobileDetails m3 = new MobileDetails();
        MobileDetails m4 = new MobileDetails();
        MobileDetails m5 = new MobileDetails();
    }
}