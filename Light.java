class Light{
	static boolean isTurnedOn;
	static int currentBrightness;
	static int maxBrightness = 10;
	static int minBrightness;
	
	static boolean onOrOff(){
		if(isTurnedOn == false){
			isTurnedOn = true;
			System.out.println("The light is on");
		}
		else{
			isTurnedOn = false;
			System.out.println("The light is off");
		}
		return isTurnedOn;
	}
	
	static void decreaseBrightness(){
		if(isTurnedOn == true){
			if(currentBrightness < maxBrightness){
				currentBrightness = currentBrightness + 1;
				System.out.println("The current brightness is "+currentBrightness);
			}
			else{
				System.out.println("The brightness is already maxed out");
			}
		}
		else{
			System.out.println("The light is turned off, please turn it on");
		}
	}
	
	static void increaseBrightness(){
		if(isTurnedOn == true){
			if(currentBrightness > minBrightness){
				currentBrightness = currentBrightness - 1;
				System.out.println("The current brightness is "+currentBrightness);
			}
			else{
				System.out.println("The brightness is already 0");
			}
		}
		else{
			System.out.println("The light is turned off, please turn it on");
		}
	}
}