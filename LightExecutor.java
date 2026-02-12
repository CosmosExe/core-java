class LightExecutor{
	public static void main(String[] philips){
		boolean isOn = Light.onOrOff();
		System.out.println("Is the light on? : "+isOn);
		Light.increaseBrightness();
		Light.increaseBrightness();
		Light.increaseBrightness();
		Light.decreaseBrightness();
		Light.decreaseBrightness();
		isOn = Light.onOrOff();
		System.out.println("Is the light on? : "+isOn);
		Light.decreaseBrightness();
	}
}