class Mobilee {
    static void mobileInfo() {
        System.out.println("Mobile Information");
        System.out.println(Mobilee.mobileInfo("Samsung", "Black"));
        System.out.println(Mobilee.mobileInfo(25000, 2));
        System.out.println(Mobilee.mobileInfo(5000, "AMOLED"));
        System.out.println(Mobilee.mobileInfo(6.5f, 180.5f));
    }

    static String mobileInfo(String brand, String color) {
        return brand + " " + color;
    }

    static int mobileInfo(int price, int cameras) {
        return price;
    }

    static int mobileInfo(int battery, String display) {
        return battery;
    }

    static float mobileInfo(float size, float weight) {
        return weight;
    }
}

