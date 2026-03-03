package FileHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {

	public static void main(String[] args) throws FileNotFoundException {

		File f=new File("D:\\javaa\\Pratik.txt");
	 Scanner sc=new Scanner(f);
	 while(sc.hasNextLine()) {
		 String data =sc.nextLine();
		 System.out.println(data);
	 }
	}
}