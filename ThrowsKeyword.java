package ExceptionHandling;

public class ThrowsKeyword {
	public static void getData(String str) throws IndexOutOfBoundsException{
		char ch=str.charAt(8);
		try {
			throw new IndexOutOfBoundsException("Error is occured");
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
	
	public static void main(String[] args){
		try {
			String str="chan";
			getData(str);
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
