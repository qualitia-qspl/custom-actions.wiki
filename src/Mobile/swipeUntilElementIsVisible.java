package Mobile;

import com.appium.wrappers.General;
import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.libraries.ObjectInfo;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.Dimension;

public class swipeUntilElementIsVisible extends General {
    public ActionResponse swipeUntilElementIsVisible(ObjectInfo object, String maxSwipe, String direction) {

        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();
        actionResponse.setExecutionResult(ExecutionResult.FAILED);
        try {
            Dimension dimensions = getMobileDriver().manage().window().getSize();
            double bottomMostYCoordinatePercentage = 0.7; //Changed
            double topMostYCoordinatePercentage = 0.2; //Changed

            double rightMostXCoordinatePercentage = 0.8;
            double leftMostXCoordinatePercentage = 0.01;

            int x1 = 0,y1 = 0,x2 = 0,y2=0;

            if (direction.equalsIgnoreCase("up")) //Swipe up - Move finger from down to up
            {
                y2 = (int)((dimensions.getHeight() * bottomMostYCoordinatePercentage));
                x2 =(int)((dimensions.getWidth() * leftMostXCoordinatePercentage));
                x1 = 0;
                y1 = (int)((dimensions.getHeight() * topMostYCoordinatePercentage));//Changed
                applicationLogger.writeToInfoLog("X co-ordinate :"+x1+" Y co-ordinate: "+y1);
            } else if (direction.equalsIgnoreCase("down"))

            {

                y1 = (int)((dimensions.getHeight() * bottomMostYCoordinatePercentage));  //Changed
                y2 = (int)((dimensions.getHeight() * topMostYCoordinatePercentage));
                x2 =(int)((dimensions.getWidth() * leftMostXCoordinatePercentage));
                x1 = 0;
                applicationLogger.writeToInfoLog("X co-ordinate :"+x2+" Y co-ordinate: "+y2);
            }

            boolean isElementFound = false;
            int i=0;

            while(i<=Integer.valueOf(maxSwipe)){
                applicationLogger.writeToInfoLog("*****checking if object is present*****");
                io.appium.java_client.MobileElement element = exist(object,applicationLogger);

                if (element != null) {
                    isElementFound = true; //break if object found
                    break;
                }

                applicationLogger.writeToInfoLog("Perfoming swipe: "+i);
                TouchAction action = new TouchAction(getMobileDriver());
                action.press(PointOption.point(x1, y1))
                        .waitAction()
                        .moveTo(PointOption.point(x2, y2))
                        .release()
                        .perform();

                i++;
            }

            if(isElementFound == true)
                applicationLogger.writeToInfoLog("Element Found");
            else
                applicationLogger.writeToInfoLog("Element Not Found after Swiping");

            applicationLogger.writeToInfoLog("Successfully swiped in "+direction+" direction.");
            actionResponse.setMessage("Successfully swiped in "+direction+" direction.");
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
        } catch (Exception ex) {
            applicationLogger.writeToErrorLog("Exception message", ex);
            actionResponse.setMessage("Failure message");
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
        }
        return actionResponse;
    }
}
