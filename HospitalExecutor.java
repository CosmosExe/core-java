package org.xworkz.healthapp;

import org.xworkz.healthapp.doctor.Doctor;
import org.xworkz.healthapp.hospital.Hospital;

import javax.print.Doc;

public class HospitalExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        Hospital fortis = new Hospital();

        Doctor rinith = new Doctor();

        rinith.setDoctorId(10);
        rinith.setDoctorName("Rinith");
        rinith.setDesignation("Director");
        rinith.setExperience("20 Years");
        String[] rinithSpecializations= {"Gynaecologist", "General Surgery"};
        rinith.setSpecializations(rinithSpecializations);
        rinith.setFees(2000);

        Doctor san = new Doctor();

        san.setDoctorId(11);
        san.setDoctorName("Sanjana");
        san.setDesignation("HOD");
        san.setExperience("20 Years");
        String[] sanSpecializations = {"Neuro Surgeon", "General Surgery"};
        san.setSpecializations(sanSpecializations);
        san.setFees(2000);

        fortis.createDoctor(rinith);
        fortis.createDoctor(san);

        fortis.getDoctorDetails();
        fortis.updateFees(11, 3000);
        fortis.updateFees("Rinith", 3000);

        fortis.updateDesignation(11, "Principal");
        fortis.updateDesignation("Rinith", "HOD");

        fortis.getDesignationByDoctorName("Rinith");
        fortis.getDesignationByDoctorName("Sanjana");

        fortis.getFeesByDoctorId(10);
        fortis.getFeesByDoctorId(100);

        fortis.getSpecializations();
        fortis.getDoctorDetails();

        System.out.println("Main Ended");
    }
}
