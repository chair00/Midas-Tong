package yu.midas.tong;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class TongApplication {

    public static void main(String[] args) {
        SpringApplication.run(TongApplication.class, args);
    }

}
