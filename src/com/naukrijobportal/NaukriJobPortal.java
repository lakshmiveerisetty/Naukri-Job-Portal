package com.naukrijobportal;

import java.util.Scanner;

public class NaukriJobPortal {
	public static void main(String[] args) {
		System.out.println("============Naukri Job Portal============");
		Scanner sc=new Scanner(System.in);
		System.out.print("Hello i am ");
		String name=sc.nextLine();
       System.out.println("Hello, May i speak with " + name );
    	   System.out.println("Yes !! Who is this");
    	   
    	   System.out.println("Am i speaking at a convenient time");
    	   String speak=sc.nextLine();
    	   
    	   if(speak.equalsIgnoreCase("yes")) {
    		   System.out.println("Ok");
    		   
    		   System.out.println("I am from Naukri job Portal can i know your details");
    		   System.out.println("which year pass-out/graduation year");
    		   int passout=sc.nextInt();
    		   
    		   if(passout>=2020 && passout<=2026) {
    			   System.out.println("You are eligible for this job");
    			   
    			   System.out.println("Do you have any career gap");
    			   String career=sc.next();
    			   sc.nextLine();
    			   
    			   if(career.equalsIgnoreCase("no")) {
    				   System.out.println("you are eligible");
    				   
    				   System.out.println(" Tell me your recent Educational Status and percentage");
    				   
    				   System.out.println("Are you completed or pursuing btech");
    				   System.out.println("degree status");
    				   String highest=sc.nextLine();
    				   System.out.println("Are you completed inter or diploma");
    				   String after=sc.nextLine();
    				   System.out.println("Are you completed 10th");
    				   String before=sc.nextLine();
    				   
    				   if(highest.equalsIgnoreCase("btech")) {
    					   if(after.equalsIgnoreCase("inter")) {
    						   if(before.equalsIgnoreCase("yes")) {
    							   System.out.println("You are eligible");
    							   
    							   System.out.println("Enter your percentage");
    							   System.out.println(highest +" percentage");
    		    				   float high=sc.nextFloat();
    							   System.out.println(after + " percentage");
    		    				   double af=sc.nextDouble();
    							   System.out.println("10th percentage " );
    		    				   float be=sc.nextFloat();
    		    				   sc.nextLine();
    							   if(high>=60 && af>=60 && be>=60) {
    								   System.out.println("You are eligible");
    								   
    								   System.out.println("Which languages do you know");
    								   String languages=sc.nextLine();
    								   
    								   if(languages.equalsIgnoreCase("java") || languages.equalsIgnoreCase("python")) {
    									   System.out.println("Ok you are eligible");
    								   }else {
    									   System.out.println("Sorry you are not eligible");
    								   }
    								   
    								   
    							   }else {
    								   System.out.println("Your percentage is not matching");
    							   }
    							   
    						   }else {
    							   System.out.println("You are not eligible");
    						   }
    					   }else {
    						   System.out.println("Sorry your education qualification is not matching");
    					   }
    				   }else {
    					   System.out.println("Your education qualification is not matching");
    				   }
    				   
    			   }else {
    				   System.out.println("Sorry you are not eligible");
    			   }
    		   }else {
    			   System.out.println("Sorry you are not eligible for this job");
    		   }
    		   
    		   
    	   }else {
    		   System.out.println("No i have some work");
    	   }
	   sc.close();	
	}
}
