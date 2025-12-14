package com.cs1.Module1;

import Classes.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
		"com.cs1",
		"Classes",
		"Interfaces"
})
public class Module1Application implements CommandLineRunner {

	private final CakeBaker cakeBaker;
	public Module1Application(CakeBaker cakeBaker)
	{
		this.cakeBaker = cakeBaker;
	}
	public static void main(String[] args) {
		SpringApplication.run(Module1Application.class, args);
	}
	@Override
	public void run(String ... args) throws Exception
	{
		this.cakeBaker.bakeCake();
	}
}
