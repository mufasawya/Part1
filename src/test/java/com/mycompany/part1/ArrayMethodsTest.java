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
public class ArrayMethodsTest {
    
    public ArrayMethodsTest() {
    }

    @Test
    public void testLongestMessage() {
        
        ArrayMethods methods = new ArrayMethods();
        
        String[] storedMessages = {
            "Did you get the cake?", "Where are you? You are late! I have asked you to be on time.", "Ok, I am leaving without you.", "It is dinner time!"};
        
        String expected = "Where are you? You are late! I have asked you to be on time."; 
        
        assertEquals(expected, methods.longestMessage(storedMessages, 4));
        }
    

    @Test
    public void testSearchMessageId() {
        
        ArrayMethods methods = new ArrayMethods();
        
        String[] messageIds = {
            "0838884564", "0838884565", "0838884566", "0838884567"};
        
        String[] storedMessages = {
            "Did you get the cake?", "Where are you? You are late! I have asked you to be on time.", "Ok, I am leaving without you.", "It is dinner time!"};
        
        assertEquals("It is dinner time!", methods.searchMessageId(messageIds, storedMessages, "0838884567", 4));
        }
    

    @Test
    public void testSearchRecipient() {
        
        ArrayMethods methods = new ArrayMethods();
        
        String[] recipients= {
            "+27838884567", "+27838884567", "+27123456789", "+27838884567"};
        
        String[] storedMessages = {
            "Did you get the cake?", "Where are you? You are late! I have asked you to be on time.", "Hi", "Ok, I am leaving without you."};
        
        String expected = "Did you get the cake?\n" + "Where are you? You are late! I have asked you to be on time.\n" + "Ok, I am leaving without you.";
        
        assertEquals(expected, methods.searchRecipient(recipients, storedMessages, "+27838884567", 4));
        }
    

    @Test
    public void testDeleteMesssage() {
        
        ArrayMethods methods = new ArrayMethods();
        
        String[] messageHashes = {
            "MSG1", "MSG2", "MSG3", "MSG4"};
        
        String[] storedMessages = {
            "Did you get the cake?", "Where are you? You are late! I have asked you to be on time.", "Ok, I am leaving without you.", "It is dinner time!"};
        
        String expected = "Message: \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.";
        
        assertEquals(expected, methods.deleteMesssage(messageHashes, storedMessages, "MSG2", 4));
        }
    

    @Test
    public void testDisplayReport() {
        
        ArrayMethods methods = new ArrayMethods();
        
        String[] messageIds = {"0838884567"};
        String[] messageHashes = {"MSG1"};
        String[] recipients = {"+27838884567"};
        String[] storedMessages = {"Did you get the cake?"};
        
        String expected = "Message ID: 0838884567"
                + "\nMessage Hash: MSG1"
                + "\nRecipient: +27838884567"
                + "\nMessage: Did you get the cake?\n\n";
        
        assertEquals(expected, methods.displayReport(messageHashes, recipients, storedMessages, messageIds, 1));
        
    }
    
    @Test
    public void testSentMessagesArray(){
        
        String[] sentMessages = {
            "Did you get the cake?","Where are you? You are late! I have asked you to be on time.", "Ok, I am leaving without you.", "It is dinner time!"};
        
        assertEquals("Did you get the cake?", sentMessages[0]);
        
        assertEquals("It is dinner time!", sentMessages[3]);
        }
    }
    

