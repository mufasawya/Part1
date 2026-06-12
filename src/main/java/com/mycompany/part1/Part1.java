/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part1;

/**
 *
 * @author Student
 */

import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter; // for JSON
import java.io.IOException; // for JSON

//Regex patterns used in this class were adapted from https://www.geeksforgeeks.org/java/regular-expressions-in-java/
//Validation logic inspired by https://stackoverflow.com/questions/684468/where-should-validation-logic-be-implemented
public class Part1 {

    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        
        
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
       
       // Part 2 begins here.
    
       System.out.print("\n\n-----WELCOME TO QUICKCHAT!-----");
        
        int menuChoice;
        int messageAmt;
        String recipient;
        String userMessage;
        int messageChoice;
        int messageDeletion;
        int sentMessageCount = 0;
        String messageHash = "";
        int storedChoice;
        
        // 150 was chosen for the array sizes as a reasonable maximum of messages.
        String[] sentMessages = new String[150];
        String[] disregardedMessages = new String[150];
        String[] storedMessages = new String[150];
        String[] sentMessageHashes = new String[150];
        String[] recipients = new String[150];
        String[] storedMessageHashes = new String[150];
        
        long[] messageIds = new long[150];
        
        
        int sentMessageIndex = 0;
        int disregardedIndex = 0;
        int storedMessageIndex = 0;
        
