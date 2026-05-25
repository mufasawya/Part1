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
    
       // Test for message within character limit.
       @Test
       public void testMessageLengthSuccess(){

       Message message = new Message();

       String expected = "Message ready to send.";

       String actual = message.checkMessageLength("Hi Mike, can you join us for dinner tonight?");

       assertEquals(expected, actual);
}

    // Test for a message exceeding character limit.
     @Test
      public void testMessageLengthFailure(){

      Message message = new Message();

      String longMessage = "Hi Mike, can you join us for dinner tonight? We are planning a special gathering at the restaurant tomorrow evening with everyone from the team attending, and we would really appreciate your presence there because there are several important discussions we need to have regarding the upcoming project deadlines and responsibilities.";

      String expected = "Message exceeds 250 characters by 82, please reduce size.";

      String result = message.checkMessageLength(longMessage);

       assertEquals(expected, result);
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
        
        Message message = new Message();
        
        String expected = "12:0:HITONIGHT";
        
        String result = message.createMessageHash(1234567890L, "Hi Mike, can you join us for dinner tonight?", 0);
        
        assertEquals(expected, result);
    }
    
    //Hash loop for multiple messages.
    @Test
     public void testMultipleHashesLoop(){

          Message message = new Message();

          String[] messages = {

              "Hi Mike, can you join us for dinner tonight?",

                "Hi Keegan, did you receive the payment?"
           };

    String[] remainingHashes = {

      "12:0:HITONIGHT",

       "12:1:HIPAYMENT"
        };

     for(int i = 0; i < messages.length; i++){

    String result = message.createMessageHash(1234567890L, messages[i], i);

    assertEquals(remainingHashes[i], result);
     }

    }

    // Test for option one chosen in messages menu.
    @Test
    public void testSendMessage(){

    Message message = new Message();

    String expected = "Message successfully sent.";

    String result = message.sentMessage(1);

    assertEquals(expected, result);
    }

    @Test
    public void testDisregardMessage(){

    Message message = new Message();

    String expected = "Press 0 to delete the message.";

    String result = message.sentMessage(2);

    assertEquals(expected, result);
    }   

    @Test
     public void testStoreOption(){

     Message message = new Message();

     String expected = "Message successfully stored.";

    String result = message.sentMessage(3);

   assertEquals(expected, result);
     }

    @Test
    public void testPrintMessages(){

      Message message = new Message();

      String result = message.printMessages(1234567890, "12:0:HITONIGHT", "+27718693002", "Hi Mike, can you join us for dinner tonight?");

     String expected =
                    "\nMessage ID: 1234567890"
                  + "\nMessage Hash: 12:0:HITONIGHT"
                  + "\nRecipient: +27718693002"
                  + "\nMessage: Hi Mike, can you join us for dinner tonight?";

         assertEquals(expected, result);
              }

    @Test
     public void testReturnTotalMessages(){

      Message message = new Message();

      int expected = 1;

      int result = message.returnTotalMessages(1);

      assertEquals(expected, result);
    }


    @Test
    public void testStoreMessages(){

    Message message = new Message();

    String expected = "Message successfully stored.";

    String result = message.storeMessages(1234567890, "00:0:HITONIGHT", "+27718693002", "Hi Mike, can you join us for dinner tonight?");

    assertEquals(expected, result);
}

}
    

