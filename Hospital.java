class Hospital{
	static String[] findDoctorsWithSpeciality(String speciality){
		System.out.println("Finding doctors with specific speciality...");
		if(speciality == "Anaesthesia"){
			String anaesthsiaList[] = {"Dr.Balkar Singh", "Dr Murali R Chakravarthy","Dr. Rajeev Lochan Tiwari","Dr.Umesh Deshmukh","Dr.Amit Prakash","Dr.Ritu Sharma","Dr.Alka Juneja","Dr.Alok Ranjan Sahoo","Dr.Anuvijayant Goel","Dr.Bhoop Singh"};
			return anaesthsiaList;
		}
		else if(speciality == "Cardiac Sciences"){
			String cardiacSciencesList[] = {"Dr.Manjinder Sandhu","Dr.Ajay Kaul","Dr.Anil Saxena","Dr.Ashok Seth","Dr.Atul Mathur","Dr.Naresh Kumar Goyal","Dr.Nishith Chandra","Dr.Nityanand Tripathi","Dr.Praveer Agarwal","Dr.Shiv Kumar Choudhary"};
			return cardiacSciencesList;
		}
		else if(speciality == "Oncology"){
			String oncologyList[] = {"Dr.Pranav R Menon", "Dr.Nandini Rao", "Dr.Swathi Kumar", "Dr.Suresh Hegde", "Dr.Sunita Verma", "Dr.Vivaan R Iyer", "Dr.Anand Iyer", "Dr.Aditya R Kumar", "Dr.Vivaan V Desai", "Dr.Arjun V Shetty", "Dr.Vivaan V Hegde", "Dr.Mahesh Rao", "Dr.Vivaan Kumar", "Dr.Nikhil Bhat", "Dr.Ananya V Nair"};
			return oncologyList;
		}
		else if(speciality == "Orthopaedics"){
			String orthopaedicsList[] = {"Dr.Nikhil Kumar", "Dr.Arjun V Hegde", "Dr.Nandini K Patil", "Dr.Arjun Kumar", "Dr.Kavya V Rao", "Dr.Sanjay N Saxena", "Dr.Anand K Malhotra", "Dr.Kishore S Hegde", "Dr.Suresh Reddy", "Dr.Pooja Kulkarni", "Dr.Aditya Hegde", "Dr.Priya K Saxena", "Dr.Ritu Chandra", "Dr.Divya Iyer", "Dr.Priya Bhat"};
			return orthopaedicsList;
		}
		else if(speciality == "Neurology"){
			String neurologyList[] = {"Dr.Neha Gupta", "Dr.Sunita R Saxena", "Dr.Vivaan Mukherjee", "Dr.Neha V Kumar", "Dr.Pooja K Mehta", "Dr.Pranav K Sethi", "Dr.Divya V Saxena", "Dr.Pooja Chandra", "Dr.Swathi Iyer", "Dr.Meera Sethi", "Dr.Vivaan Kapoor", "Dr.Nandini S Hegde", "Dr.Nikhil R Sethi", "Dr.Anita K Mukherjee", "Dr.Aarav K Chandra"};
			return neurologyList;
		}
		else if(speciality == "Neurosurgery"){
			String neurosurgeryList[] = {"Dr.Rohit Joshi", "Dr.Meera Rao", "Dr.Neha Reddy", "Dr.Ritu R Shetty", "Dr.Mahesh S Banerjee", "Dr.Aditya S Kulkarni", "Dr.Mahesh Kumar", "Dr.Anita R Menon", "Dr.Lakshmi Kumar", "Dr.Asha K Bhat", "Dr.Shreya R Mehta", "Dr.Vikram Menon", "Dr.Rohit Menon", "Dr.Shreya Shetty", "Dr.Meera V Desai"};
			return neurosurgeryList;
		}
		else if(speciality == "Gastroenterology"){
			String gastroenterologyList[] = {"Dr.Rohit Gowda", "Dr.Aarav R Menon", "Dr.Ananya V Singh", "Dr.Kavya Gupta", "Dr.Asha N Naidu", "Dr.Divya Das", "Dr.Kishore N Mehta", "Dr.Mahesh R Jain", "Dr.Mahesh S Nair", "Dr.Nandini Jain", "Dr.Sanjay Iyer", "Dr.Kishore Kulkarni", "Dr.Pranav Joshi", "Dr.Arjun V Sharma", "Dr.Karan Kumar"};
			return gastroenterologyList;
		}
		else if(speciality == "Gastrointestinal Surgery"){
			String gastrointestinalSurgeryList[] = {"Dr.Suresh Joshi", "Dr.Aditya Naidu", "Dr.Divya Jain", "Dr.Nandini K Gowda", "Dr.Divya S Singh", "Dr.Arjun S Nair", "Dr.Kishore S Saxena", "Dr.Nikhil Iyer", "Dr.Arjun K Kapoor", "Dr.Ritu S Gowda", "Dr.Swathi Sethi", "Dr.Priya Sharma", "Dr.Priya Singh", "Dr.Asha Kumar", "Dr.Neha Verma"};
			return gastrointestinalSurgeryList;
		}
		else if(speciality == "Urology"){
			String urologyList[] = {"Dr.Nandini Naidu", "Dr.Asha Naidu", "Dr.Priya Singh", "Dr.Suresh Malhotra", "Dr.Ananya N Kumar", "Dr.Pranav Das", "Dr.Divya Agarwal", "Dr.Pooja R Shetty", "Dr.Ritu Agarwal", "Dr.Sanjay S Verma", "Dr.Suresh Kapoor", "Dr.Aarav Agarwal", "Dr.Meera Gowda", "Dr.Asha K Joshi", "Dr.Kishore K Agarwal"};
			return urologyList;
		}
		else if(speciality == "Nephrology"){
			String nephrologyList[] = {"Dr.Suresh Iyer", "Dr.Arjun S Shetty", "Dr.Sanjay Gupta", "Dr.Meera V Joshi", "Dr.Swathi S Sharma", "Dr.Sunita K Das", "Dr.Pooja Das", "Dr.Swathi Mukherjee", "Dr.Sunita Jain", "Dr.Meera Mehta", "Dr.Anand K Agarwal", "Dr.Aditya R Agarwal", "Dr.Kishore Jain", "Dr.Ritu Kulkarni", "Dr.Karan Sharma"};
			return nephrologyList;
		}
		else if(speciality == "Pulmonology"){
			String pulmonologyList[] = {"Dr.Kavya S Mehta", "Dr.Pooja Das", "Dr.Divya V Desai", "Dr.Meera K Mukherjee", "Dr.Karan N Kumar", "Dr.Karan Sharma", "Dr.Pooja Kapoor", "Dr.Priya Kapoor", "Dr.Anand Naidu", "Dr.Swathi Naidu", "Dr.Aarav Gowda", "Dr.Nikhil Verma", "Dr.Neha K Hegde", "Dr.Rahul R Kumar", "Dr.Swathi Menon"};
			return pulmonologyList;
		}
		else if(speciality == "ENT"){
			String entList[] = {"Dr.Sunita K Kapoor", "Dr.Anita V Chandra", "Dr.Swathi N Mehta", "Dr.Anand N Desai", "Dr.Karan Kumar", "Dr.Priya Verma", "Dr.Lakshmi Chandra", "Dr.Divya Sharma", "Dr.Rohit S Menon", "Dr.Divya Kapoor", "Dr.Ananya K Rao", "Dr.Shreya N Verma", "Dr.Ananya Saxena", "Dr.Anita Kumar", "Dr.Vikram Patil"};
			return entList;
		}
		else if(speciality == "Ophthalmology"){
			String ophthalmologyList[] = {"Dr.Vivaan Malhotra", "Dr.Priya N Chandra", "Dr.Aarav Malhotra", "Dr.Kishore V Gupta", "Dr.Priya N Joshi", "Dr.Sanjay Sethi", "Dr.Kishore N Verma", "Dr.Pooja N Saxena", "Dr.Vikram N Sethi", "Dr.Anita Mehta", "Dr.Sunita Kumar", "Dr.Swathi Chandra", "Dr.Anand R Nair", "Dr.Kishore Gupta", "Dr.Shreya R Shetty"};
			return ophthalmologyList;
		}
		else if(speciality == "Obstetrics and Gynaecology"){
			String obstetricsAndGynaecologyList[] = {"Dr.Aditya Patil", "Dr.Pooja Nair", "Dr.Asha K Das", "Dr.Karan Gowda", "Dr.Kishore Shetty", "Dr.Mahesh S Mehta", "Dr.Rohit Mukherjee", "Dr.Rohit R Sethi", "Dr.Priya K Jain", "Dr.Anand K Patil", "Dr.Pranav K Iyer", "Dr.Aarav N Gupta", "Dr.Kishore Chandra", "Dr.Mahesh N Gupta", "Dr.Divya N Reddy"};
			return obstetricsAndGynaecologyList;
		}
		else if(speciality == "Paediatrics"){
			String paediatricsList[] = {"Dr.Aditya Nair", "Dr.Anita Nair", "Dr.Rahul Gowda", "Dr.Anita Malhotra", "Dr.Rahul Malhotra", "Dr.Swathi Bhat", "Dr.Mahesh N Menon", "Dr.Sunita V Verma", "Dr.Meera K Sethi", "Dr.Aditya Gowda", "Dr.Pooja Sethi", "Dr.Anand Mehta", "Dr.Rahul Sharma", "Dr.Pooja Gowda", "Dr.Divya Naidu"};
			return paediatricsList;
		}
		else if(speciality == "Neonatology"){
			String neonatologyList[] = {"Dr.Aditya Gowda", "Dr.Kishore K Sharma", "Dr.Ananya Bhat", "Dr.Divya Menon", "Dr.Priya Sethi", "Dr.Arjun Kulkarni", "Dr.Vivaan Kulkarni", "Dr.Sunita Reddy", "Dr.Priya Malhotra", "Dr.Nikhil N Chandra", "Dr.Shreya Kulkarni", "Dr.Suresh Agarwal", "Dr.Rahul Rao", "Dr.Aarav N Kapoor", "Dr.Ananya N Patil"};
			return neonatologyList;
		}
		else if(speciality == "Dermatology"){
			String dermatologyList[] = {"Dr.Meera S Shetty", "Dr.Arjun R Mukherjee", "Dr.Shreya N Saxena", "Dr.Swathi R Mehta", "Dr.Priya Reddy", "Dr.Vikram Gupta", "Dr.Swathi Mehta", "Dr.Mahesh Singh", "Dr.Swathi Menon", "Dr.Aditya Das", "Dr.Anand Kulkarni", "Dr.Aditya R Mukherjee", "Dr.Lakshmi Verma", "Dr.Divya Shetty", "Dr.Vivaan Chandra"};
			return dermatologyList;
		}
		else if(speciality == "Diabetology/Endocrinology"){
			String diabetologyEndocrinologyList[] = {"Dr.Rohit S Gowda", "Dr.Aarav K Gowda", "Dr.Pranav K Kumar", "Dr.Vikram Rao", "Dr.Sanjay Singh", "Dr.Aarav R Gupta", "Dr.Aditya Saxena", "Dr.Priya Das", "Dr.Vikram Verma", "Dr.Aditya Gowda", "Dr.Karan V Jain", "Dr.Vivaan Jain", "Dr.Nikhil Reddy", "Dr.Aditya N Hegde", "Dr.Lakshmi Malhotra"};
			return diabetologyEndocrinologyList;
		}
		else if(speciality == "Endocrine Surgery"){
			String endocrineSurgeryList[] = {"Dr.Shreya V Mehta", "Dr.Mahesh K Malhotra", "Dr.Ritu Saxena", "Dr.Nikhil V Kapoor", "Dr.Nandini Menon", "Dr.Swathi N Desai", "Dr.Nandini N Bhat", "Dr.Karan N Banerjee", "Dr.Neha V Verma", "Dr.Swathi Desai", "Dr.Swathi V Mukherjee", "Dr.Pooja Mehta", "Dr.Aditya Sharma", "Dr.Karan K Das", "Dr.Arjun S Jain"};
			return endocrineSurgeryList;
		}
		else if(speciality == "General Surgery"){
			String generalSurgeryList[] = {"Dr.Ananya Rao", "Dr.Nandini Kumar", "Dr.Meera Gowda", "Dr.Kishore Agarwal", "Dr.Ritu N Banerjee", "Dr.Anita Kumar", "Dr.Shreya Verma", "Dr.Ritu S Kapoor", "Dr.Rahul Agarwal", "Dr.Lakshmi Gowda", "Dr.Ritu Malhotra", "Dr.Vikram S Kapoor", "Dr.Meera R Naidu", "Dr.Aditya Saxena", "Dr.Neha V Rao"};
			return generalSurgeryList;
		}
		else if(speciality == "General Physician"){
			String generalPhysicianList[] = {"Dr.Nandini Das", "Dr.Aditya Joshi", "Dr.Pranav Gowda", "Dr.Divya Hegde", "Dr.Aarav Saxena", "Dr.Meera Gowda", "Dr.Asha S Patil", "Dr.Nikhil N Sethi", "Dr.Nikhil S Chandra", "Dr.Kishore Malhotra", "Dr.Anita Kumar", "Dr.Nikhil S Iyer", "Dr.Aarav S Reddy", "Dr.Aditya N Desai", "Dr.Kishore R Gowda"};
			return generalPhysicianList;
		}
		else if(speciality == "Internal Medicine"){
			String internalMedicineList[] = {"Dr.Sanjay Banerjee", "Dr.Aditya Hegde", "Dr.Karan N Kapoor", "Dr.Rahul Singh", "Dr.Divya N Desai", "Dr.Rahul Mehta", "Dr.Asha Singh", "Dr.Meera S Mehta", "Dr.Mahesh Sharma", "Dr.Aarav S Saxena", "Dr.Mahesh Reddy", "Dr.Anand R Singh", "Dr.Pranav K Nair", "Dr.Aarav K Gupta", "Dr.Swathi Jain"};
			return internalMedicineList;
		}
		else if(speciality == "Emergency and Trauma"){
			String emergencyAndTraumaList[] = {"Dr.Sunita Patil", "Dr.Anita Kapoor", "Dr.Rahul Singh", "Dr.Mahesh V Jain", "Dr.Aditya R Singh", "Dr.Neha Gowda", "Dr.Rahul Nair", "Dr.Swathi Mukherjee", "Dr.Nandini Banerjee", "Dr.Vikram R Gowda", "Dr.Priya Gupta", "Dr.Neha R Singh", "Dr.Anita R Sharma", "Dr.Sunita N Mehta", "Dr.Ananya Patil"};
			return emergencyAndTraumaList;
		}
		else if(speciality == "Critical Care"){
			String criticalCareList[] = {"Dr.Vivaan R Banerjee", "Dr.Kishore Joshi", "Dr.Nandini Naidu", "Dr.Meera N Rao", "Dr.Karan S Kulkarni", "Dr.Anand Gupta", "Dr.Nikhil Gowda", "Dr.Mahesh Das", "Dr.Nikhil N Saxena", "Dr.Shreya Jain", "Dr.Rohit Das", "Dr.Aditya N Patil", "Dr.Anita S Agarwal", "Dr.Ananya S Shetty", "Dr.Sunita S Gupta"};
			return criticalCareList;
		}
		else if(speciality == "Radiology"){
			String radiologyList[] = {"Dr.Anand N Menon", "Dr.Sanjay Shetty", "Dr.Rohit N Gupta", "Dr.Aditya Gupta", "Dr.Suresh V Gowda", "Dr.Sanjay Mehta", "Dr.Ritu R Naidu", "Dr.Mahesh N Bhat", "Dr.Sanjay Jain", "Dr.Pranav Malhotra", "Dr.Meera V Gowda", "Dr.Suresh N Menon", "Dr.Priya Das", "Dr.Aditya Gowda", "Dr.Mahesh S Jain"};
			return radiologyList;
		}
		else if(speciality == "Interventional Radiology"){
			String interventionalRadiologyList[] = {"Dr.Anand Reddy", "Dr.Karan R Rao", "Dr.Asha S Malhotra", "Dr.Kavya Saxena", "Dr.Aditya N Jain", "Dr.Lakshmi S Chandra", "Dr.Vikram Agarwal", "Dr.Vikram Menon", "Dr.Priya Mukherjee", "Dr.Swathi S Kapoor", "Dr.Aditya Kumar", "Dr.Aarav Agarwal", "Dr.Vikram Hegde", "Dr.Nandini Sethi", "Dr.Karan Das"};
			return interventionalRadiologyList;
		}
		else if(speciality == "Nuclear Medicine"){
			String nuclearMedicineList[] = {"Dr.Priya R Das", "Dr.Asha Malhotra", "Dr.Arjun Iyer", "Dr.Priya Hegde", "Dr.Mahesh Gowda", "Dr.Pooja Joshi", "Dr.Aarav Kumar", "Dr.Kishore K Gowda", "Dr.Nandini Desai", "Dr.Meera Verma", "Dr.Ananya Shetty", "Dr.Anand Sethi", "Dr.Vivaan Sharma", "Dr.Meera R Mehta", "Dr.Aditya Gowda"};
			return nuclearMedicineList;
		}
		else if(speciality == "Haematology"){
			String haematologyList[] = {"Dr.Shreya K Bhat", "Dr.Vikram Saxena", "Dr.Asha R Gupta", "Dr.Suresh R Mukherjee", "Dr.Sanjay Sharma", "Dr.Ritu N Naidu", "Dr.Aditya S Patil", "Dr.Sanjay Reddy", "Dr.Vikram Chandra", "Dr.Rahul Malhotra", "Dr.Arjun S Joshi", "Dr.Divya Kulkarni", "Dr.Meera Bhat", "Dr.Divya R Menon", "Dr.Vivaan Patil"};
			return haematologyList;
		}
		else if(speciality == "Hemato-Oncology"){
			String hematoOncologyList[] = {"Dr.Divya R Menon", "Dr.Vivaan Sethi", "Dr.Rohit S Jain", "Dr.Anita K Sethi", "Dr.Ritu Nair", "Dr.Sunita K Kulkarni", "Dr.Sanjay N Kulkarni", "Dr.Ritu Chandra", "Dr.Nikhil R Mukherjee", "Dr.Swathi K Singh", "Dr.Kishore Kulkarni", "Dr.Aarav Iyer", "Dr.Aditya R Singh", "Dr.Anita N Nair", "Dr.Neha R Patil"};
			return hematoOncologyList;
		}
		else if(speciality == "Medical Oncology"){
			String medicalOncologyList[] = {"Dr.Suresh Malhotra", "Dr.Swathi R Agarwal", "Dr.Aditya S Rao", "Dr.Sanjay N Singh", "Dr.Sunita Chandra", "Dr.Pranav S Singh", "Dr.Aarav R Das", "Dr.Vikram R Agarwal", "Dr.Vivaan Jain", "Dr.Kishore Iyer", "Dr.Rahul Patil", "Dr.Anita K Joshi", "Dr.Suresh K Gowda", "Dr.Divya Rao", "Dr.Ritu K Sethi"};
			return medicalOncologyList;
		}
		else if(speciality == "Surgical Oncology"){
			String surgicalOncologyList[] = {"Dr.Sunita Gowda", "Dr.Aarav V Kapoor", "Dr.Sunita Agarwal", "Dr.Aarav Desai", "Dr.Arjun S Saxena", "Dr.Neha Jain", "Dr.Sunita S Bhat", "Dr.Karan S Banerjee", "Dr.Rohit Sharma", "Dr.Swathi Sethi", "Dr.Divya K Shetty", "Dr.Lakshmi S Gupta", "Dr.Suresh V Agarwal", "Dr.Aditya Verma", "Dr.Mahesh Malhotra"};
			return surgicalOncologyList;
		}
		else if(speciality == "Radiation Oncology"){
			String radiationOncologyList[] = {"Dr.Vikram Bhat", "Dr.Nandini S Rao", "Dr.Ananya K Kumar", "Dr.Rohit Bhat", "Dr.Aditya V Gowda", "Dr.Aditya Patil", "Dr.Anand S Saxena", "Dr.Rohit Shetty", "Dr.Anand V Chandra", "Dr.Anita Mukherjee", "Dr.Ritu Kumar", "Dr.Neha Desai", "Dr.Nikhil V Gowda", "Dr.Rahul Singh", "Dr.Ritu Gowda"};
			return radiationOncologyList;
		}
		else if(speciality == "Organ Transplant"){
			String organTransplantList[] = {"Dr.Kishore Shetty", "Dr.Vikram Shetty", "Dr.Nikhil V Mehta", "Dr.Sanjay Gupta", "Dr.Mahesh Gowda", "Dr.Priya Verma", "Dr.Nandini Agarwal", "Dr.Nandini Chandra", "Dr.Arjun S Sharma", "Dr.Anita Desai", "Dr.Swathi K Chandra", "Dr.Vivaan Mehta", "Dr.Vikram Nair", "Dr.Sanjay V Joshi", "Dr.Sanjay Banerjee"};
			return organTransplantList;
		}
		else if(speciality == "Kidney Transplant"){
			String kidneyTransplantList[] = {"Dr.Suresh Verma", "Dr.Kishore Joshi", "Dr.Neha Malhotra", "Dr.Arjun V Das", "Dr.Asha K Joshi", "Dr.Sanjay K Rao", "Dr.Pranav Menon", "Dr.Sanjay Gowda", "Dr.Divya Kapoor", "Dr.Swathi K Sharma", "Dr.Anand K Mukherjee", "Dr.Rohit Joshi", "Dr.Aditya Patil", "Dr.Pooja N Saxena", "Dr.Meera R Iyer"};
			return kidneyTransplantList;
		}
		else if(speciality == "Liver Transplant and Hepatobiliary Sciences"){
			String liverTransplantAndHepatobiliarySciencesList[] = {"Dr.Arjun R Agarwal", "Dr.Shreya Kumar", "Dr.Nandini Kumar", "Dr.Nandini R Kulkarni", "Dr.Asha R Gowda", "Dr.Nikhil Mukherjee", "Dr.Anand Rao", "Dr.Ritu K Hegde", "Dr.Anand Bhat", "Dr.Lakshmi K Malhotra", "Dr.Nandini R Patil", "Dr.Ritu Jain", "Dr.Aarav Bhat", "Dr.Anand Nair", "Dr.Mahesh K Hegde"};
			return liverTransplantAndHepatobiliarySciencesList;
		}
		else if(speciality == "Plastic and Reconstructive Surgery"){
			String plasticAndReconstructiveSurgeryList[] = {"Dr.Kishore Malhotra", "Dr.Karan Sharma", "Dr.Ananya R Menon", "Dr.Aditya V Hegde", "Dr.Sunita N Singh", "Dr.Rohit K Menon", "Dr.Nikhil N Kulkarni", "Dr.Rohit Banerjee", "Dr.Arjun S Jain", "Dr.Neha Agarwal", "Dr.Nikhil Menon", "Dr.Sunita K Saxena", "Dr.Vivaan R Joshi", "Dr.Aditya V Mehta", "Dr.Asha Desai"};
			return plasticAndReconstructiveSurgeryList;
		}
		else if(speciality == "Physiotherapy and Rehabilitation"){
			String physiotherapyAndRehabilitationList[] = {"Dr.Nandini Agarwal", "Dr.Divya V Jain", "Dr.Lakshmi S Patil", "Dr.Rohit Hegde", "Dr.Vivaan N Jain", "Dr.Rohit K Jain", "Dr.Arjun Menon", "Dr.Ritu Desai", "Dr.Vivaan N Mehta", "Dr.Swathi Malhotra", "Dr.Shreya K Desai", "Dr.Arjun V Jain", "Dr.Kishore Kumar", "Dr.Nandini Bhat", "Dr.Kavya R Shetty"};
			return physiotherapyAndRehabilitationList;
		}
		else if(speciality == "Rheumatology"){
			String rheumatologyList[] = {"Dr.Mahesh K Mukherjee", "Dr.Kishore S Verma", "Dr.Rohit Sharma", "Dr.Divya S Saxena", "Dr.Vikram V Chandra", "Dr.Neha S Desai", "Dr.Swathi S Kulkarni", "Dr.Mahesh Nair", "Dr.Karan R Singh", "Dr.Suresh S Iyer", "Dr.Priya Verma", "Dr.Vivaan Das", "Dr.Aditya K Banerjee", "Dr.Neha N Kapoor", "Dr.Aditya N Rao"};
			return rheumatologyList;
		}
		else if(speciality == "Infectious Diseases"){
			String infectiousDiseasesList[] = {"Dr.Anita Jain", "Dr.Aarav Naidu", "Dr.Divya Kapoor", "Dr.Sanjay S Menon", "Dr.Nikhil Agarwal", "Dr.Shreya Agarwal", "Dr.Aditya K Desai", "Dr.Divya Malhotra", "Dr.Rohit V Gupta", "Dr.Rahul S Mehta", "Dr.Karan N Gowda", "Dr.Sunita Saxena", "Dr.Kavya V Gowda", "Dr.Priya K Shetty", "Dr.Suresh Rao"};
			return infectiousDiseasesList;
		}
		else if(speciality == "Mental Health and Behavioural Sciences"){
			String mentalHealthAndBehaviouralSciencesList[] = {"Dr.Rohit Jain", "Dr.Nandini Banerjee", "Dr.Shreya R Gupta", "Dr.Rohit Agarwal", "Dr.Arjun N Malhotra", "Dr.Vivaan K Das", "Dr.Lakshmi N Chandra", "Dr.Priya Hegde", "Dr.Rahul R Kumar", "Dr.Ritu K Agarwal", "Dr.Rahul K Jain", "Dr.Kavya K Menon", "Dr.Pranav Malhotra", "Dr.Kishore Shetty", "Dr.Divya Kapoor"};
			return mentalHealthAndBehaviouralSciencesList;
		}
		else if(speciality == "Dental Science"){
			String dentalScienceList[] = {"Dr.Nikhil N Desai", "Dr.Rahul V Reddy", "Dr.Sunita K Mukherjee", "Dr.Ritu Sharma", "Dr.Vikram Menon", "Dr.Divya R Das", "Dr.Anand K Verma", "Dr.Anita Rao", "Dr.Meera V Shetty", "Dr.Nandini Rao", "Dr.Vivaan V Sharma", "Dr.Suresh Reddy", "Dr.Priya N Singh", "Dr.Vikram V Bhat", "Dr.Nikhil Hegde"};
			return dentalScienceList;
		}
		else if(speciality == "Vascular Surgery"){
			String vascularSurgeryList[] = {"Dr.Sanjay V Singh", "Dr.Swathi Saxena", "Dr.Karan Sharma", "Dr.Asha S Menon", "Dr.Arjun Iyer", "Dr.Lakshmi Mukherjee", "Dr.Mahesh Agarwal", "Dr.Aarav N Rao", "Dr.Anita V Singh", "Dr.Nandini S Hegde", "Dr.Divya N Banerjee", "Dr.Ritu Saxena", "Dr.Rohit Mehta", "Dr.Vivaan N Rao", "Dr.Aarav Jain"};
			return vascularSurgeryList;
		}
		else{
			System.out.println("No speciality found by that name");
		}
		
		return null;
	}
	
	static void getDoctors(String[] doctors, String specialist){
		System.out.println("Doctors found based on "+specialist+" speciality! Listing...");
		for(String doctor:doctors) System.out.println(doctor);
	}
}