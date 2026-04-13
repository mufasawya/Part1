/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.part1;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */

//Unit test structure based on a tutorial from https://youtu.be/MOhiM2SXZl0
public class LoginTest {
    
    public LoginTest() {
    }

    @Test
    public void testCheckUsernameCorrect() {
        
        Login login = new Login();
       
        boolean result = login.checkUsername("oros_");
        
        assertTrue(result);
        
    }
    
    @Test
    public void testCheckUsernameFailure() {
        
        Login login = new Login();
        
        boolean result = login.checkUsername("oros");
        
        assertFalse(result);
    }

    @Test
    public void testCheckPasswordComplexityCorrect() {
        
        Login login = new Login();
        
        boolean result = login.checkPasswordComplexity("Keatlegile22!");
        
        assertTrue(result);
    }
    
    @Test
    public void testCheckPasswordComplexityFailure() {
        
        Login login = new Login();
        
        boolean result = login.checkPasswordComplexity("Kea!!!!");
        
        assertFalse(result);
    }

    @Test
    public void testCheckCellPhoneNumberCorrect() {
        
        Login login = new Login();
        
        boolean result = login.checkCellPhoneNumber("+27611727752");
        
        assertTrue(result);
    }
    
    @Test
    public void testCheckCellphoneNumberFailure(){
        
        Login login = new Login();
        
        boolean result = login.checkCellPhoneNumber("0123456");
        
        assertFalse(result);
    }

    //Test for a successful login.
    @Test
    public void testLoginUserSuccessful() {
        
        Login login = new Login();
        
        boolean result = login.loginUser("Keatlegile22!", "oros_");
        
        assertTrue(result);     
       
    }
    
    //Test for a failed login.
     @Test
    public void testLoginUserFailed() {
        
        Login login = new Login();
        
        boolean result = login.loginUser("Kea!!!!", "oros");
        
        assertTrue(result);
       
    }
    
     //Test for a correctly formatted username
        @Test
    public void testCorrectUsernameFormat() {
        
        Login login = new Login();
        
        login.registerUser("kyl_1", "Pass123!");
        
        String result = login.returnLoginStatus("Pass123!", "kyl_1", "Kyle", "User");
        
        assertEquals("Welcome Kyle User, it is great to see you again.", result );
    }
    
    //Test for an incorrectly formatted username.
    @Test
    public void testIncorrectUsernameFormat(){
        
        Login login = new Login();
                
        String result = login.registerUser("kyle!!!!!!", "Pass123!");
        
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", result);
    }
    
    //Test for a correctly formatted password.
    @Test
    public void testPasswordMeetsComplexity(){
        
        Login login = new Login();
        
        String result = login.registerUser("kyl_1", "Ch&&sec@ke99!");
        
        assertEquals("User has been successfully registered.", result);
    }
    
    //Test for an incorrectly formatted password.
    @Test
    public void testPasswordFailsComplexity(){
        
        Login login = new Login();
        
        String result = login.registerUser("kyl_1", "password!");
        
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", result);
    }
    
    //Test for a correctly formatted cellphone number.
    @Test
    public void testCellphoneCorrect(){
        
        Login login = new Login();
        
        String result = login.cellphoneNumValidity("+27838968976");
        
        assertEquals("Cell number successfully captured.", result);
    }
    
    //Test for an incorrectly formatted cellphone number.
    @Test
    public void testCellphoneInorrect(){
        
        Login login = new Login();
        
        String result = login.cellphoneNumValidity("08966553");
        
        assertEquals("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.", result);
    }

   
    

   
    }
    
