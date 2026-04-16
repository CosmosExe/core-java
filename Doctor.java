package org.xworkz.healthapp.doctor;

public class Doctor {
    private int doctorId;
    private String doctorName;
    private String designation;
    private String experience;
    private String specializations[];
    private int fees;

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public void setSpecializations(String[] specializations) {
        this.specializations = specializations;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getDesignation() {
        return designation;
    }

    public String getExperience() {
        return experience;
    }

    public String[] getSpecializations() {
        return specializations;
    }

    public int getFees() {
        return fees;
    }
}
