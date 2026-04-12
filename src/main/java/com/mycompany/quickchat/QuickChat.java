/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;
import java.util.*;
/**
 *
 * @author Student
 */ 
class Register{
        String storedusername;
        String storedpassword;
         String storedcellphonenum;
         Scanner scanuser=new Scanner(System.in);
     
    
    boolean checkusername(String username){
     if(username.contains("_")&& username.length()<=5){
         return true;
     }else{
         return false;
        }
          
    }
     boolean checkPasswordcomplexity(String password){
        if(password.length()>=8 && password.matches(".*\\d.*")&& password.matches(".*[A-Z].*")&& password.matches(".*[a-zA0-9].*")){
           
            return true;
         }else{
            return false;     
    }
          
     }
    boolean checkcellphonenumber(String cellphonenum){
        if(cellphonenum.matches("\\+27[0-9]{9}$")&& cellphonenum.length()==12){
         
            return true;
        
            }else{
            return false;
     
    }
    }
            
String registeruser(){
    Register call=new Register();
    System.out.println("\n========Register =======");
    System.out.println("Enter your username");
    String username=scanuser.nextLine();
    if(checkusername(username)){
        System.out.println("Username successfully captured");
    }else{
        System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");
    }
    System.out.println("Enter your password");
    String password=scanuser.nextLine();
    if(checkPasswordcomplexity(password)){
         System.out.println("Password successfully captured");
    }else{
        System.out.println("Password is not correctly formatted; please ensure that your password contains at least eight characters,a capital letter, a number,and a special character");
    }
    System.out.println("Enter your cellphone number");
    String cellphonenum=scanuser.nextLine();
      if(checkcellphonenumber(cellphonenum)){
          System.out.println("Cellphone number as been successfully added");
      }else{
          System.out.println("Cellphone number is incorrectly formatted or does not contain international code"); 
      }
    
    if (checkusername(username)&& checkPasswordcomplexity(password) && checkcellphonenumber(cellphonenum)){
        System.out.println("Registration successful");
        storedusername=username;
        storedpassword=password;
        storedcellphonenum=cellphonenum;
        call.userlogin();
    }else{
        System.out.println("Registration failed,try again");
    }
            return null;
         
    
}
        boolean userlogin(){
    
    System.out.println("\n==========Login========");
     System.out.println("Enter your name and surname");
     String nameandsurname=scanuser.nextLine();
    System.out.println("Enter your username");
    String username=scanuser.nextLine();
     System.out.println("Enter your password");
     String password=scanuser.nextLine();
  
        if(username.equals(storedusername)&& password.equals(storedpassword)){
         
            System.out.println("Welcome "+ nameandsurname + " It's great to see you again");
         
        
        } else {
            System.out.println("Username or password is incorrect");
       
        
        }
            return false;
           
         

 }
}
public class QuickChat {
    
    public static void main(String[] args) {
      Register call=new Register();
      
      call.registeruser();
      
    }
}




