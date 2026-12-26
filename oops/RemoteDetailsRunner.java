class RemoteDetailsRunner{
	public static void main(String[] kjgh){
	RemoteDetails	object = new RemoteDetails();
	
	object.noOfButtons = 60;
	object.price = 500;
	object.color = "black";
	object.isUsedForOtherDisk = false;
	object.width =10.32f;
	object.height = 12.1d;
	System.out.println("no Of Buttons in remote="+object.noOfButtons);
	System.out.println("price of remote="+object.price);
	System.out.println("color of remote="+object.color);
	System.out.println("is Used For Other Disk="+object.isUsedForOtherDisk);
	System.out.println("width of remote="+object.height);
	System.out.println("height of remote="+object.width);
	object.noOfButtons = 50;
	
	System.out.println("remote have Buttons="  + object.noOfButtons );
	
	}
}