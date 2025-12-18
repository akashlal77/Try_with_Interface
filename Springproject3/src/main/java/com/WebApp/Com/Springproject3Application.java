package com.WebApp.Com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Springproject3Application {

	public static void main(String[] args) {
	ApplicationContext ac	=SpringApplication.run(Springproject3Application.class, args);
        Department e= ac.getBean(Department.class);
        e.work();
        System.out.println(e);
	}

}
