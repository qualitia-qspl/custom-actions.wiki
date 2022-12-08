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

import java.io.*;

public class CustomReadCSVFile extends General {

    /**
     * This action will read csv, xls and xlsx file and store the data of particular column which is given as parameter.
     * Stored data is separated by "^" in key.
     * All parameters are mandatory.
     *
     * @param filepath location of file
     * @param column   column number to be stored, start from 1
     * @param key      to store data
     * @return
     */
    public ActionResponse readCSVDataByColumn(String filepath, String column, String key) {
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
        if (!(FilenameUtils.getExtension(filepath).equals("csv") || FilenameUtils.getExtension(filepath).equals("xls") || FilenameUtils.getExtension(filepath).equals("xlsx"))) {
            actionResponse.setMessage("The file extension is not valid, please Verify.", FailureCategories.Category.UNSUPPORTED_ACTION);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }

        try {
            String result = "";
            int col = Integer.parseInt(column);
            if (FilenameUtils.getExtension(filepath).equals("csv")) {
                BufferedReader br = new BufferedReader(new FileReader(filepath));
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
                br = new BufferedReader(new FileReader(filepath));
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
            } else if (FilenameUtils.getExtension(filepath).equals("xls") || FilenameUtils.getExtension(filepath).equals("xlsx")) {
                FileInputStream fis = new FileInputStream(new File("C:\\Users\\gaurav.kumar\\Downloads\\file1.xls"));
                HSSFWorkbook wb = new HSSFWorkbook(fis);
                HSSFSheet sheet = wb.getSheetAt(0);

                //getting rowCount of sheet
                int i = 0, rowCount = 0;
                for (Row row : sheet) {
                    Cell cell = row.getCell(0);
                    if (cell != null) {
                        rowCount++;
                    }
                }
                String[] data = new String[rowCount - 1];
                for (int rowNum = 1; rowNum <= sheet.getLastRowNum(); rowNum++) {
                    Row row = sheet.getRow(rowNum);
                    if (row != null) {
                        //getting cell of (column-1)th column from each row
                        Cell cell = row.getCell(col - 1);
                        if (cell != null) {
                            data[i] = cell.getStringCellValue();
                            i++;
                        }
                    }
                }
                //converting data array in string, separated by "^"
                result = FwUtil.convertToArrayString(data);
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
