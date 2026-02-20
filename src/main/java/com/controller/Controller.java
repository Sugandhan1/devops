package com.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/devops")
public class Controller 
{
	@PostMapping(value = "/Hi")
	public String postHi()
	{
		return "Hi";
	}
	
	@PostMapping(value ="/inputstring/{name}")
	public String postString(@PathVariable String name)
	{
		return name;
	}
	
	@PostMapping(value = "/tofindeven/{number}")
	public String toFindEven(@PathVariable Integer number)
	{
		if(number%2==0)
		{
			return "Number "+number+" is even";
		}
		return "Number "+number+" is not even";
	}
}
