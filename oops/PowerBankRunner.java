class PowerBankRunner {
    public static void main(String[] args) {

        PowerBank p1 = new PowerBank("MI", 1500, 'A', true, 20000, 350.5f, 2);
        PowerBank p2 = new PowerBank("Boat", 1200, 'B', false, 10000, 250.5f, 2);
        PowerBank p3 = new PowerBank("Samsung", 2000, 'A', true, 30000, 400.5f, 3);
        PowerBank p4 = new PowerBank("Realme", 1800, 'C', true, 20000, 320.5f, 2);
        PowerBank p5 = new PowerBank("Ambrane", 1000, 'B', false, 10000, 200.5f, 2);
        PowerBank p6 = new PowerBank("Portronics", 900, 'A', true, 15000, 280.5f, 2);
        PowerBank p7 = new PowerBank("Anker", 2500, 'A', true, 25000, 450.5f, 3);

        System.out.println(p1.brand + " " + p1.price + " " + p1.grade + " " + p1.isFastCharging + " " + p1.capacity + " " + p1.weight + " " + p1.noOfPorts);
        System.out.println(p2.brand + " " + p2.price + " " + p2.grade + " " + p2.isFastCharging + " " + p2.capacity + " " + p2.weight + " " + p2.noOfPorts);
        System.out.println(p3.brand + " " + p3.price + " " + p3.grade + " " + p3.isFastCharging + " " + p3.capacity + " " + p3.weight + " " + p3.noOfPorts);
        System.out.println(p4.brand + " " + p4.price + " " + p4.grade + " " + p4.isFastCharging + " " + p4.capacity + " " + p4.weight + " " + p4.noOfPorts);
        System.out.println(p5.brand + " " + p5.price + " " + p5.grade + " " + p5.isFastCharging + " " + p5.capacity + " " + p5.weight + " " + p5.noOfPorts);
        System.out.println(p6.brand + " " + p6.price + " " + p6.grade + " " + p6.isFastCharging + " " + p6.capacity + " " + p6.weight + " " + p6.noOfPorts);
        System.out.println(p7.brand + " " + p7.price + " " + p7.grade + " " + p7.isFastCharging + " " + p7.capacity + " " + p7.weight + " " + p7.noOfPorts);
    }
}

