class MobileRunner {
    public static void main(String[] args) {
        Mobile m1 = new Mobile("motorala", 25000, 'A', true, 5000, 180.5f, 2);
        Mobile m2 = new Mobile("Apple", 80000, 'A', false, 4000, 170.2f, 1);
        Mobile m3 = new Mobile("Redmi", 15000, 'B', true, 6000, 190.4f, 2);
        Mobile m4 = new Mobile("Oppo", 20000, 'B', true, 5000, 185.5f, 2);
        Mobile m5 = new Mobile("Vivo", 18000, 'C', false, 4500, 175.3f, 2);
        Mobile m6 = new Mobile("Realme", 22000, 'A', true, 5500, 188.2f, 2);
        Mobile m7 = new Mobile("OnePlus", 35000, 'A', true, 5000, 190.1f, 2);

        System.out.println(m1.brand + " " + m1.price + " " + m1.grade + " " + m1.is5G + " " + m1.battery + " " + m1.weight + " " + m1.simSlots);
        System.out.println(m2.brand + " " + m2.price + " " + m2.grade + " " + m2.is5G + " " + m2.battery + " " + m2.weight + " " + m2.simSlots);
        System.out.println(m3.brand + " " + m3.price + " " + m3.grade + " " + m3.is5G + " " + m3.battery + " " + m3.weight + " " + m3.simSlots);
        System.out.println(m4.brand + " " + m4.price + " " + m4.grade + " " + m4.is5G + " " + m4.battery + " " + m4.weight + " " + m4.simSlots);
        System.out.println(m5.brand + " " + m5.price + " " + m5.grade + " " + m5.is5G + " " + m5.battery + " " + m5.weight + " " + m5.simSlots);
        System.out.println(m6.brand + " " + m6.price + " " + m6.grade + " " + m6.is5G + " " + m6.battery + " " + m6.weight + " " + m6.simSlots);
        System.out.println(m7.brand + " " + m7.price + " " + m7.grade + " " + m7.is5G + " " + m7.battery + " " + m7.weight + " " + m7.simSlots);
    }
}

