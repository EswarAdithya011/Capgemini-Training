package FileHandling;

import java.io.File;
import java.io.IOException;

public class Create_File {

	public static void main(String[] args) {
File f=new File("D:\\javaa\\Pratik.txt");
try {
	if(f.createNewFile())
	{
		System.out.println("File is Created with name "+f.getName());
	}
	else
	{
		System.out.println("File Allready Created");
	}
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
	}

}
