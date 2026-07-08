package tests.Widgets;

import bases.BasePage;
import org.testng.annotations.Test;
import pages.DatePickerPage;

public class DateTest extends BasePage {
    @Test
    public void testChoseDate(){
        DatePickerPage date = new DatePickerPage(driver);
        date.selectDate("31","July","2024");
    }
}
