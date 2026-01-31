package com.springboot.rest;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@SpringBootApplication
@EnableAsync
public class SpringBootRestApplication {

	@Autowired
	private ApplicationContext applicationContext;

	private static final Logger log = LoggerFactory.getLogger(SpringBootRestApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(SpringBootRestApplication.class, args);
		log.info("***************************************");
		log.info("Application Run Successfully..!!!");
		log.info("***************************************");
	}

	@Bean
	public CommandLineRunner schedulingRunner(ThreadPoolTaskExecutor executor) {

		MasterThread masteThread = new MasterThread();

		applicationContext.getAutowireCapableBeanFactory().autowireBean(masteThread);

		return new CommandLineRunner() {
			public void run(String... args) throws Exception {
				executor.setCorePoolSize(8);
				executor.execute(masteThread);
			}
		};
	}

}
