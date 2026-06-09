package com.play;
import com.microsoft.playwright.*;

public class PlaywrightExample {
    public static void main(String[] args) throws InterruptedException {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(50));
            Page page = browser.newPage();
            page.navigate("https://www.google.com");
            System.out.println(page.title());           
            Thread.sleep(5000);
            System.out.println("Playwreight TEST.......................");
        }
    }
}

