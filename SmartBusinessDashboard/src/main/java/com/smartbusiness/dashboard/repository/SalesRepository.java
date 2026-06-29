package com.smartbusiness.dashboard.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.smartbusiness.dashboard.model.Sales;

import java.time.LocalDate;
import java.util.List;



public interface SalesRepository 
extends JpaRepository<Sales,Long>{



@Query("""
select sum(s.saleAmount)
from Sales s
where s.saleDate=:date
""")
Double dailySales(
@Param("date") LocalDate date);



@Query("""
select sum(s.saleAmount)
from Sales s
where MONTH(s.saleDate)=:month
""")
Double monthlyRevenue(
@Param("month") int month);




@Query("""
select sum(s.saleAmount)
from Sales s
where MONTH(s.saleDate)
between :start and :end
""")
Double quarterlyRevenue(
@Param("start") int start,
@Param("end") int end);




@Query("""
select s.saleDate,
sum(s.saleAmount)
from Sales s
group by s.saleDate
order by s.saleDate
""")
List<Object[]> salesTrend();



@Query("""
select s.productId,
sum(s.quantity)
from Sales s
group by s.productId
order by sum(s.quantity) desc
""")
List<Object[]> topProducts();


}