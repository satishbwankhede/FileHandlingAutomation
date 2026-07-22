package fileHandling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class AddDataIntoExcel 
{
	public static void main(String[] args) throws IOException 
	{
		
		XSSFWorkbook workbook=new XSSFWorkbook();											//workbook Created
		
		XSSFSheet sheet=workbook.createSheet("Profile");									//Sheet Created

		Object emp[][]= {
							{"EmpID","EmpName","Post"},
							{101,"AAA","Manager"},
							{102,"BBB","DevOps"},
							{103,"CCC","Team Lead"},
							{104,"DDD", "Project Manager"},
							{105,"EEE","Tester"},
							{101,"EEE","Develpoer"},
						};
		
		
		int rows=emp.length;																//Row Length
		int columns=emp[0].length;															//Column Length
		
		
		System.out.println("No of row :"+rows+" No of Column :"+columns);
		
		for (int r=0; r<rows; r++ )															//Row Loop
				{
					XSSFRow row=sheet.createRow(r);											//Row create Sheet
										
					for (int c = 0; c < columns; c++) 										//Column Loop
					{
						XSSFCell cell=row.createCell(c);									// Column Create Row
						
						Object value=emp[r][c];												//Value Of Different data Type should be allowed in cell
						if (value instanceof String)
							cell.setCellValue((String)value);
						if (value instanceof Integer)
							cell.setCellValue((Integer)value);
						if (value instanceof Boolean)
							cell.setCellValue((Boolean)value);
					}
					
				}
		
		
				String filepath="C:\\Auto-Testing\\GitHub Repository\\3_DataDriven_KeyDriven_Framework\\src\\test\\resources\\NewExcel.xlsx";			//Location assign Variable
				FileOutputStream outputstream=new FileOutputStream(filepath);				//Location Provide
				workbook.write(outputstream);												//Data Write In Workbook		
				
				outputstream.close();														//File Closed
				System.out.println("The Excel Is Created");
				
	}

}
