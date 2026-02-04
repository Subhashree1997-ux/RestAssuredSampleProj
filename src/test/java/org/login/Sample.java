package org.login;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import java.net.*;
import java.time.Duration;

public class Sample {

	public static void main(String[] args) throws MalformedURLException {
		XCUITestOptions options = new XCUITestOptions();
		options.setCapability("deviceName", "iPhone 16");
		options.setCapability("app", "/Users/dineshwaren/Library/Developer/Xcode/DerivedData/UIKitCatalog-gzskrszzogmoxganuarrwlzbwtfz/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");
		options.setCapability("automationName", "XCUITest");
		options.setCapability("platformVersion", "18.1");
		
		IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723/"), options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(AppiumBy.accessibilityId("Text Fields")).click();
		
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[`value == \"Placeholder text\"`][1]")).sendKeys("Application");
		
		
	}

}
