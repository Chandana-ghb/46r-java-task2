package ExceptionHandling;

public class ArrayIndexOutOfBoundExceptionIntro {
	public static void main(String[] args) {
        int arr[]={10,23,45,67};
        System.out.println("Operation Started");
        try{
            System.out.println(arr[6]);
        }
        catch(Exception e){
        	System.out.println("Operation Continued");
            System.out.println(e+" Error: Index out of bounds!");
        }
        finally {
        	System.out.println("Operation Ended");
        }
    }
}
