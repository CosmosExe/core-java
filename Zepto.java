class Zepto{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "Avocado"){
			price = 165;
			return price;
		}
		else if(foodName == "Kiwi"){
			price = 135;
			return price;
		}
		else if(foodName == "Blueberries"){
			price = 295;
			return price;
		}
		else if(foodName == "Dragon Fruit"){
			price = 145;
			return price;
		}
		else if(foodName == "Button Mushroom"){
			price = 75;
			return price;
		}
		else if(foodName == "Broccoli"){
			price = 110;
			return price;
		}
		else if(foodName == "Yellow Zucchini"){
			price = 115;
			return price;
		}
		else if(foodName == "Red Bell Pepper"){
			price = 85;
			return price;
		}
		else if(foodName == "Baby Corn"){
			price = 75;
			return price;
		}
		else if(foodName == "Sweet Corn Kernels"){
			price = 55;
			return price;
		}
		else if(foodName == "Amul Cheese Block"){
			price = 155;
			return price;
		}
		else if(foodName == "Britannia Cheese Spread"){
			price = 135;
			return price;
		}
		else if(foodName == "Yummiez Chicken Sausage"){
			price = 245;
			return price;
		}
		else if(foodName == "Prasuma Pork Momos"){
			price = 345;
			return price;
		}
		else if(foodName == "Snickers Peanut Bar"){
			price = 60;
			return price;
		}
		else if(foodName == "KitKat"){
			price = 35;
			return price;
		}
		else if(foodName == "Happilo Almonds"){
			price = 245;
			return price;
		}
		else if(foodName == "Happilo Walnuts"){
			price = 395;
			return price;
		}
		else if(foodName == "Doritos Cheese Nachos"){
			price = 75;
			return price;
		}
		else if(foodName == "Mapro Strawberry Crush"){
			price = 210;
			return price;
		}
		else if(foodName == "Tang Orange Powder"){
			price = 195;
			return price;
		}
		else if(foodName == "Yakult Light"){
			price = 105;
			return price;
		}
		else if(foodName == "Hershey's Dark Choco"){
			price = 110;
			return price;
		}
		else if(foodName == "Toblerone"){
			price = 210;
			return price;
		}
		else if(foodName == "Lindt Excellence 70%"){
			price = 495;
			return price;
		}
		else if(foodName == "Nescafe Gold"){
			price = 650;
			return price;
		}
		else if(foodName == "Davidoff Coffee"){
			price = 750;
			return price;
		}
		else if(foodName == "Sleepy Owl Cold Brew"){
			price = 125;
			return price;
		}
		else if(foodName == "Gatorade"){
			price = 75;
			return price;
		}
		else if(foodName == "Kinley Sparkling Water"){
			price = 55;
			return price;
		}
		else if(foodName == "Milky Mist Fruit Yogurt"){
			price = 45;
			return price;
		}
		else if(foodName == "Starbucks Frappuccino"){
			price = 325;
			return price;
		}
		else if(foodName == "Blue Tokai Coffee"){
			price = 495;
			return price;
		}
		else if(foodName == "Himalayan Pink Salt"){
			price = 85;
			return price;
		}
		else if(foodName == "Bobs Red Mill Granola"){
			price = 825;
			return price;
		}
		else if(foodName == "Minute Maid Orange"){
			price = 50;
			return price;
		}
		else if(foodName == "Kinley Soda"){
			price = 40;
			return price;
		}
		else if(foodName == "Paper Boat Chili Guava"){
			price = 45;
			return price;
		}
		else if(foodName == "Amul Garlic Butter"){
			price = 75;
			return price;
		}
		else if(foodName == "Nivea Men Face Wash"){
			price = 245;
			return price;
		}
		else if(foodName == "Whiskey Rocks Glass"){
			price = 310;
			return price;
		}
		else if(foodName == "Open Secret Cookies"){
			price = 175;
			return price;
		}
		else if(foodName == "KitKat Family Pack"){
			price = 135;
			return price;
		}
		else if(foodName == "Unibic Digestive"){
			price = 75;
			return price;
		}
		else if(foodName == "Too Yumm Veggie Stix"){
			price = 50;
			return price;
		}
		else if(foodName == "Cornitos Nachos"){
			price = 65;
			return price;
		}
		else if(foodName == "Kurkure Masala Munch"){
			price = 45;
			return price;
		}
		else if(foodName == "Rooh Afza"){
			price = 225;
			return price;
		}
		else if(foodName == "Tang Lemon"){
			price = 195;
			return price;
		}
		else if(foodName == "Minute Maid Guava"){
			price = 50;
			return price;
		}
		else if(foodName == "Pedigree Dog Food"){
			price = 245;
			return price;
		}
		else if(foodName == "Whiskas Cat Food"){
			price = 210;
			return price;
		}
		else if(foodName == "Duracell AA"){
			price = 210;
			return price;
		}
		else if(foodName == "Nescafe Hazelnut Premix"){
			price = 145;
			return price;
		}
		else if(foodName == "Bru Gold"){
			price = 185;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}