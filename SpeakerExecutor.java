class SpeakerExecutor{
	public static void main(String[] jbl){
		boolean isOn = Speaker.onOrOff();
		System.out.println("Is the speaker on? : "+isOn);
		Speaker.volumeUp();
		Speaker.volumeUp();
		Speaker.volumeUp();
		Speaker.volumeDown();
		Speaker.volumeDown();
		isOn = Speaker.onOrOff();
		System.out.println("Is the speaker on? : "+isOn);
		Speaker.volumeDown();
	}
}