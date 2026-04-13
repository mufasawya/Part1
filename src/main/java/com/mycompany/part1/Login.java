/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part1;

/**
 *
 * @author Student
 */

//Boolean logic explained by https://www.sitepoint.com/boolean-data-type/
public class Login {
    
    public boolean checkUsername(String username){
                 return username.contains("_")&&
                         username.length()<=5;
             }
             
             public boolean checkPasswordComplexity (String password){
                 return password.matches(".*[A-Z].*")&&
                         password.matches(".*[0-9].*")&&
                         password.matches(".*[a-zA-Z0-9].*")&&
                         password.length() >=8;
             }
             
             public boolean checkCellPhoneNumber (String cellphoneNum){
                 return cellphoneNum.contains("+27")&&
                         cellphoneNum.length() == 12;
             }
             
             public String registerUser (String username, String password){
                 
                 if (!checkUsername(username)){
                     return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
                 }
                 
                 
                 if (!checkPasswordComplexity(password)){
                     return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";   
                 }
                      
    
               return "User has been successfully registered.";
             
             }
             
              public boolean loginUser(String inputPassword, String inputUsername){
                
                 String storedUsername = inputUsername;
               String storedPassword = inputPassword;
               
                return storedUsername.equals(inputUsername)&&
                        storedPassword.equals(inputPassword);
            }
            
            
            public String returnLoginStatus(String inputPassword, String inputUsername, String firstName, String lastName){ //firstName and lastName allow output to match specified one in requirements.
                if (loginUser(inputPassword, inputUsername)){
                    return "Welcome" + " " + firstName + " " + lastName + "," + " " + "it is great to see you again.";
                }else{
                    return "Login failed";
                }
            }
            
            
            public String cellphoneNumValidity (String cellphoneNum){ //additional method to meet requirements; couldn't find any other that met them.
                if (cellphoneNum.contains("+27")&&
                        cellphoneNum.length()==12){
                    return "Cell number successfully captured.";
                }else{
                    return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
                }
            }        
                    
                   
         }  


    
 

    

