class BookShopRunner{
	public static void main(String[] khjg){
		BookShop.addBookNames("math");
		BookShop.addBookNames("phy");
		BookShop.addBookNames("chem");
		BookShop.addBookNames("hindi");
		BookShop.diplay();
		BookShop.deleteBookName(1);
		BookShop.deleteBookName(2);
		BookShop.diplay();
	}
}