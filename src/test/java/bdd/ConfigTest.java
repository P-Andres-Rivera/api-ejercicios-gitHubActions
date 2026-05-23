package bdd;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConfigTest {
    @Test
    void testParallel() {
        String tags = System.getProperty("tags");

        Runner.Builder builder = Runner.path("classpath:bdd");
                //.outputCucumberJson(true)

        if (tags != null && !tags.trim().isEmpty()) {
            builder = builder.tags(tags);
        }

        Results results = builder.parallel(5);
        assertEquals(0, results.getFailCount(), results.getErrorMessages());
    }
}
