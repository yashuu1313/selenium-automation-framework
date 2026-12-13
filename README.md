\# Selenium Test Automation Framework



UI test automation framework built with Java, Selenium WebDriver, TestNG and Maven, using the Page Object Model.



\## What it covers

Practice websites used: https://www.saucedemo.com and https://the-internet.herokuapp.com



\- Login, cart and product sorting

\- JavaScript alerts, iframes and multiple windows

\- File upload and download

\- Scrolling



26 automated tests, all passing in the last full run (13-12-2026).



\## Features

\- Page Object Model: one page class per web page, with BasePage and BaseTest classes for shared code

\- Explicit waits and dynamic XPath locators

\- Data-driven tests with TestNG DataProvider

\- Smoke and regression test groups

\- Retry for flaky tests (RetryAnalyzer)

\- Log4j2 logging

\- Screenshot on test failure (TestNG listener)

\- Test data and URLs kept in config.properties



\## Project structure

\- src/test/java/base: BaseTest (browser setup and teardown)

\- src/test/java/pages: BasePage and page classes

\- src/test/java/ui: test classes

\- src/test/java/listeners: TestListener (screenshots on failure)

\- src/test/java/utils: ConfigReader, ScreenshotUtil, RetryAnalyzer

\- src/test/resources: config.properties, log4j2.xml, sample.txt (file used by the upload test)

\- testng-all.xml: runs all tests



\## How to run

1\. Install Java 17, Chrome and Eclipse with the Maven and TestNG plugins

2\. Import the project as a Maven project

3\. Right-click testng-all.xml and choose Run As > TestNG Suite



\## What I plan to add next

Parallel execution, headless and cross-browser runs, reporting (Allure), CI with GitHub Actions, and API tests with REST Assured.