        do{
       System.out.print("\n\n-------MENU-------");
       System.out.print("\n1)Send Messages");
       System.out.print("\n2)Show recently sent messages");
       System.out.print("\n3)Quit");
       System.out.print("\n4)Stored messages");
       
      
           System.out.print("\nPlease make a selection: ");
           menuChoice = input.nextInt();
           
           if(menuChoice > 5 || menuChoice < 1){
               System.out.print("Error. Try again.");
       }
       
           if (menuChoice == 1){
               System.out.print("\nNumber of messages to send: ");
               messageAmt = input.nextInt();
               input.nextLine(); // clears "ENTER" entered after number input.
               
               for(int i=1; i <= messageAmt ; i++){
                   long messageId = 1000000000L + (long) (rand.nextDouble() * 90000000000L);
                   
                   
                   
                   do{
                       System.out.print("\nEnter recipient: ");
                   recipient = input.nextLine();
                   
                       if (recipient.contains("+27")&&
                       recipient.length()==12){
                          
                          do{
                              System.out.print("\n--------------------");
                              System.out.print("\nEnter message: ");
                          userMessage = input.nextLine();
                          
                          String[] messageWords = userMessage.split(" ");
                              
                              String firstWord= messageWords[0].replaceAll("[^a-zA-Z0-9]", "");
                              String lastWord = messageWords[messageWords.length - 1].replaceAll("[^a-zA-Z0-9]", ""); // Regex to remove punctuation marks from hash.
                              
                              String firstTwoDigits = String.valueOf(messageId).substring(0, 2);
                              
                              messageHash = firstTwoDigits + ":" + i + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();
                          
                            if (userMessage.length() > 250){
                             System.out.print("\nPlease enter a message of less than 250 characters.");
                          }else{
                              System.out.print("\n1) Send Message");
                              System.out.print("\n2) Disregard Message");
                              System.out.print("\n3) Store Message");
                              
                              do{ 
                              System.out.print("\nChoose an option: ");
                              messageChoice = input.nextInt();
                              input.nextLine();
                          
                          if (messageChoice == 1){
                              System.out.print("\nMessage successfully sent.");
                              sentMessageCount++;
                              
                             
                              //Array population for sent messages
                              sentMessages[sentMessageIndex] = userMessage;
                              sentMessageHashes[sentMessageIndex] = messageHash;
                              messageIds[sentMessageIndex] = messageId;
                              recipients[sentMessageIndex] = recipient;
                              
                              sentMessageIndex++; //Array counter increase
                              
                             
                              
                              System.out.print("\n\n-----Message information-----");
                              System.out.print("\nMessage ID: " + messageId);
                              System.out.print("\nMessage Hash: " + messageHash);
                              System.out.print("\nRecipient: " + recipient);
                              System.out.print("\nMessage: " + "'" + userMessage + "'");
                            
                              
                              
                              }else if (messageChoice ==2){
                                  
                                  do{
                                      System.out.print("\nPress 0 to delete the message: ");
                                  messageDeletion = input.nextInt();
                                  input.nextLine();
                                  
                                      if (messageDeletion == 0){
                                          System.out.print("Message successfully deleted.");
                                          
                                           //Array population for disregarded messages
                                          disregardedMessages[disregardedIndex] = userMessage;
                                          
                                          disregardedIndex++; //Array counter increase
                                          
                                          System.out.print("\n-------------------");
                                      }else{
                                          System.out.print("Error. Message not deleted.");
                                      }
                                  }while(!(messageDeletion == 0));
                                  
                              }else if (messageChoice == 3){
                                  System.out.print("Message successfully stored.");
                                  
                                  //Array population for stored messages
                                  storedMessages[storedMessageIndex] = userMessage;
                                  storedMessageHashes[storedMessageIndex] = messageHash;
                                  recipients[storedMessageIndex] = recipient;
                                  messageIds[storedMessageIndex] = messageId;
                                  
                                  storedMessageIndex++; //Array counter increase
                                  
                                  messageStorage( //Message storage in JSON
                                            messageId,
                                            messageHash,
                                            recipient,
                                            userMessage);
                                  
                                  System.out.print("\n--------------------");
                              }else{
                                  do{
                                      System.out.print("Invalid choice.");
                                      System.out.print("\nChoose an option: ");
                              messageChoice = input.nextInt();
                              input.nextLine();
                                      
                                  }while(messageChoice >= 4);
                                  
                              }
                              
                              
                              
                          }while(messageChoice > 3);
                          }
                          
                          }while(!(userMessage.length() < 250));
                          
                          
                          
                       }else{
                           System.out.print("Invalid recipient. Please try again.");
                          
                       }
                   }while(!(recipient.contains("+27")&&
                            recipient.length() == 12));
                   
                   
           }
           
           System.out.print("\nTotal messages sent: " + sentMessageCount);
           }
           if (menuChoice == 2){
            System.out.print("\nComing soon!");
            System.out.print("\n--------------------");
           }
           
           if (menuChoice == 3){
           System.exit(0);
           }
           
           if (menuChoice == 4){
               System.out.print("\n-------STORED MESSAGES-------");
               System.out.print("\n1)Senders & Recipients");
               System.out.print("\n2)Longest Stored Message");
               System.out.print("\n3)Search by Message ID");
               System.out.print("\n4)Search by recipient");
               System.out.print("\n5)Delete by Message Hash");
               System.out.print("\n6)Stored Message Details");
               System.out.print("\nPlease make a selection: ");
               storedChoice = input.nextInt();
               
               if (storedChoice == 1){
                   
                   for (int i = 0; i < storedMessageIndex; i++ ){
                       
                       System.out.print("\n--------------");
                       System.out.print("\nSender: " + firstName);
                       System.out.print("\nRecipient: " + recipients[i]);
                       
                   }
               }else if (storedChoice == 2){
                   
                   //Declarations
                   String longestMessage = ""; //Initialising with an empty string
                   String longestRecipient = "";
                   
                   for (int i = 0; i < storedMessageIndex; i++){
                       
                       if(storedMessages[i] != null &&
                               storedMessages[i].length() > longestMessage.length()){
                           
                           longestMessage = storedMessages[i];
                           longestRecipient = recipients[i];
                       }
                   }
                   System.out.print("\n--------------------");
                       System.out.print("\nLongest message: " + longestMessage);
                       System.out.print("\nRecipient: " + longestRecipient);
                   System.out.print("\n--------------------");
                   
               }else if (storedChoice == 3){
                   
                   System.out.print("\n--------------------");
                  
                   System.out.print("\nEnter message ID: ");
                   long searchId = input.nextLong();
                   
                   boolean found = false; //Flag for whether the ID was found or not
                   
                   for (int i = 0; i < storedMessageIndex; i++){
                       
                       if (messageIds[i] == searchId){
                           
                           System.out.print("\n--------------------");
                           System.out.println("\nRecipient: " + recipients[i]);
                           System.out.print("Message: " + storedMessages[i]);
                           System.out.print("\n--------------------");
                           
                           found = true;
                           break;
                       }
                   }
                       //When ID isn't found
                       if (!found){
                           System.out.println("Message ID not found.");
                       }
                   
               }else if (storedChoice == 4){
                   
                   System.out.print("\n--------------------");
                   
                   System.out.print("\nEnter recipient number: ");
                   input.nextLine(); //Removes previous "ENTER"
                   String searchRecipient = input.nextLine();
                   
                   boolean found = false;//Flag for whether recipient was found or not
                   
                   for (int i = 0; i < storedMessageIndex; i++){
                       
                       if (recipients[i] != null &&
                               recipients[i].equals(searchRecipient)){
                           
                           System.out.print("\n--------------------");
                           System.out.print("\nRecipient: " + recipients[i]);
                           System.out.print("\nMessage: " + storedMessages[i]);
                           System.out.print("\n--------------------");
                           found = true;
                       }
                       
                   }
                   //When recipient isn't found
                       if (!found){
                           System.out.println("No messages found for this recipient.");
                       }  
                   
               }else if (storedChoice == 5){
                   
                   System.out.print("\n--------------------");
                   
                   System.out.print("\nEnter message hash: ");
                   input.nextLine(); //Removes previous "ENTER"
                   String searchHash = input.nextLine();
                   
                   boolean found = false; //Flag for whether message hash was found or not
                   
                   for (int i = 0; i < storedMessageIndex; i++){
                       
                       if (storedMessageHashes[i] != null &&
                               storedMessageHashes[i].equals(searchHash)){
           
                       storedMessages[i] = null;
                       storedMessageHashes[i] = null;
                       recipients[i] = null;
                       messageIds[i] = 0;
                       
                       found = true;
                       
                       System.out.println("Message successfully deleted.");
                       
                       break;
                       }
                   }

                       if(!found){
                            System.out.println("Message hash not found.");
                       }
                   
                   
                   
               }else if (storedChoice == 6){
                   
                   System.out.print("\n--------------------");
                   
                   for (int i = 0; i < storedMessageIndex; i++){
                       
                       if(storedMessages[i] != null){
                           System.out.print("\nMessage ID: " + messageIds[i]);
                           System.out.print("\nMessage Hash: " + storedMessageHashes[i]);
                           System.out.print("\nRecipient: " + recipients[i]);
                           System.out.print("\nMessage: " + storedMessages[i]);
                           System.out.print("\n--------------------");
                           
                       }
                   }
               }
               
               
           }
           
           }while(menuChoice != 3);
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
        } 
       
    // Storing messages in a JSON file
       public static void messageStorage(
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

               } catch (IOException e) {

               System.out.println("Error saving message.");

}
}
}
       
    

       