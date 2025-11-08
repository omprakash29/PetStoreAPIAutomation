package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelReader {
	
	public FileInputStream fileInput;
	public FileOutputStream fileOutput;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle cellStyle;
	String path;
	
	public excelReader(String path) {
		this.path = path;
	}
	
	public int getRowCount(String sheetname) throws IOException 
	{
		fileInput = new FileInputStream(path);
		workbook = new XSSFWorkbook(fileInput);
		sheet = workbook.getSheet(sheetname);
		int rowCount = sheet.getLastRowNum();
		workbook.close();
		fileInput.close();
		return rowCount;
	}
	
	public int getCellCount(String sheetname, int rowNo) throws IOException
	{
		fileInput = new FileInputStream(path);
		workbook = new XSSFWorkbook(fileInput);
		sheet = workbook.getSheet(sheetname);
		row = sheet.getRow(rowNo);
		int cellCount = row.getLastCellNum();
		workbook.close();
		fileInput.close();
		return cellCount;
	}
	
	public String getCellData(String sheetname, int rowNo, int colNo) throws IOException
	{
		fileInput = new FileInputStream(path);
		workbook = new XSSFWorkbook(fileInput);
		sheet = workbook.getSheet(sheetname);
		row = sheet.getRow(rowNo);
		cell = row.getCell(colNo);
		
		DataFormatter formater = new DataFormatter();
		String celldata;
		try {
			celldata =  formater.formatCellValue(cell);
		} catch (Exception e) {
			celldata = "";
		}
		workbook.close();
		fileInput.close();
		return celldata;
	}
	
	public void setCellData(String sheetname, int rowNo, int colNo, String data) throws IOException
	{
		File file = new File(path);
		
		if(!file.exists()) // if file path does not exist
		{ 
			workbook = new XSSFWorkbook();
			fileOutput = new FileOutputStream(path);
			workbook.write(fileOutput);
		}
		
		fileInput = new FileInputStream(path);
		workbook = new XSSFWorkbook(fileInput);
		
		if(workbook.getSheetIndex(sheetname) == -1)  // if sheet not exists then create new sheet
		{
			workbook.createSheet(sheetname);
			sheet = workbook.getSheet(sheetname);
		}
		
		if(sheet.getRow(rowNo)== null) // if row does not exist then create new row
		{
			sheet.createRow(rowNo);
			row = sheet.getRow(rowNo);
		}
		
		cell = row.createCell(colNo);
		cell.setCellValue(data);
		fileOutput = new FileOutputStream(path);
		workbook.write(fileOutput);
		workbook.close();
		fileInput.close();
		fileOutput.close();
	}
	
	public void fillGreenColour(String sheetname, int rowNo, int colNo) throws IOException
	{
		fileInput = new FileInputStream(path);
		workbook = new XSSFWorkbook(fileInput);
		sheet = workbook.getSheet(sheetname);
		row = sheet.getRow(rowNo);
		cell = row.getCell(colNo);
		
		cellStyle = workbook.createCellStyle();
		cellStyle.setFillBackgroundColor(IndexedColors.GREEN.getIndex());
		cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(cellStyle);
		workbook.write(fileOutput);
		workbook.close();
		fileInput.close();
		fileOutput.close();
	}
}









