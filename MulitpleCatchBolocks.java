package ExceptionHandling;

public class MulitpleCatchBolocks {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4};
		String str= null;
		int a=5,b=0;
		try {
			System.out.println(str.length());
			System.out.println(arr[8]);
			System.out.println(a/b);		
		}
		catch(ArithmeticException e){
			System.out.println(e);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Valid Exception");
		}
	}
}
