package com.example.razorpay_practice.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.razorpay_practice.entity.StudentOrder;
import com.example.razorpay_practice.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	private StudentService service;
	
	//method to ui
	@GetMapping("/")
	public String init()
	{
		return "index";
	}
	
	@PostMapping(value ="/create-order", produces="application/json")
	@ResponseBody
	public ResponseEntity<StudentOrder> createOrder(@RequestBody StudentOrder studentOrder) throws Exception
	{
		StudentOrder createOrder = service.createOrder(studentOrder);
		return new ResponseEntity<>(createOrder, HttpStatus.CREATED);
	}
	
	
	@PostMapping("/handle-payment")
	public String handlePaymentCallback(@RequestParam Map<String, String> respPayload) {
		
		System.out.println(respPayload);
		service.updateOrder(respPayload);
		
		return "success";
	}
}
