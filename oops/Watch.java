class Watch {
    static void watchInfo() {
        System.out.println("Watch Information");
        System.out.println(Watch.watchInfo("Titan", "Blue"));
        System.out.println(Watch.watchInfo(5000, 2));
        System.out.println(Watch.watchInfo(12, "Digital"));
        System.out.println(Watch.watchInfo(4.5f, 2.5f));
    }

    static String watchInfo(String brand, String color) {
        return brand + " " + color;
    }

    static int watchInfo(int price, int buttons) {
        return price;
    }

    static int watchInfo(int hours, String type) {
        return hours;
    }

    static float watchInfo(float height, float width) {
        return width;
    }
}
