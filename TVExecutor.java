class TVExecutor{
	public static void main(String[] desktop){
		boolean isOn = TV.onOrOff();
		System.out.println("Is the TV turned on? : "+isOn);
		TV.volumeUp();
		TV.volumeUp();
		TV.volumeUp();
		TV.volumeDown();
		TV.volumeDown();
		isOn = TV.onOrOff();
		System.out.println("Is the TV turned on? : "+isOn);
		TV.volumeDown();
	}
}