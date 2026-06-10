/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part1;

/**
 *
 * @author Student
 */
public class ArrayMethods {
    
           
           //Method for displaying the longest message
           public String longestMessage(String[] storedMessages, int storedMessageIndex){
               
               String longestMessage = "";
               
               for(int i = 0; i < storedMessageIndex; i++){
                   
                   if (storedMessages[i].length() > longestMessage.length()){
                       
                       longestMessage = storedMessages[i];
                   }
               }
               
               return longestMessage;
           }
           
           //Method for message ID search
           public String searchMessageId(String[] messageIds, String[] storedMessages, String searchId, int storedMessageIndex){
               
               for(int i = 0; i < storedMessageIndex; i++){
                   
                   if(messageIds[i].equals(searchId)){
                       
                       return storedMessages[i];
                   } 
               }
               
               return "Message ID not found.";
           }
           
           //Method for recipient search
           public String searchRecipient(String[] recipients, String[] storedMessages, String recipient, int storedMessageIndex){
               
               String result = "";
               
               for (int i = 0; i < storedMessageIndex; i++){
                   
                   if (recipients[i].equals(recipient)){
                       
                       result = result + "\n" + storedMessages[i];
                   }
               }
               
               return result.trim(); //White space removal for tests.
           }
           
           //Method for message deletion
           public String deleteMesssage(String[] messageHashes, String[] storedMessages, String searchHash, int storedMessageIndex){
               
               for (int i = 0; i < storedMessageIndex; i++){
                   
                   if(messageHashes[i].equals(searchHash)){
                       
                       String deletedMessage = storedMessages[i];
                       
                       storedMessages[i] = null;
                       
                       return "Message: \"" + deletedMessage + "\" successfully deleted.";
                   }
               }
               
               return "Message hash not found.";
           }
           
           //Method for report display
           public String displayReport(String[] messageHashes, String[] recipients, String[] storedMessages, String[] messageIds, int storedMessageIndex){
               
               String report = "";
               
               for (int i = 0; i < storedMessageIndex; i++){
                   
                   report = report + "Message ID: " + messageIds[i]
                           + "\nMessage Hash: " + messageHashes[i]
                           + "\nRecipient: " + recipients[i]
                           + "\nMessage: " + storedMessages[i]
                           +"\n\n";
               }
               
               return report;
           }
    
}
