package array;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.*;

public class exception {
	public static void main(String[] args) throws IOException {
		File file=new File("C:\\Users\\Admin\\eclipse-workspace\\Arrays\\src\\txt");
		FileReader fr=new FileReader(file);
		System.out.println((char)fr.read());
	}

}
