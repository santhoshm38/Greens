package com.utitlity;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadExcelData {
	public static void readParticularData() {
		try {
			File file = new File("D:\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("sheet1");
			Row row = sheet.getRow(3);
			Cell cell = row.getCell(1);
			
			
			//Convert string into string datatype
			DataFormatter dataformat = new DataFormatter();
			String data = dataformat.formatCellValue(cell);
			System.out.println(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
}
	public static void main(String[] args) {
		readParticularData();
	}
}
