/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp2;
/**
 *
 * @author Student
 */
public class LOGIN {
//-------------------------
//  these variables store the details of the user
// once a user registers , their details are saved here
//------------------------------------
private String username;
private String password;
private String phoneNumber;

//----------------------------------------
// 1. Check Username
// you are required to show :
// - Username must contain  an undrscore "_"
// - username is no more than 5 characters long 
//----------------------------------------
public boolean checkUsername (String username){
//Username contains "-" 
//Username not longer than 5 characters
return username.contains("_")&& username.length ()<=5;
//------------------------------------------
//2. Check password complexity 
//password requirements :
//-At least 8 characters 
//-At least one Capital letters 
//-At least one number 
//-At least one special numbers 
//-------------------------------------------
public boolean checkPasswordComplexity(String password){

     boolean hasCapital= false;
     boolean hasNumber= false;
     boolean hasSpecial= false;
    int i;

for (int 1=0; i< password.length();1++){ 
     char c =password.charAt(i);
     
     if (Character.isUppercase (c)){
         hasCapital = true;
     }  else if (Character.isDigital(c)){
         hasNumber= true;
     }  else if (!Character.isletterOrDigital(c)){
         hasSpecial= true;
        }
     }

    return password.length()>= 8 &&hasCapital &&hasNumber && hasSpecial ;
}

//check the phone number that starts with +27 and has 12 digits
public boolean checkCellPhoneNumber(String phone) {
    return phone.startsWith("+27")&& phone.length() ==12;
}
//a user after validating the username,passwordand phone number 
//Returns a valid message for each outcome 
public String registerUser(String uername,String password ,String phoneNumber){
    if (!checkUserName(username)){
        return "username is not correctly formatted;please ensure that your usernamecontains an underscoreand is no more than five characters in length.";
    }
    if (!checkPasswordComplexity(password)){
        return "password is not correctly formatted; please ensure that the password containss at least eight characters , a capital letter , a number and a special character.";
    }
    if (!checkcellPhoneNumber(phoneNumber)) {
        return "Cell Phone number incorrectly formatted or does not contains international code.";
    }
    this.username =usename;
    this.password = password;
    this. phoneNumber= phoneNumber ;
}

//allow user to log in their registered credentials 
public boolean loginUser(String username, String password){
    if (success){
        return "welcome"+username+ "it is good to see you again ";
    } else {
        return "username or password incorrect, please try again ";
    }
}
        
        
                
        
    
        

    
    

        
        
        
        
        
        
        
        
        
        
        
       

         
         
         
     
        

    




