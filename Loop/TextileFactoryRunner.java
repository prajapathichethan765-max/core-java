class TextileFactoryRunner{
    public static void main(String[] args){
        TextileFactory.factoryInfo("Royal Textile Factory");
        TextileFactory.factoryInfo("Bangalore", "Mahesh");
        TextileFactory.factoryInfo(100, 500, 10);
        TextileFactory.factoryInfo(5000, 200, 4.5f, true);
        TextileFactory.factoryInfo("Cotton Shirt", "Cotton", "Raymond", 123456L, true);
    }
}