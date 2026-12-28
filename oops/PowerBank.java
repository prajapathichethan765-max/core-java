class PowerBank {
    static String productName = "POWERBANK";

    String brand;
    int price;
    char grade;
    boolean isFastCharging;
    int capacity;
    float weight;
    int noOfPorts;

    PowerBank(String a, int b, char c, boolean d, int e, float f, int g) {
        brand = a;
        price = b;
        grade = c;
        isFastCharging = d;
        capacity = e;
        weight = f;
        noOfPorts = g;
    }
}