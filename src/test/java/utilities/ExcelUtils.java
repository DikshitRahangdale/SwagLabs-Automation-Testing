package utilities;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {
    XSSFWorkbook workbook;
    XSSFSheet sheet;
    XSSFRow row;
    XSSFCell cell;
    FileInputStream fileinput;

    public int getRowCount(String filePath,String sheet) throws IOException {
        fileinput=new FileInputStream(filePath);
        workbook=new XSSFWorkbook(fileinput);
       this.sheet=workbook.getSheet(sheet);
       int count=  this.sheet.getLastRowNum();
       workbook.close();
       fileinput.close();
       return count;
    }
    public int getCellCount(String filePath,String sheet,int row) throws IOException {
        fileinput=new FileInputStream(filePath);
        workbook=new XSSFWorkbook(fileinput);
        this.sheet=workbook.getSheet(sheet);
       int cellCount=this.sheet.getRow(row).getLastCellNum();
       workbook.close();
       fileinput.close();
       return cellCount;
    }
    public String getSheetData(String filePath,String sheet,int row,int cell ) throws IOException {
        fileinput =new FileInputStream(filePath);
        workbook=new XSSFWorkbook(fileinput);
        this.sheet=workbook.getSheet(sheet);
        this.row=this.sheet.getRow(row);
        this.cell= this.row.getCell(cell);
        workbook.close();
        fileinput.close();
        String data = this.cell == null ? "" : this.cell.toString();
        return data;

    }
}
