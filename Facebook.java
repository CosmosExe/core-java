package com.xworkz.meta.facebook;

import com.xworkz.meta.account.Account;

public class Facebook {
    Account account[] = new Account[5];
    int index;

    public boolean createAccount(Account account){
        boolean isAccountCreated = false;
        boolean isAccountIdValid = false;
        boolean isFirstNameValid = false;
        boolean isLastNameValid = false;
        boolean isGenderValid = false;
        boolean isDobValid = false;
        boolean isEmailValid = false;
        boolean isMobileNumberValid = false;
        boolean isPasswordValid = false;

        if(account.getAccountId() > 0)
            isAccountIdValid = true;

        if(account.getFirstName() != null && !account.getFirstName().isEmpty())
            isFirstNameValid = true;

        if(account.getLastName() != null && !account.getLastName().isEmpty())
            isLastNameValid = true;

        if(account.getGender() != null && !account.getGender().isEmpty())
            isGenderValid = true;

        if(account.getDateOfBirth() != null && !account.getDateOfBirth().isEmpty())
            isDobValid = true;

        if(account.getEmail() != null && !account.getEmail().isEmpty())
            isEmailValid = true;

        if(account.getMobileNumber() > 0)
            isMobileNumberValid = true;

        if(account.getPassword() != null && !account.getPassword().isEmpty())
            isPasswordValid = true;

        if(isAccountIdValid && isFirstNameValid && isLastNameValid && isGenderValid && isEmailValid && isDobValid && isMobileNumberValid && isPasswordValid){
            isAccountCreated = true;
            this.account[index++] = account;
        }
        return isAccountCreated;
    }

    public void getAccountDetails(){
        for(Account acc:account){
            if(acc != null){
                System.out.println("______________________");
                System.out.println("Account ID : "+acc.getAccountId());
                System.out.println("First Name : "+acc.getFirstName());
                System.out.println("Last Name : "+acc.getLastName());
                System.out.println("Gender : "+acc.getGender());
                System.out.println("Date of Birth : "+acc.getDateOfBirth());
                System.out.println("Email : "+acc.getEmail());
                System.out.println("Mobile Number : "+acc.getMobileNumber());
                System.out.println("Password : "+acc.getPassword());
            }
        }
    }

    public boolean updateEmailById(int accountId, String email){
        boolean isEmailUpdated = false;
        for(Account acc:account){
            if(acc != null){
                if(accountId == acc.getAccountId()){
                    acc.setEmail(email);
                    System.out.println("Account Email has been updated");
                    isEmailUpdated = true;
                    return isEmailUpdated;
                }
            }
        }
        System.out.println("Account could not be found with the ID : "+accountId);
        return isEmailUpdated;
    }

    public boolean updateNumberByFirstName(String firstName, long mobileNumber) {
        boolean isNumberUpdated = false;
        for (Account acc : account) {
            if (acc != null) {
                if (firstName == acc.getFirstName()) {
                    acc.setMobileNumber(mobileNumber);
                    System.out.println("Mobile number has been updated");
                    isNumberUpdated = true;
                    return isNumberUpdated;
                }
            }
        }
        System.out.println("Account could not be found with name : " + firstName);
        return isNumberUpdated;
    }

    public boolean updatePasswordByEmail(String email, String password){
        boolean isPasswordUpated = false;
        for(Account acc:account){
            if(acc != null){
                if(email == acc.getEmail()){
                    acc.setPassword(password);
                    System.out.println("Password has been updated");
                    isPasswordUpated = true;
                    return isPasswordUpated;
                }
            }
        }
        System.out.println("Account could not be found with Email : "+email);
        return isPasswordUpated;
    }

    public void getAllAccountEmail(){
        for(Account acc:account){
            if(acc != null){
                System.out.println(acc.getFirstName()+" : "+acc.getEmail());
            }
        }
    }
}
