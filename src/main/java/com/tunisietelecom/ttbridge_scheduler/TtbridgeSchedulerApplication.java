package com.tunisietelecom.ttbridge_scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class TtbridgeSchedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TtbridgeSchedulerApplication.class, args);
	}

}
