package com.car_rental_system.module;

public class Customer {


	private String customerId;
	private String name;
	public Customer(String customerId, String name) {
		super();
		this.customerId = customerId;
		this.name = name;
	}



	public String getCustomerId() {
		return customerId;
	}

	public String getName() {
		return name;
	}
	
	

}
