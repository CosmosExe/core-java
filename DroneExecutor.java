class DroneExecutor{
	public static void main(String[] air){
		int price = Drone.getPrice();
		String brand = Drone.getBrand();
		String model = Drone.getModel();
		String itemType = Drone.getItemType();
		String asin = Drone.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Drone is " + brand);
		System.out.println("The price of the Drone is " + price);
		System.out.println("The model of the Drone is " + model);
		System.out.println("The asin is " + asin);
	}
}