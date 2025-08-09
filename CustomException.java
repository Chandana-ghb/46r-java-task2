package ExceptionHandling;

import java.util.Scanner;

class InvalidAgeException extends Exception{
	InvalidAgeException(String name){
		super(name);
	}
}

public class CustomException {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter age: ");
		int age=sc.nextInt();
		sc.close();
		try {
			if(age<18) {
				throw new InvalidAgeException(age+" age is not valid");
			}
		}
		catch(InvalidAgeException e){
			System.out.println(e);
		}
	}
}
