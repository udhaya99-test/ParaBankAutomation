package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountPage {

    WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getBalance() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        By balance =
                By.xpath("//table[@id='accountTable']//tbody/tr[1]/td[2]");

        String amount =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(balance))
                        .getText();

        System.out.println("Account Balance : " + amount);

        return amount;
    }
}