class TelevisionRunner {
    public static void main(String[] args) {
        Television t1 = new Television("Sony", 50000, 'A', true, 55, 15.5f, 4);
        Television t2 = new Television("LG", 45000, 'B', true, 43, 12.5f, 3);
        Television t3 = new Television("Samsung", 60000, 'A', false, 65, 18.5f, 4);
        Television t4 = new Television("Mi", 25000, 'C', true, 32, 8.5f, 2);
        Television t5 = new Television("Panasonic", 35000, 'B', false, 40, 11.5f, 3);
        Television t6 = new Television("TCL", 30000, 'A', true, 50, 13.5f, 4);
        Television t7 = new Television("OnePlus", 40000, 'A', true, 55, 14.5f, 3);

        System.out.println(t1.brand + " " + t1.price + " " + t1.grade + " " + t1.isSmart + " " + t1.screenSize + " " + t1.weight + " " + t1.noOfPorts);
        System.out.println(t2.brand + " " + t2.price + " " + t2.grade + " " + t2.isSmart + " " + t2.screenSize + " " + t2.weight + " " + t2.noOfPorts);
        System.out.println(t3.brand + " " + t3.price + " " + t3.grade + " " + t3.isSmart + " " + t3.screenSize + " " + t3.weight + " " + t3.noOfPorts);
        System.out.println(t4.brand + " " + t4.price + " " + t4.grade + " " + t4.isSmart + " " + t4.screenSize + " " + t4.weight + " " + t4.noOfPorts);
        System.out.println(t5.brand + " " + t5.price + " " + t5.grade + " " + t5.isSmart + " " + t5.screenSize + " " + t5.weight + " " + t5.noOfPorts);
        System.out.println(t6.brand + " " + t6.price + " " + t6.grade + " " + t6.isSmart + " " + t6.screenSize + " " + t6.weight + " " + t6.noOfPorts);
        System.out.println(t7.brand + " " + t7.price + " " + t7.grade + " " + t7.isSmart + " " + t7.screenSize + " " + t7.weight + " " + t7.noOfPorts);
    }
}

