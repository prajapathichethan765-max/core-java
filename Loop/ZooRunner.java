class ZooRunner{
    public static void main(String[] args){
        Zoo.zooInfo("Mysore Zoo");
        Zoo.zooInfo("Mysore", "Ramesh");
        Zoo.zooInfo(500, 300, 100);
        Zoo.zooInfo(5000, 200, 4.8f, true);
        Zoo.zooInfo("Lion", "Meat", "Suresh", 123456L, true);
    }
}