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

   
    

   
    }
    
