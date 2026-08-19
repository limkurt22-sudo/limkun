package kurtlim12;

import java.util.Scanner;
        
public class Kurtlim12 {
 
    
    public static void main(String[] args) {
        
      Scanner sc = new Scanner(System.in);
      int select;
        
      System.out.println("---WELCOME TO ACTIVITY PORTFOLIO---");
      System.out.println("Name:KURT CEDRIC LIM");
      System.out.println("SECTION:BSIT-2F");
      System.out.println("-----------------------------------");
      System.out.println("CONTENTS");
      System.out.println("-----------------------------------");
      System.out.println("1.Activity No.1");
      System.out.println("Enter Selected Activity:");
      select = sc.nextInt();
       
      if(select == 1){
          Activity1 ac1 = new Activity1();
          ac1.nameGreetings();
      }else{
       System.out.print("Acivity Not Found");
      }    
      }
     
    
    
}
