package fileHandling;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readDataFromExcel 
{
	public static void main(String[] args) throws IOException 
	{
		
		String filepath="C:\\Auto-Testing\\GitHub Repository\\3_DataDriven_KeyDriven_Framework\\src\\test\\resources\\NewExcel.xlsx";								//Location Assign Variable
		FileInputStream inputstream=new FileInputStream(filepath);										//Location Provide
		XSSFWorkbook workbook=new XSSFWorkbook(inputstream);											//Get Workbook----- Location
		XSSFSheet sheet=workbook.getSheetAt(0);															//Get Sheet -----Workbook-----Sheet pick based on index place value 
		
		//Using iterator ----forward Loop
		Iterator rowsitr=sheet.rowIterator();															//Row iterator -----forward loop data pick--- Based Sheet				
		while (rowsitr.hasNext()) 																		//Next data present = true ----forward loop
			
		{
			XSSFRow row=(XSSFRow) rowsitr.next();														//Get row data
			
			Iterator cellitr=row.iterator();															//Cell iterator----Forward loop data pick ---based row
			
			while (cellitr.hasNext()) 																	//Next data present = true ---forward loop
			{
				
				XSSFCell cell=(XSSFCell) cellitr.next();												//Get cell data
				
				switch (cell.getCellType()) 
				{																						//Type of data is given ---pick from excel
					case STRING: System.out.print(cell.getStringCellValue());
					break;
	
					case NUMERIC: System.out.print(cell.getNumericCellValue());
					break;
					
					case BOOLEAN: System.out.print(cell.getBooleanCellValue());
					break;
				}
				
				System.out.print(" |  ");
				
				
			}
			
			System.out.println();
			
		}
		
		
		
		
		
		
	}

}
