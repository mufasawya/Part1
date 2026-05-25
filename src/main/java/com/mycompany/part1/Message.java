/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part1;

/**
 *
 * @author Student
 */
import java.io.FileWriter; // for JSON
import java.io.IOException; // for JSON

public class Message {
     
                   public boolean checkMessageID (long messageId){
                       return String.valueOf(messageId).length()== 10; // Converts messageId to String temporarily   
                   }
                   
                   public String checkRecipientCell (String recipient){ //additional method to meet requirements; couldn't find any other that met them.
                if (recipient.contains("+27")&&
                        recipient.length()==12){
                    return "Cell phone number successfully captured.";
                }else{
                    return "Cell phone number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
                }
                   }
                
                   public String createMessageHash (long messageId, String userMessage, int i){
                       String[] messageWords = userMessage.split(" ");
                              
                              String firstWord= messageWords[0].replaceAll("[^a-zA-Z0-9]", "");
                              String lastWord = messageWords[messageWords.length - 1].replaceAll("[^a-zA-Z0-9]", "");
                              
                              String firstTwoDigits = String.valueOf(messageId).substring(0, 2);
                              
                              String messageHash = firstTwoDigits + ":" + i + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();
                              
                              return messageHash;
                   }
                   
                   public String sentMessage(int messageChoice){
                       
                       if(messageChoice == 1){
                          return "Message successfully sent.";
                           
                       }else if(messageChoice == 2){
                          return "Press 0 to delete the message.";
                          
                       }else if(messageChoice == 3){
                           return "Message successfully stored.";
                           
                       }else{
                           return "Invalid option."; //Included for incorrect choice from the menu.
                       }          
                   }
                   
                   public String printMessages(int messageId, String messageHash, String recipient, String userMessage){
                       
                       String print = "\nMessage ID: " + messageId +
                                      "\nMessage Hash: " + messageHash +
                                      "\nRecipient: " + recipient +
                                      "\nMessage: " + userMessage;
                       
                       return print;
                   }
                   
                   public int returnTotalMessages(int sentMessagesCount){
                       return sentMessagesCount;
                   }
                   
                   // Storing messages in a JSON file
       public String storeMessages(
             long messageId,
               String messageHash,
               String recipient,
               String userMessage){
           
           try {
               
               FileWriter writer = 
                       new FileWriter("messages.json", true);
               
               writer.write("{\n");
               writer.write("\"messageId\":\"" + messageId + "\",\n");
               writer.write("\"messageHash\":\"" + messageHash + "\",\n");
               writer.write("\"recipient\":\"" + recipient + "\",\n");
               writer.write("\"message\":\"" + userMessage + "\"\n");
               writer.write("}\n\n");

               writer.close();
               
               return "Message successfully stored.";

               } catch (IOException e) {

               return("Error saving message.");
                    
               }
       }
           
           public String checkMessageLength(String message){ // Additional method to check message length, as I couldn't find one that did so.

           if(message.length() <= 250){

             return "Message ready to send.";

              }else{

            int charactersExceeded = message.length() - 250;

            return "Message exceeds 250 characters by " + charactersExceeded + ", please reduce size.";
                 }
               }
    

}
