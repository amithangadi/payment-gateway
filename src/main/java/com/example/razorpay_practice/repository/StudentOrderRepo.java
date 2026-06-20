package com.example.razorpay_practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.razorpay_practice.entity.StudentOrder;

public interface StudentOrderRepo extends JpaRepository<StudentOrder, Integer>{

	public StudentOrder findByRazorpayOrderId(String orderId);
}
