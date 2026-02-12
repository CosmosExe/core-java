class Microwave{
	static boolean isTurnedOn;
	static int currentTemp;
	static int maxTemp = 10;
	static int minTemp;
	
	static boolean onOrOff(){
		if(isTurnedOn == false){
			isTurnedOn = true;
			System.out.println("The microwave is on");
		}
		else{
			isTurnedOn = false;
			System.out.println("The microwave is off");
		}
		return isTurnedOn;
	}
	
	static void increaseTemp(){
		System.out.println("Increase Temperature invoked...");
		if(isTurnedOn == true){
			if(currentTemp < maxTemp){
				currentTemp = currentTemp + 1;
				System.out.println("The current temp is "+currentTemp);
			}
			else{
				System.out.println("The temperature is already maxed out");
			}
		}
		else{
			System.out.println("The microwave is turned off, please turn it on");
		}
	}
	
	static void decreaseTemp(){
		System.out.println("Decrease temperature invoked...");
		if(isTurnedOn == true){
			if(currentTemp > minTemp){
				currentTemp = currentTemp - 1;
				System.out.println("The current temp is "+currentTemp);
			}
			else{
				System.out.println("The temp is already 0");
			}
		}
		else{
			System.out.println("The microwave is turned off, please turn it on");
		}
	}
}