package com.smartbusiness.dashboard.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.smartbusiness.dashboard.model.FinancialTransaction;



public interface FinancialTransactionRepository 
extends JpaRepository<FinancialTransaction,Long>{


}