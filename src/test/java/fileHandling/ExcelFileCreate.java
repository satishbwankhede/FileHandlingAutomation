package fileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileCreate {
	public static void main(String[] args) throws IOException 
	{
		XSSFWorkbook wb=new XSSFWorkbook();
		FileOutputStream s=new FileOutputStream("C:\\Auto-Testing\\GitHub Repository\\3_DataDriven_KeyDriven_Framework\\src\\test\\resources\\NewExcel.xlsx");
		
		XSSFSheet  ss=wb.createSheet("Profile");
		
		System.out.println("The Excel is Crteated");
		
		wb.write(s);
				
	}

}



 