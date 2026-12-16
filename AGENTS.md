# QA Automation Rules (Java + Selenium + TestNG + POM)
1. Follow the existing Page Object Model (POM) structure—keep locators in Page classes, not inside Test classes.
2. Never use `Thread.sleep()`. Always use explicit waits (`WebDriverWait` / `ExpectedConditions`).
3. Prefer stable locators (`id`, `name`, `data-*`, clean CSS) over brittle absolute XPaths.
4. Write ONLY the exact tests requested, and always include clear TestNG assertions.
5. Never modify or weaken assertions to make a failing test pass.