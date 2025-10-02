package com.example.demo;

import com.example.demo.learn.threadLocal.AccountWeb;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		AccountWeb.main(args);	// to learn threadlocal
	}

}
