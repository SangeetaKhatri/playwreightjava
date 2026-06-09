package com.play;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {
	
	@Test
	public void verifyTitle() {
		page.navigate("https://google.com/ncr");
		//Optional: Handle cookie popup
		if  (page.isVisible("button:has-text('Accept all')")) {
			 page.click("button:has-text('Accept all')");			
		}
		System.out.println("Page Title:" +page.title());    		
	}
	
//    public static void main(String[] args)  {
//    
//        try (Playwright playwright = Playwright.create()) { //Creates a Playwright instance.Automatically manages cleanup,because it's inside the parentheses of a try statement, Java will automatically call:
//            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(50));
//            Page page = browser.newPage();
//            page.navigate("https://www.google.com");
//            System.out.println(page.title());           
//            
//            System.out.println("Playwreight TEST.......................");
//        }
//    }
}

