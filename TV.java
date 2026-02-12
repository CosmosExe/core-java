class TV{
	static boolean isDisplayOn;
	static int currentVolume;
	static int maxVolume = 10;
	static int minVolume;
	
	static boolean onOrOff(){
		if(isDisplayOn == false){
			isDisplayOn = true;
			System.out.println("The TV is on");
		}
		else{
			isDisplayOn = false;
			System.out.println("The TV is off");
		}
		return isDisplayOn;
	}
	
	static void volumeUp(){
		System.out.println("Increase Volume invoked...");
		if(isDisplayOn == true){
			if(currentVolume < maxVolume){
				currentVolume = currentVolume + 1;
				System.out.println("The current volume is "+currentVolume);
			}
			else{
				System.out.println("The volume is already maxed out");
			}
		}
		else{
			System.out.println("The TV is turned off, please turn it on");
		}
	}
	
	static void volumeDown(){
		System.out.println("Decrease Volume invoked...");
		if(isDisplayOn == true){
			if(currentVolume > minVolume){
				currentVolume = currentVolume - 1;
				System.out.println("The current volume is "+currentVolume);
			}
			else{
				System.out.println("The volume is already 0");
			}
		}
		else{
			System.out.println("The TV is turned off, please turn it on");
		}
	}
}