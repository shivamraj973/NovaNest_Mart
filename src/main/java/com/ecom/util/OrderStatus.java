package com.ecom.util;

public enum OrderStatus {

	IN_PROGRESS(1,"In Progress"),
	ORDER_RECEIVED(2,"Order Received"),
	PRODUCT_PACKED(3,"Product Packed"),
	PRODUCT_DISPATCHED(4,"Product Dispatched"),
	OUT_FOR_DELIVERY(5,"Product Out For Delivery"),
	ORDER_DELIVERED(6,"Order Delivered"),
	CANCEL(7,"Cancelled"),
	ORDERED_SUCCESSFULLY(8,"Ordered Successfully");
	
	private Integer id;
	
	private String name;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	private OrderStatus(Integer id, String name) {
		this.id = id;
		this.name = name;
	}
}
