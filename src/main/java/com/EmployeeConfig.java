package com;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
@Configuration
public class EmployeeConfig {
	@Bean
	@Primary
	public Scanner scannerBean() {
		return new Scanner(System.in);
	}
	@Bean
	public Scanner scannerBean2() {
		return new Scanner(System.in);
	}
}
