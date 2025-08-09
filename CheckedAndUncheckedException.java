package ExceptionHandling;
public class CheckedAndUncheckedException {
	
	public static void getCheckedException() {
		try {
			Class.forName("NestedTryCatch");
			System.out.println("Class Existed");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public static void getUncheckedException() {
		try {
			System.out.println(5/0);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public static void main(String[] args) {
		getCheckedException();
		getUncheckedException();
	}
}
