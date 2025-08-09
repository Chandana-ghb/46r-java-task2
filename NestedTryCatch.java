package ExceptionHandling;

public class NestedTryCatch {
	public static void main(String[] args) {
		try {
			int arr[]= {10,23,45};
			try {
				System.out.println(arr[5]);
			}
			catch(Exception e){
				System.out.println(e);
			}
			try {
				System.out.println(5/0);
			}
			catch(Exception e){
				System.out.println(e);
			}
			try {
				String str=null;
				System.out.println(str.length());
			}
			catch(ArrayIndexOutOfBoundsException e) {
				System.out.println(e);
			}
		}
		catch(Exception e) {
			System.out.println("Outside catch: Some unexpected error occurred! "+e);
		}
		finally {
			System.out.println("Operation ended");
		}
	}
}
