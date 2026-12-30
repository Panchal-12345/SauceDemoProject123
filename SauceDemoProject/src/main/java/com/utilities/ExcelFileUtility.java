package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String toReadDataFromExcel(String sheetname,int Rowno,int Cellno) throws EncryptedDocumentException, IOException {
	// create the java representation object of physical file
	FileInputStream fis = new FileInputStream("./src/test/resources/FetchDataFromExcel.xlsx");
	// make a workbook in read mode
	Workbook wb = WorkbookFactory.create(fis);
	// get the control of the sheet
	// using dataformatter class to 
	DataFormatter formatter = new DataFormatter();

	String data = formatter.formatCellValue(wb.getSheet(sheetname).getRow(Rowno).getCell(Cellno));
	//String data = wb.getSheet(sheetname).getRow(Rowno).getCell(Cellno).getStringCellValue();
	wb.close();
	return data;
	

}
}