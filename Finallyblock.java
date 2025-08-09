package ExceptionHandling;
class ChandanaException extends Exception{
	ChandanaException(String name){
		super(name);
	}
}

public class Finallyblock {
	public static void main(String[] args) {
		int a=5;
		int b=3;
		try {
			if(b==3) {
				throw new ChandanaException("Can't divide with 3");
			}
			else {
				int c=a/b;
				System.out.println(c);
			}
		}
		catch(ChandanaException e){
			System.out.println(e);
		}
		finally {
			System.out.println("Finally executed without checking blocks");
		}
	}
}
	