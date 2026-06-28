package com.demowebshop.generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileLIbrary {
	 public String ReadFromPropertyFile(String key) throws IOException {
	        Properties p = new Properties();
	        FileInputStream fis = new FileInputStream("./data/commondata.properties");
	        p.load(fis);
	        return p.getProperty(key);
	    }
	    
	    
	    public String readFromExcelFile(String Sheet,int rowIndex,int colIndex) throws EncryptedDocumentException, IOException {
	    	FileInputStream fis=new FileInputStream("./data/testscripts.xlsx");
	    	Workbook wb = WorkbookFactory.create(fis);
	    	return wb.getSheet(Sheet).getRow(rowIndex).getCell(colIndex).getStringCellValue();
	    }
	    
	    
	    public void writeIntoExcelFile(String Sheet,int rowIndex,int colIndex,String value) throws EncryptedDocumentException, IOException {
	    	FileInputStream fis=new FileInputStream("./data/testscripts.xlsx");
	    	Workbook wb = WorkbookFactory.create(fis);
	    	wb.getSheet(Sheet).getRow(rowIndex).createCell(colIndex).setCellValue(value);
	    	FileOutputStream fos=new FileOutputStream("./data/testscripts.xlsx");
	    	wb.write(fos);
	    	fos.close();
	    }
}
