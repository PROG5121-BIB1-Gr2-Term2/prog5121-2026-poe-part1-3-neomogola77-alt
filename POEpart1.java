/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart1;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class POEpart1 {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        String name = " ";
        String surname = name + " ";
        int numOfChar = surname.length();
        
        String msg = "Welcome ";
        String msg1 = " ";
        String msg2 = " ";
        String msg5, msg6;
        
        msg5 = msg1.concat(msg2);
        System.out.print(numOfChar);
        System.out.println(msg5);
        msg = msg.toUpperCase();
        
        if (name.length() >= 5)
        {
            System.out.println("your username is too long, please re-enter");
        }
        if (name.contains("_"))
        {
            System.out.println("successfully logged in");
        }
        else
        {
            System.out.println("wrong username; please re-enter");
        }
        
        
        Scanner myPassword = new Scanner(System.in);
        System.out.print("enter your password");
        name = myPassword.nextLine();
        
        name = name.toLowerCase();
        String pletter = surname.substring(numOfChar , numOfChar ).toUpperCase();
        String lastChar = surname.substring(numOfChar , numOfChar );
        String specChar = surname.replace("e", "#");
        specChar = specChar.replace(" ", " ");
        int numChar = specChar.length();
        
        String password = pletter.concat(lastChar);
        password = password.concat(specChar) + numChar;
        
        System.out.println("successfully logged in: " + password);
        
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter your south African phone number");
        String phoneNumber = scanner.nextLine();
        
        String countryCode = "+27";
        String fullphoneNumber = countryCode + phoneNumber;
        
        System.out.println("Full Phone Number: " + fullphoneNumber);
        
        scanner.close();
        
        
        
    }
}
