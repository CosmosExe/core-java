class HairDryerExecutor{
	public static void main(String[] vega){
		boolean isOn = HairDryer.onOrOff();
		System.out.println("Is the hairdryer on? : "+isOn);
		HairDryer.increaseSpeed();
		HairDryer.increaseSpeed();
		HairDryer.increaseSpeed();
		HairDryer.decreaseSpeed();
		HairDryer.decreaseSpeed();
		isOn = HairDryer.onOrOff();
		System.out.println("Is the hairdryer on? : "+isOn);
		HairDryer.decreaseSpeed();
	}
}