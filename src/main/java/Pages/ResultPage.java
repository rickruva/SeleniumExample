package Pages;

import Utils.Driver;
import lombok.Data;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
@Data
public class ResultPage {


    @FindBy(xpath = "//cite")
    private List<WebElement> expectedResult;

    public ResultPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }
}
