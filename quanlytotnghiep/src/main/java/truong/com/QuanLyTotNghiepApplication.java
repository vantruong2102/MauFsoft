package truong.com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class QuanLyTotNghiepApplication extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {

		return application.sources(QuanLyTotNghiepApplication.class);
	}

	public static void main(String[] args) {

		SpringApplication.run(QuanLyTotNghiepApplication.class, args);
	}
}