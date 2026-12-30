class Television {
    static String productName = "TELEVISIONS";

    String brand;
    int price;
    char grade;
    boolean isSmart;
    int screenSize;
    float weight;
    int noOfPorts;

    Television(String a, int b, char c, boolean d, int e, float f, int g) {
        brand = a;
        price = b;
        grade = c;
        isSmart = d;
        screenSize = e;
        weight = f;
        noOfPorts = g;
    }
}