package tests.Widgets;

import bases.BasePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Widgets.Accordion;

public class AccordionTest  extends BasePage {
    @Test
    public void chooseTheFirstAccordion(){
        Accordion accordion = new Accordion(driver);
        accordion.clickAccordionButton();
        String text = accordion.isDisplayTextInside();
        Assert.assertTrue(text.contains("Lorem Ipsum has been"), "Khong the click duoc");
    }
}
