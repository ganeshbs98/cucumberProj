package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/Features/login.feature",
        dryRun=false,
        glue= {"Steps","hooks"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome=true,
        plugin={"pretty","html:reports/cucumber-reports.html","json:reports/cucumber-reports/cucumber.json"},
        tags="@smoke or @reg or (@smoke and @re) or @sanity"
)
public class Runner extends AbstractTestNGCucumberTests {

}
