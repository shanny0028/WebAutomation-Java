package dataProvider;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelReader {
     LinkedHashMap<String, String> Mydata = new LinkedHashMap<String, String>();
    List<Map<String, String>> datalist = new ArrayList<Map<String, String>>();

    public List<Map<String, String>> getexceldata(String Sheett) throws IOException {
//Its available on make selenium easy site also
        String path=System.getProperty("user.dir");
        System.out.println("))))))))))"+path);
        FileInputStream fs = new FileInputStream(path+"\\configs\\Data.xlsx");
//Creating a workbook
        // XSSFWorkbook workbook = (XSSFWorkbook) WorkbookFactory.create(fs);
        Workbook workbook = WorkbookFactory.create(fs);
        XSSFSheet sheet = (XSSFSheet) workbook.getSheet(Sheett);
        int last = sheet.getLastRowNum();
        int first = sheet.getFirstRowNum();

        //creating a Sheet object
        //get all rows in the sheet
        int rowCount = last - first;
  //      System.out.println("Row count"+"   "+ rowCount);

        //iterate over all the row to print the data present in each cell.
        for (int i = 1; i <= rowCount; i++) {

            //get cell count in a row
            int cellcount = sheet.getRow(i).getLastCellNum();

//            System.out.println("Cell count"+"   "+cellcount);

            //iterate over each cell to print its value
            System.out.println("Current row Number is " + "  " + i);
            Mydata = new LinkedHashMap<String, String>();

//            LinkedHashMap<String, String> Mydata = null;
            for (int j = 0; j < cellcount; j++) {
//                System.out.print(sheet.getRow(Raw).getCell(j).getStringCellValue() + ",");
                String header = sheet.getRow(0).getCell(j).getStringCellValue();
                String celldata = sheet.getRow(i).getCell(j).getStringCellValue();

                Mydata.put(header, celldata);
//                System.out.println("map size checking"+"   "+Mydata.size());
//                System.out.println(Mydata);

            }
            datalist.add(Mydata);
            System.out.println("data added inlist");

            for (int p = 0; p < datalist.size(); p++) {
                System.out.println(datalist.get(p) + "@@@@@@@");
            }
//            System.out.println("size of list"+"----   "+datalist.size());

        }
        System.out.println("##################");
        System.out.println(datalist.get(0).get("NAME"));
        System.out.println(datalist.get(0).get("SURNAME"));
        System.out.println(datalist.get(0).get("CITY"));
        System.out.println(datalist.get(1).get("NAME"));
        System.out.println(datalist.get(1).get("SURNAME"));
        System.out.println(datalist.get(1).get("CITY"));
        return datalist;

    }
}
