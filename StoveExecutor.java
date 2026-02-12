class StoveExecutor{
	public static void main(String[] gas){
		boolean isOn = Stove.onOrOff();
		System.out.println("Is the stove on? : "+isOn);
		Stove.increaseTemp();
		Stove.increaseTemp();
		Stove.increaseTemp();
		Stove.decreaseTemp();
		Stove.decreaseTemp();
		isOn = Stove.onOrOff();
		System.out.println("Is the stove on? : "+isOn);
		Stove.decreaseTemp();
	}
}