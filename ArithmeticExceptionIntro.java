package ExceptionHandling;

import java.util.Scanner;

public class ArithmeticExceptionIntro{
	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int first=sc.nextInt();
        System.out.print("Enter Second Number: ");
        int second=sc.nextInt();
        System.out.println("Operation Started");
        try{
            System.out.println(first/second);
        }
        catch(ArithmeticException e){
        	System.out.println("Operation Continued");
            System.out.println(e+"Error: Cannot divide by zero!");
        }
        finally {
        	System.out.println("Operation Ended");
        }
        sc.close();
    }
}
