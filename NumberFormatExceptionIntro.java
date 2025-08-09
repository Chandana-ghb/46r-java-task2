package ExceptionHandling;

import java.util.Scanner;

public class NumberFormatExceptionIntro {
	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        System.out.println("Operation Started");
        try{
            int str1=Integer.parseInt(str);
            System.out.println(str1);
        }
        catch(Exception e){
        	System.out.println("Operation Continued");
            System.out.println(e+ "is not a valid integer.");
        }
        finally {
        	System.out.println("Operation Ended");
        }
        sc.close();
    }
}
