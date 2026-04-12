/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class RegisterTest {
    
    public RegisterTest() {
    }
    
    

    /**
     * Test of checkusername method, of class Register.
     */
    @Test
    public void testCheckusernametrue() {
        System.out.println("Username successfully captured");
        String username = "";
        Register instance = new Register();
        boolean expResult = true;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    @Test
    public void testCheckusernamefalse() {
        System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");
        String username = "";
        com.mycompany.quickchat.Register instance = new com.mycompany.quickchat.Register();
        boolean expResult = false;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPassword method, of class Register.
     */
    @Test
    public void testCheckPasswordcomplexitytrue() {
        System.out.println("Password successfully captured");
        String password = "";
        Register instance = new Register();
        boolean expResult = false;
        boolean result = instance.checkPasswordcomplexity(password);
        assertEquals(expResult, result);
        
    }
 @Test
    public void testCheckPasswordcomplexityfalse() {
        System.out.println("Password is not correctly formatted; please ensure that your password contains at least eight characters,a capital letter, a number,and a special character");
        String password = "";
        Register instance = new Register();
        boolean expResult = false;
        boolean result = instance.checkPasswordcomplexity(password);
        assertEquals(expResult, result);
    }
    /**
     * Test of checkcellphonenumber method, of class Register.
     */
    @Test
    public void testCheckcellphonenumbertrue() {
        System.out.println("Cellphone number as been successfully added");
        String cellphonenum = "";
        Register instance = new Register();
        boolean expResult = false;
        boolean result = instance.checkcellphonenumber(cellphonenum);
        assertEquals(expResult, result);
        
    }
@Test
    public void testCheckcellphonenumberfalse() {
        System.out.println("Cellphone number is incorrectly formatted or does not contain international code");
        String cellphonenum = "";
        Register instance = new Register();
        boolean expResult = false;
        boolean result = instance.checkcellphonenumber(cellphonenum);
        assertEquals(expResult, result);
    }
    /**
     * Test of registeruser method, of class Register.
     */
    @Test
    public void testRegisteruser() {
        System.out.println("registeruser");
        Register instance = new Register();
        String expResult = "";
        String result = instance.registeruser();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of userlogin method, of class Register.
     */
    @Test
    public void testUserlogin() {
        System.out.println("userlogin");
        Register instance = new Register();
        boolean expResult = false;
        boolean result = instance.userlogin();
        assertEquals(expResult, result);
    }
        
    }
   

