package web;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.utilities.StringUtil;
import com.webdriverfw.Wrappers.General;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.io.BufferedReader;  
import java.io.FileReader;  

public class customReadExcelFile extends General {

	public ActionResponse readCSVFileByIndex(String filepath, String index, String key) {
		ActionResponse actionResponse = getActionResponse();
		ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

		String line = "";
		String splitBy = ",";
		String data = "";
		int new_index = Integer.parseInt(index);

		getWebDriver().manage().timeouts().implicitlyWait(0L, TimeUnit.SECONDS);

		if (StringUtil.isNullorEmpty(filepath)) {
			actionResponse.setMessage("The filepath '" + filepath + "'passed is not valid. Please Verify.", FailureCategories.Category.INVALID_TEST_DATA);
			actionResponse.setExecutionResult(ExecutionResult.FAILED);
			return actionResponse;
		}
		if (StringUtil.isNullorEmpty(key)) {
			actionResponse.setMessage("The key '" + key + "'passed is not valid. Please Verify.", FailureCategories.Category.INVALID_TEST_DATA);
			actionResponse.setExecutionResult(ExecutionResult.FAILED);
			return actionResponse;
		}
		try {
			BufferedReader br = new BufferedReader(new FileReader(filepath));
			if ((line = br.readLine()) != null)
			{
				String[] file = line.split(splitBy);
				data = file[new_index];
			}
			String result = data;
			if (storeData(key, result)) {
				actionResponse.setExecutionResult(ExecutionResult.PASSED);
				actionResponse.setMessage("Data '" + result + "' is stored in key '" + key + "' successfully.");
			} else {
				actionResponse.setExecutionResult(ExecutionResult.FAILED);
				actionResponse.setMessage("Failed to store data '" + result + "' in key '" + key + "'.");
			}
		} catch (IOException e) {
			actionResponse.setMessage("Exception occurred : " + e.getMessage(), FailureCategories.Category.ACTION_FAILURE);
			actionResponse.setExecutionResult(ExecutionResult.FAILED);
			applicationLogger.writeToErrorLog(e);
		}
		return actionResponse;
	}
}
