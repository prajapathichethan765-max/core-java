class CarDetailsRunner {
    public static void main(String[] args) {
        CarDetails c1 = new CarDetails();
        System.out.println(CarDetails.companyName);
        System.out.println(CarDetails.country);
        System.out.println(c1.carModel);
        System.out.println(c1.numberOfSeats);
        System.out.println(c1.carGrade);
        System.out.println(c1.chassisNumber);
        System.out.println(c1.isAvailable);
        System.out.println(c1.year);
        System.out.println(c1.mileage);
        System.out.println(c1.carPrice);

        CarDetails c2 = new CarDetails();
        CarDetails c3 = new CarDetails();
        CarDetails c4 = new CarDetails();
        CarDetails c5 = new CarDetails();
    }
}