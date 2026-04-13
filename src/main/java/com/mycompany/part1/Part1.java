/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part1;

/**
 *
 * @author Student
 */

import java.util.Scanner;

//Regex patterns used in this class were adapted from https://www.geeksforgeeks.org/java/regular-expressions-in-java/
//Validation logic inspired by https://stackoverflow.com/questions/684468/where-should-validation-logic-be-implemented
public class Part1 {

    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
        
         System.out.print("-------CREATE YOUR ACCOUNT!-------");
    
    System.out.print("\nEnter first name: "); //for login
    String firstName = input.nextLine();
    
    System.out.print("Enter last name: "); //for login
    String lastName = input.nextLine();
    
    
    String username;
    
    
    do {
    System.out.print("\nCreate username: ");
    username = input.nextLine();
    
    if (username.contains("_")&& 
            username.length()<=5){
        System.out.print("Username successfully captured.");
    }else{
        System.out.print("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
    }
    } while (!(username.contains("_") &&
            username.length()<=5));
    
    
    String password;
    
    do {
        System.out.print("\nEnter password: ");
        password = input.nextLine();
        
        if (password.matches(".*[A-Z].*")&&
                password.matches(".*[0-9].*")&&
                password.matches(".*[^a-zA-Z0-9].*")&&
                password.length()>=8){
            System.out.print("Password successfully captured.");
        }else{
            System.out.print("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.");
        }
    }while (!(password.matches(".*[A-Z].*") &&
            password.matches(".*[0-9].*") &&
            password.matches(".*[a-zA-Z0-9].*") &&
            password.length()>=8));
        
        
       String cellphoneNum;
       
       do{
           System.out.print("\nEnter cellphone number: ");
           cellphoneNum = input.nextLine();
           
           if (cellphoneNum.contains("+27") &&
                   cellphoneNum.length() == 12){
          System.out.print("Cellphone successfully added.");
       }else{
               System.out.print("Cellphone number incorrectly formatted or does not contain international code.");
           }
       }while(!(cellphoneNum.contains("+27")&& //+27 is the international code for South Africa
               cellphoneNum.length() ==12)); //12 is the total number for all characters.
       
       
       
       
       System.out.print("\n\n-------LOGIN-------");
       
       
       String inputUsername; String inputPassword;
       
       do{
       
       System.out.print("\nUsername: ");
       inputUsername = input.nextLine();
       
       System.out.print("Password: ");
       inputPassword = input.nextLine();
       
     
       
       if(inputUsername.equals(username)&&
               inputPassword.equals(password)){
           System.out.print("Welcome" + " " + firstName + " " + lastName + "," + " " + "it is great to see you again.");
       }else{
           System.out.print("Username or password incorrect, please try again.");
       }
       }while (!(inputUsername.equals(username)&&
               inputPassword.equals(password)));
    }
}

    

