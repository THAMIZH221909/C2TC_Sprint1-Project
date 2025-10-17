package com.tnsif.ShoppingMall.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;
    private Long shopOwnerId;

    private double amount;

    private String status; // e.g., "PENDING", "COMPLETED", "CANCELLED"

    private LocalDate orderDate = LocalDate.now();

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getShopOwnerId() {
        return shopOwnerId;
    }

    public void setShopOwnerId(Long shopOwnerId) {
        this.shopOwnerId = shopOwnerId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

	@Override
	public String toString() {
		return "Order [id=" + id + ", customerId=" + customerId + ", shopOwnerId=" + shopOwnerId + ", amount=" + amount
				+ ", status=" + status + ", orderDate=" + orderDate + ", getId()=" + getId() + ", getCustomerId()="
				+ getCustomerId() + ", getShopOwnerId()=" + getShopOwnerId() + ", getAmount()=" + getAmount()
				+ ", getStatus()=" + getStatus() + ", getOrderDate()=" + getOrderDate() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
    
    
}
