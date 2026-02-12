class Alexa{
	static boolean isTurnedOn;
	static int currentVolume;
	static int maxVolume = 10;
	static int minVolume;
	
	static boolean onOrOff(){
		if(isTurnedOn == false){
			isTurnedOn = true;
			System.out.println("Alexa is on");
		}
		else{
			isTurnedOn = false;
			System.out.println("Alexa is off");
		}
		return isTurnedOn;
	}
	
	static void volumeUp(){
		System.out.println("Increase Volume invoked...");
		if(isTurnedOn == true){
			if(currentVolume < maxVolume){
				currentVolume = currentVolume + 1;
				System.out.println("The current volume is "+currentVolume);
			}
			else{
				System.out.println("The volume is already maxed out");
			}
		}
		else{
			System.out.println("Alexa is turned off, please turn her on");
		}
	}
	
	static void volumeDown(){
		System.out.println("Decrease Volume invoked...");
		if(isTurnedOn == true){
			if(currentVolume > minVolume){
				currentVolume = currentVolume - 1;
				System.out.println("The current volume is "+currentVolume);
			}
			else{
				System.out.println("The volume is already 0");
			}
		}
		else{
			System.out.println("Alexa is turned off, please turn her on");
		}
	}
}