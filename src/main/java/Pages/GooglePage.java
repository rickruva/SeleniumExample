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

    @FindBy(className = "tool-item")
    private WebElement creatorLinks;

    public GooglePage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }
}
