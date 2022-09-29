package web;

import com.mysql.jdbc.StringUtils;
import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.utilities.FwUtil;
import com.qualitia.utilities.NumberUtil;
import com.webdriverfw.Wrappers.General;
import org.apache.commons.io.FilenameUtils;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class CustomReadCSVFile extends General {

    /**
     * This action will read csv file and store the data of particular column which is given as parameter.
     * Stored data is separated by "^" in key.
     *
     * @param filepath location of csv file
     * @param column   column of csv file, start from 1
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
        //checking for filepath is empty or not
        if (StringUtils.isNullOrEmpty(filepath)) {
            actionResponse.setMessage("The filepath passed is not valid, please Verify.", FailureCategories.Category.INVALID_TEST_DATA);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }
        //checking for correct extension of file
        if (!FilenameUtils.getExtension(filepath).equals("csv")) {
            actionResponse.setMessage("The file extension is not valid, please Verify.", FailureCategories.Category.INCORRECT_DATA_FORMAT);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }
        try {
            int col = Integer.parseInt(column);
            BufferedReader br = new BufferedReader(new FileReader(filepath));
            int i = 0, rowCount = 0;
            //calculating actual column count by length of each line separated by comma
            int actCol = br.readLine().split(splitBy).length;
            // getting row count by counting lines
            while (br.readLine() != null) {
                rowCount++;
            }

            //checking if given column is smaller or equal than actual columns
            if (col > actCol) {
                actionResponse.setMessage("Cannot access col '" + col + "' , file have '" + actCol + "' columns, please verify.", FailureCategories.Category.INVALID_TEST_DATA);
                actionResponse.setExecutionResult(ExecutionResult.FAILED);
                return actionResponse;
            }

            // data array to store column data present in csv
            String[] data = new String[rowCount];
            br = new BufferedReader(new FileReader(filepath));
            while ((line = br.readLine()) != null) {
                /*
                    splitting each line by comma and storing it in array
                    getting (column-1)th from split line array and storing it in data
                */
                String[] splitLine = line.split(splitBy);
                data[i] = splitLine[col - 1];
                i = i + 1;
            }
            //converting data array in string, separated by "^"
            String result = FwUtil.convertToArrayString(data);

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
