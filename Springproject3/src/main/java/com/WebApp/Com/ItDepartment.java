package com.WebApp.Com;

import org.springframework.stereotype.Component;

@Component
public class ItDepartment implements Department{

	@Override
	public void work() {
		System.out.println("Employee should work under incurence project");
		
	}

}
