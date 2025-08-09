package ExceptionHandling;

import java.io.FileReader;

public class FileNotFoundExceptionIntro {
	public static void getFileReaderException(String name){
		System.out.println("Operation Started");
        try{
              FileReader fr=new FileReader(name);
              System.out.println(fr);
        }
        catch(Exception e){
            System.out.println("Operation Continued "+e);
        }
        finally {
        	System.out.println("Operation Ended");
        }
    }
    
    public static void main(String[] args) {
        getFileReaderException("chandana.txt");
    }
}
