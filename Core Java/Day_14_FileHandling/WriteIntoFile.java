package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteIntoFile {

	public static void main(String[] args) throws IOException {
		FileWriter f=new FileWriter("D:\\javaa\\Pratik.txt");
		f.write("Hello pratik How Are you Hello pratik How Are youHello pratik How Are youHello pratik How Are you");
f.close();
System.out.println("Data Stored");
	}

}
