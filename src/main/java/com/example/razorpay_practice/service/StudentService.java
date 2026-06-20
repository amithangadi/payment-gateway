package com.example.razorpay_practice.service;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.razorpay_practice.entity.StudentOrder;
import com.example.razorpay_practice.repository.StudentOrderRepo;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class StudentService {

	@Autowired
	private StudentOrderRepo orderRepo;
	
	//to communicate with the razorpay below is the logics
	@Value("${razorpay.key.id}")
	private String razorPayKey;
	
	@Value("${razorpay.secret.key}")
	private String razorPaySecret;
	
	private RazorpayClient client;
	
	public StudentOrder createOrder(StudentOrder stuOrder) throws Exception {
	
		JSONObject orderReq = new JSONObject();
		
		orderReq.put("amount", stuOrder.getAmount() * 100); //amount in paisa
		orderReq.put("currency", "INR");
		orderReq.put("receipt", stuOrder.getEmail());
		
		//in order to create order we need to initialize the client
		
		this.client = new RazorpayClient(razorPayKey, razorPaySecret);
		
		// create order in the razorpay
		
	     Order razorPayOrder = client.orders.create(orderReq);
	     
	     System.out.println(razorPayOrder);
	     
	     stuOrder.setRazorpayOrderId(razorPayOrder.get("id"));
	     stuOrder.setOrderStatus(razorPayOrder.get("status"));
	     
	     orderRepo.save(stuOrder);
	     
	     return stuOrder;
	     
	}
	
	public StudentOrder updateOrder(Map<String, String> responsePayLoad) {
		
		String razorPayOrderId = responsePayLoad.get("razorpay_order_id");
		
		StudentOrder order = orderRepo.findByRazorpayOrderId(razorPayOrderId);
		
		order.setOrderStatus("PAYMENT COMPLETED");
		
		StudentOrder updatedOrder = orderRepo.save(order);
		
		return updatedOrder;
	}
}
