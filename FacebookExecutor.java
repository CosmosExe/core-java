package com.xworkz.meta;

import com.xworkz.meta.account.Account;
import com.xworkz.meta.facebook.Facebook;

public class FacebookExecutor {
    public static void main(String[] args) {
        Facebook facebook = new Facebook();

        Account rinith = new Account();

        rinith.setAccountId(10);;
        rinith.setFirstName("Rinith");
        rinith.setLastName("Ramesh");
        rinith.setGender("Male");
        rinith.setDateOfBirth("08-10-2004");
        rinith.setEmail("noobsnightmre@gmail.com");
        rinith.setMobileNumber(6366327453L);
        rinith.setPassword("Finesse2929");

        Account san = new Account();

        san.setAccountId(20);
        san.setFirstName("Sanjana");
        san.setLastName("N H");
        san.setGender("Female");
        san.setDateOfBirth("30-11-2003");
        san.setEmail("sanjananh4210@gmail.com");
        san.setMobileNumber(8867580696L);
        san.setPassword("cherithnh1988");

        facebook.createAccount(rinith);
        facebook.createAccount(san);
        facebook.getAccountDetails();

        facebook.updateEmailById(10, "rinithr1234@gmail.com");
        facebook.updateEmailById(100, "johndoe@gmail.com");

        facebook.updateNumberByFirstName("Rinith", 9844423713L);
        facebook.updateNumberByFirstName("Siddha", 6366327453L);

        facebook.updatePasswordByEmail("sanjananh4210@gmail.com", "sanjananh3210");
        facebook.updatePasswordByEmail("noobsnightmre@gmail.com", "Finesse2929");

        facebook.getAllAccountEmail();
        facebook.getAccountDetails();
    }
}
