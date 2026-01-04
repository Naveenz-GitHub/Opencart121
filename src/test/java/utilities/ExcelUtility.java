package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtility {
		
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	String path;
	
	public ExcelUtility (String path)
	{
		this.path=path;
	}
	public int getRowCount(String sheetname) throws IOException
	{
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetname);
		int rowcount = sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return rowcount;
	}
	public int getCellCount(String sheetname, int rownum) throws IOException
	{
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetname);
		row=sheet.getRow(rownum);
		int cellcount = row.getLastCellNum();
		workbook.close();
		fi.close();
		return cellcount;
	}
	//Getting cell data
	public String getCellData(String sheetname, int rownum, int colnum) throws IOException
		{
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetname);
			row=sheet.getRow(rownum);
			cell=row.getCell(colnum);
			
			DataFormatter formatter = new DataFormatter(); //Returns the formatted value of the cell as a String regardless of the cell type
			String data ;
			try
			{
				//data = cell.toString();
				data=formatter.formatCellValue(cell);
			}
			catch(Exception e)
			{
				data="";
			}
			workbook.close();
			fi.close();
			return data;
		}
	//To Create and enter the data into the cell
		public void setCellData(String sheetname, int rownum, int colnum, String data) throws IOException
		{
			File xlfile = new File(path);
			if(!xlfile.exists()) //If file not exixts create a new file
			{
			  workbook = new XSSFWorkbook();
			  fo = new FileOutputStream(path);
			  workbook.write(fo);
			}
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			if(workbook.getSheetIndex(sheetname)==-1)
				workbook.createSheet(sheetname);
			sheet=workbook.getSheet(sheetname);	
			
			if(sheet.getRow(rownum)==null) //If Row not exixts create a new Row
				sheet.createRow(rownum);
			row=sheet.getRow(rownum);	
			
			cell=row.createCell(colnum); //In the esixting row we're creating a new cell. We're just updating the result whether test case is passed or not
			cell.setCellValue(data);
			fo = new FileOutputStream(path);
			workbook.write(fo);
			workbook.close();
			fi.close();
			fo.close();
		}
		public void fillGreenColour(String sheetname, int rownum, int colnum) throws IOException
		{
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetname);
			
			row=sheet.getRow(rownum);
			cell=row.getCell(colnum);
			
			style=workbook.createCellStyle();
			
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			cell.setCellStyle(style);
			workbook.write(fo);
			workbook.close();
			fi.close();
			fo.close();
		 }
		public void fillRedColour(String sheetname, int rownum, int colnum) throws IOException
		{
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetname);
			
			row=sheet.getRow(rownum);
			cell=row.getCell(colnum);
			
			style=workbook.createCellStyle();
			
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			cell.setCellStyle(style);
			workbook.write(fo);
			workbook.close();
			fi.close();
			fo.close();
	   }

}
