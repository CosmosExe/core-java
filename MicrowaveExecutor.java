class MicrowaveExecutor{
	public static void main(String[] samsung){
		boolean isOn = Microwave.onOrOff();
		System.out.println("Is the microwave on? : "+isOn);
		Microwave.increaseTemp();
		Microwave.increaseTemp();
		Microwave.increaseTemp();
		Microwave.decreaseTemp();
		Microwave.decreaseTemp();
		isOn = Microwave.onOrOff();
		System.out.println("Is the microwave on? : "+isOn);
		Microwave.decreaseTemp();
	}
}