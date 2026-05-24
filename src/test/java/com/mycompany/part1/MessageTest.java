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
public class MessageTest {
    
    public MessageTest() {
    }
    
    
        @Test
    public void testCheckMessageID() {
    }
    
    //Test for a correctly formatted recipient number.
    @Test
    public void testRecipientCellCorrect(){
        
        Message message = new Message();
        
        String result = message.checkRecipientCell("+27718693002");
        
        assertEquals("Cell phone number successfully captured.", result);
    }
    
    //Test for an incorrectly formatted recipient number.
    @Test
    public void testRecipientCellIncorrect(){
        
        Message message = new Message();
        
        String result = message.checkRecipientCell("08575975889");
        
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code; please correct the number and try again.", result);
    }

    @Test
    public void testCreateMessageHash() {
    }

    @Test
    public void testSentMessage() {
    }

    @Test
    public void testPrintMessages() {
    }

    @Test
    public void testReturnTotalMessages() {
    }

    @Test
    public void testStoreMessages() {
    }

}
    
}
