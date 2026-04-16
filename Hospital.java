package org.xworkz.healthapp.hospital;

import org.xworkz.healthapp.doctor.Doctor;

import java.sql.SQLOutput;

public class Hospital {
    public Doctor doctor[] = new Doctor[5];
    int index;

    public boolean createDoctor(Doctor doctor){
        boolean isDoctorCreated = false;
        boolean isDoctorIdValid = false;
        boolean isDoctorNameValid = false;
        boolean isDesignationValid = false;
        boolean isExperienceValid = false;
        boolean isSpecializationValid = false;
        boolean isFeesValid = false;

        if(doctor.getDoctorId() > 0)
            isDoctorIdValid = true;

        if(doctor.getDoctorName() != null && !doctor.getDoctorName().isEmpty())
            isDoctorNameValid = true;

        if(doctor.getDesignation() != null && !doctor.getDesignation().isEmpty())
            isDesignationValid = true;

        if(doctor.getExperience() != null && !doctor.getExperience().isEmpty())
            isExperienceValid = true;

        if(doctor.getSpecializations().length > 0)
            isSpecializationValid = true;

        if(doctor.getFees() > 0)
            isFeesValid = true;

        if(isDesignationValid && isDoctorIdValid && isDoctorNameValid && isFeesValid && isExperienceValid && isSpecializationValid){
            isDoctorCreated = true;
            this.doctor[index++] = doctor;
        }
        return isDoctorCreated;
    }

    public void getDoctorDetails() {
        for(Doctor doc:doctor) {
            if(doc != null){
                System.out.println("___________________");
                System.out.println("Doctor ID : " + doc.getDoctorId());
                System.out.println("Doctor Name : " + doc.getDoctorName());
                System.out.println("Designation : " + doc.getDesignation());
                System.out.println("Experience : " + doc.getExperience());
                System.out.println("Specializations : ");
                for (String specialization : doc.getSpecializations())
                    System.out.println(specialization);
                System.out.println("Fee Charged : " + doc.getFees());
            }
        }
    }

    public boolean updateFees(int doctorId, int fees){
        boolean isFeesUpdated = false;
        for(Doctor doc:doctor){
            //System.out.println(doc.getDoctorId());
            if(doctorId == doc.getDoctorId()){
                doc.setFees(fees);
                System.out.println("Fees has been updated");
                isFeesUpdated = true;
                return isFeesUpdated;
            }
        }
        System.out.println("Doctor could not be found with the ID : "+doctorId);
        return isFeesUpdated;
    }

    public boolean updateFees(String doctorName, int fees){
        boolean isFeesUpdated = false;
        for(Doctor doc:doctor){
            if(doctorName == doc.getDoctorName()){
                doc.setFees(fees);
                System.out.println("Fees has been updated");
                isFeesUpdated = true;
                return isFeesUpdated;
            }
        }
        System.out.println("Dcotor could not be found with the name : "+doctorName);
        return isFeesUpdated;
    }

    public boolean updateDesignation(int doctorId, String designation){
        boolean isDesignationUpdated = false;
        for(Doctor doc:doctor){
            if(doctorId == doc.getDoctorId()){
                doc.setDesignation(designation);
                System.out.println("Designation has been updated");
                isDesignationUpdated = true;
                return isDesignationUpdated;
            }
        }
        System.out.println("Doctor could not be found with the ID : "+doctorId);
        return isDesignationUpdated;
    }

    public boolean updateDesignation(String doctorName, String designation){
        boolean isDesignationUpdated = false;
        for(Doctor doc:doctor){
            if(doctorName == doc.getDoctorName()){
                doc.setDesignation(designation);
                System.out.println("Designation has been updated");
                isDesignationUpdated = true;
                return isDesignationUpdated;
            }
        }
        System.out.println("Doctor could not be found with the Doctor Name : "+doctorName);
        return isDesignationUpdated;
    }

    public void getDesignationByDoctorName(String doctorName){
        for(Doctor doc:doctor) {
            if (doc != null) {
                if (doctorName == doc.getDoctorName()) {
                    System.out.println("Designation of Doctor " + doctorName + " is " + doc.getDesignation());
                    return;
                } else{
                    System.out.println("Doctor could not be found with the name : " + doctorName);
                    return;
                }

            }
        }
    }

    public void getFeesByDoctorId(int doctorId){
        for(Doctor doc:doctor){
            if(doc != null){
                if(doctorId == doc.getDoctorId()){
                    System.out.println("Fees of Doctor "+doc.getDoctorName()+" with Doctor ID "+doctorId+" is "+doc.getFees());
                    return;
                }
                else{
                    System.out.println("Doctor could not be found with ID : "+doctorId);
                    return;
                }
            }
        }
    }

    public void getSpecializations(){
        for(Doctor doc:doctor){
            if(doc != null){
                System.out.println("Doctor Name : "+doc.getDoctorName());
                System.out.println("Specializations : ");
                for(String specialization:doc.getSpecializations())
                    System.out.println(specialization);
            }
        }
    }
}
