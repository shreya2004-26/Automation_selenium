package Hooks;

import BaseClass.LibraryClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class BrowserHandlerHook {
    
    LibraryClass lib;
    
    @Before
    public void startBrowser() {
        lib = new LibraryClass();
        lib.launchBrowser();
    }
    
    @After
    public void closeBrowser() {
        lib.closeBrowser();
    }
}
