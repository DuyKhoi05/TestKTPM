package com.mycompany.nhom09.lop01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

/**
 *
 * @author dangd
 */
public class SeleniumClassTestNG {
    @BeforeClass
    public void launchBrowser(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://elearning.vlu.edu.vn/course/view.php?id=10307");
    }
}
