package com.smartbusiness.dashboard.dto;


import lombok.Data;


import java.time.LocalDate;



@Data

public class SalesTrendResponse {


private LocalDate date;
private Double amount;

public SalesTrendResponse(
LocalDate date,
Double amount)
{

this.date=date;

this.amount=amount;

}

public LocalDate getDate() {
	return date;
}

public void setDate(LocalDate date) {
	this.date = date;
}

public Double getAmount() {
	return amount;
}

public void setAmount(Double amount) {
	this.amount = amount;
}




}