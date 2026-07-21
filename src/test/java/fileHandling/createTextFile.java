package fileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class createTextFile {

	public static void main(String[] args) throws IOException  {
		
		
		//Create File 
				File f=new File("C:\\Auto-Testing\\Workspace\\FileHandlingOutput\\New_File.txt"); 
				
				if( f.createNewFile())
				{
					System.out.println("the file is created");
						
				}
				else 
				{
					System.out.println("File not created");
				}
				//Write data in File
				FileWriter fw=new FileWriter("C:\\automation\\program\\NewFile.txt");
				
				try 
				{
					fw.write("Hello to everyone");
					System.out.println("The data is Inserted");
				}
				
				finally
				{
					fw.close();
		
				}
	}

}
	
