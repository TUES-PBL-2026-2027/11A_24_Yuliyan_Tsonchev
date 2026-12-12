package bg.tues.goldenspot;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class GoldenSpotApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Test
    void applicationStarts() {
        assertThat(context).isNotNull();
        assertThat(context.getBean(GoldenSpotApplication.class)).isNotNull();
    }
}
