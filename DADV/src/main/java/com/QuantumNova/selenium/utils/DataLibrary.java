package com.QuantumNova.selenium.utils;

import java.io.IOException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataLibrary {
	
	public static String[][] readData(String filePath) throws IOException {

	    XSSFWorkbook excel = new XSSFWorkbook("src/main/java/data/" + filePath + ".xlsx");

	    XSSFSheet sheet = excel.getSheet("sheet1");

	    int lastRowNum = sheet.getLastRowNum();
	    short lastCellNum = sheet.getRow(lastRowNum).getLastCellNum();

	    String[][] dataWareHouse = new String[lastRowNum][lastCellNum];

	    DataFormatter formatter = new DataFormatter();

	    for (int i = 1; i <= lastRowNum; i++) {
	        System.out.print("|");

	        for (int j = 0; j < lastCellNum; j++) {

	            String testdata = formatter.formatCellValue(sheet.getRow(i).getCell(j));

	            System.out.print("\t" + testdata + "\t|");

	            dataWareHouse[i - 1][j] = testdata;
	        }

	        System.out.println();
	    }

	    excel.close();

	    return dataWareHouse;
	}

}