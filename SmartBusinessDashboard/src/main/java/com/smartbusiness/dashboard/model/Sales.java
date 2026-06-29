package com.smartbusiness.dashboard.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;


@Entity
@Table(name="sales")
@Data
public class Sales {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="sale_id")
private Long saleId;


@Column(name="product_id")
private Long productId;


@Column(name="quantity")
private int quantity;


@Column(name="sale_amount")
private double saleAmount;


@Column(name="sale_date")
private LocalDate saleDate;

@ManyToOne
@JoinColumn(name="customer_id")
private Customer customer;

public Long getSaleId() {
	return saleId;
}


public void setSaleId(Long saleId) {
	this.saleId = saleId;
}


public Long getProductId() {
	return productId;
}


public void setProductId(Long productId) {
	this.productId = productId;
}


public int getQuantity() {
	return quantity;
}


public void setQuantity(int quantity) {
	this.quantity = quantity;
}


public double getSaleAmount() {
	return saleAmount;
}


public void setSaleAmount(double saleAmount) {
	this.saleAmount = saleAmount;
}


public LocalDate getSaleDate() {
	return saleDate;
}


public void setSaleDate(LocalDate saleDate) {
	this.saleDate = saleDate;
}


public Customer getCustomer() {
	return customer;
}


public void setCustomer(Customer customer) {
	this.customer = customer;
}

}