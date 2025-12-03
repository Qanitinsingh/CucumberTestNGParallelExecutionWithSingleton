package parallel.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/Features/ParallelExecution.feature",
        glue = {"page.steps"},
        plugin = {"com.aventstack.chaintest.plugins.ChainTestCucumberListener:"}
)
public class ParallelExecution extends AbstractTestNGCucumberTests {

    // enable scenario-level parallelism
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
