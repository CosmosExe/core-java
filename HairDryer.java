class HairDryer{
	static boolean isTurnedOn;
	static int currentSpeed;
	static int maxSpeed = 5;
	static int minSpeed;
	
	static boolean onOrOff(){
		if(isTurnedOn == false){
			isTurnedOn = true;
			System.out.println("The hairdryer is on");
		}
		else{
			isTurnedOn = false;
			System.out.println("The hairdryer is off");
		}
		return isTurnedOn;
	}
	
	static void increaseSpeed(){
		if(isTurnedOn == true){
			if(currentSpeed < maxSpeed){
				currentSpeed = currentSpeed + 1;
				System.out.println("The current speed is "+currentSpeed);
			}
			else{
				System.out.println("The speed is already maxed out");
			}
		}
		else{
			System.out.println("The hair dryer is turned off, please turn it on");
		}
	}
	
	static void decreaseSpeed(){
		if(isTurnedOn == true){
			if(currentSpeed > minSpeed){
				currentSpeed = currentSpeed - 1;
				System.out.println("The current speed is "+currentSpeed);
			}
			else{
				System.out.println("The speed is already 0");
			}
		}
		else{
			System.out.println("The hair dryer is turned off, please turn it on");
		}
	}
}