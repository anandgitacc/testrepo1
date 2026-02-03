package org.clsbs;

import java.io.IOException;
import java.text.ParseException;

public class BsclUt extends Bscls {
	
	public static void main(String[] args) throws IOException, ParseException {
		
		Bscls bs = new Bscls();
		String dataFromExcelFile = bs.getDataFromExcelFile("C:\\Users\\user\\MavenProject3\\src\\test\\resources\\Excelfiles\\exceldata.xlsx", 
				"datasheet", 1, 5);
		System.out.println(dataFromExcelFile);
		
	}

}
