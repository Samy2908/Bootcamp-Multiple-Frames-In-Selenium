//write a selenium program using selenium web driver count number of radio buttons in ease my trip and also print text of radio button.

package radiobutton;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.HelperClass;

public class RadioButtonsDemo2 {
	public WebDriver driver;
	@Test
	public void radioButtonTest() throws Exception {
		driver = HelperClass.startBrowser("chrome");
		driver.navigate().to("https://www.easemytrip.com/?utm_campaign=788997081&utm_source=g_c&utm_medium=cpc&utm_term=p_easemytrip%20com%20login&adgroupid=43641715600&gad_source=1&gad_campaignid=788997081&gbraid=0AAAAADo_0-ggsZh2j5b8w93VWIKyMiAbw&gclid=EAIaIQobChMIy7OsgM-6kgMV5KVmAh2Xjx4nEAAYASAAEgJjvPD_BwE");
		totalCount = driver.findElement(By.tagName("radio")).getSize();
	}
}
