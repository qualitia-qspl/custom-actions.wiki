package web;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.utilities.FwUtil;
import com.qualitia.utilities.NumberUtil;
import com.webdriverfw.Wrappers.General;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CustomReadFile extends General {

    /**
     * This method get the value of particular column, store it in list and return by converting it into String
     * @param sheet, type of sheet (HSSFSheet for .xls and XSSFSheet for .xlsx)
     * @param col, column number
     * @return String data
     */
    String getColumnData(Sheet sheet, Integer col) {

        // list to store cell value
        List<String> cellValueList = new ArrayList();
        for (int rowNum = 1; rowNum <= sheet.getLastRowNum(); rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row != null) {
                //getting cell of (column-1)th column from each row
                Cell cell = row.getCell(col - 1);
                if (cell != null) {
                    cellValueList.add(cell.getStringCellValue());
                }
            }
        }
        // converting list to array
        Object[] cellValueArray = cellValueList.toArray();

        //converting data array in string, separated by "^"
        StringBuilder items = new StringBuilder();
        for(int k = 0; k < cellValueArray.length; ++k) {
            if(cellValueArray[k]!=null) {
                items.append(cellValueArray[k]);
            }
            if (cellValueArray.length != k + 1) {
                items.append('^');
            }
        }
        return items.toString();

    }

    /**
     * This action will read csv, xls and xlsx file and store the data of particular column which is given as parameter.
     * Stored data is separated by "^" in key.
     * All parameters are mandatory.
     *
     * @param filePath location of file
     * @param column   column number to be stored, start from 1
     * @param sheetName name of the sheet
     * @param key      to store data
     * @return actionResponse
     */
    public ActionResponse readFileDataByColumn(String filePath, String column, String sheetName, String key) {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        String line;
        String splitBy = ",";

        //checking that column is positive integer or not
        if (!NumberUtil.isPostiveInteger(column)) {
            actionResponse.setMessage("Index value '" + column + "' provided is invalid please check.", FailureCategories.Category.INVALID_TEST_DATA);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }

        //checking for correct extension of file
        if (!(FilenameUtils.getExtension(filePath).equals("csv") || FilenameUtils.getExtension(filePath).equals("xls") || FilenameUtils.getExtension(filePath).equals("xlsx"))) {
            actionResponse.setMessage("The file extension is not valid, please Verify.", FailureCategories.Category.UNSUPPORTED_ACTION);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }

        try {
            String result = "";
            int col = Integer.parseInt(column);
            if (FilenameUtils.getExtension(filePath).equals("csv")) {
                BufferedReader br = new BufferedReader(new FileReader(filePath));
                int i = 0, rowCount = 0;
                //calculating actual column count by length of each line separated by comma
                int actualColumnsPresent = br.readLine().split(splitBy).length;
                // getting row count by counting lines
                while (br.readLine() != null) {
                    rowCount++;
                }

                //checking if given column is smaller or equal than actual columns
                if (col > actualColumnsPresent) {
                    actionResponse.setMessage("Cannot access col '" + col + "' , file have '" + actualColumnsPresent + "' columns, please verify.", FailureCategories.Category.INVALID_TEST_DATA);
                    actionResponse.setExecutionResult(ExecutionResult.FAILED);
                    return actionResponse;
                }

                // data array to store column data present in csv
                String[] data = new String[rowCount];
                br = new BufferedReader(new FileReader(filePath));
                br.readLine();
                while ((line = br.readLine()) != null) {
            /*
                splitting each line by comma and storing it in array
                getting (column-1)th column from split line array and storing it in data
            */
                    String[] splitLine = line.split(splitBy);
                    data[i] = splitLine[col - 1];
                    i = i + 1;
                }
                //converting data array in string, separated by "^"
                result = FwUtil.convertToArrayString(data);
            } else if (FilenameUtils.getExtension(filePath).equals("xls") || FilenameUtils.getExtension(filePath).equals("xlsx")) {
                FileInputStream fis = new FileInputStream(filePath);

                if(FilenameUtils.getExtension(filePath).equals("xls")) {
                    HSSFWorkbook wb = new HSSFWorkbook(fis);
                    HSSFSheet hSSFSheet = wb.getSheet(sheetName);
                    if (hSSFSheet == null) {
                        actionResponse.setMessage(" The Sheet named '" + sheetName + "' doesnt exist. Please verify", FailureCategories.Category.INVALID_TEST_DATA);
                        return actionResponse;
                    }
                    result = getColumnData(hSSFSheet, col);

                } else {
                    XSSFWorkbook xssfWorkbook = new XSSFWorkbook(fis);
                    XSSFSheet xSSFSheet = xssfWorkbook.getSheet(sheetName);
                    if (xSSFSheet == null) {
                        actionResponse.setMessage(" The Sheet named '" + sheetName + "' doesnt exist. Please verify", FailureCategories.Category.INVALID_TEST_DATA);
                        return actionResponse;
                    }
                    result = getColumnData(xSSFSheet, col);
                }

            }

            //checking if result is getting stored, if not it will fail
            if (storeData(key, result)) {
                actionResponse.setMessage("The data '" + result + "' of column '" + column + "' is stored successfully in key: " + key + ".");
                actionResponse.setExecutionResult(ExecutionResult.PASSED);
            } else {
                actionResponse.setMessage("Failed to store data in key: " + key + ".", FailureCategories.Category.FAILED_TO_STORE_DATA);
                actionResponse.setExecutionResult(ExecutionResult.FAILED);
            }
        } catch (IOException e) {
            actionResponse.setMessage("Exception reading file.", FailureCategories.Category.ACTION_FAILURE);
            applicationLogger.writeToErrorLog(e);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
        }
        return actionResponse;
    }
}
