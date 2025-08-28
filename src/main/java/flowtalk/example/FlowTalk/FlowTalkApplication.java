package flowtalk.example.FlowTalk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FlowTalkApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlowTalkApplication.class, args);
	}

}
