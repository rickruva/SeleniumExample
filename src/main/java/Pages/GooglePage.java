package Pages;

import Utils.Driver;
import lombok.Data;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

@Data
public class GooglePage {
    @FindBy(name = "q")
    private WebElement searchBar;

    @FindBy(name = "btnK")
    private WebElement searchButton;

    @FindBy(xpath = "//cite")
    private List<WebElement> expectedResult;

    public GooglePage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }
}
