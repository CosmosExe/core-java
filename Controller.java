class Controller{
	static boolean isTurnedOn;
	static int currentSensitivity;
	static int maxSensitivity = 5;
	static int minSensitivity;
	
	static boolean onOrOff(){
		if(isTurnedOn == false){
			isTurnedOn = true;
			System.out.println("The controller is on");
		}
		else{
			isTurnedOn = false;
			System.out.println("The controller is off");
		}
		return isTurnedOn;
	}
	
	static void increaseSensitivity(){
		if(isTurnedOn == true){
			if(currentSensitivity < maxSensitivity){
				currentSensitivity = currentSensitivity + 1;
				System.out.println("The current sensitivity is "+currentSensitivity);
			}
			else{
				System.out.println("The sensitivity is already maxed out");
			}
		}
		else{
			System.out.println("The controller is turned off, please turn it on");
		}
	}
	
	static void decreaseSensitivity(){
		if(isTurnedOn == true){
			if(currentSensitivity > minSensitivity){
				currentSensitivity = currentSensitivity - 1;
				System.out.println("The current sensitivity is "+currentSensitivity);
			}
			else{
				System.out.println("The sensitivity is already 0");
			}
		}
		else{
			System.out.println("The controller is turned off, please turn it on");
		}
	}
}