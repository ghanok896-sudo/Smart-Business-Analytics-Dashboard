/*
 * package com.smartbusiness.dashboard.repository;
 * 
 * 
 * import org.springframework.data.jpa.repository.*; import
 * org.springframework.stereotype.Repository;
 * 
 * 
 * import com.smartbusiness.dashboard.model.Customer;
 * 
 * 
 * import java.time.LocalDate; import java.util.List;
 * 
 * 
 * 
 * @Repository public interface CustomerRepository extends
 * JpaRepository<Customer,Long>{
 * 
 * 
 * 
 * // New Customers
 * 
 * @Query(""" select count(c) from Customer c where c.registrationDate >= :date
 * """) long newCustomers(LocalDate date);
 * 
 * 
 * 
 * 
 * // Customer Growth
 * 
 * @Query(""" select c.registrationDate,count(c) from Customer c group by
 * c.registrationDate order by c.registrationDate """) List<Object[]> growth();
 * 
 * 
 * 
 * }
 */


package com.smartbusiness.dashboard.repository;


import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


import com.smartbusiness.dashboard.model.Customer;

import java.time.LocalDate;
import java.util.List;



@Repository
public interface CustomerRepository 
extends JpaRepository<Customer,Long>{



// New Customers

@Query("""
select count(c)
from Customer c
where c.registrationDate >= :date
""")
long newCustomers(LocalDate date);




// Customer Growth

@Query("""
select c.registrationDate,count(c)
from Customer c
group by c.registrationDate
order by c.registrationDate
""")
List<Object[]> growth();




// Top Customers

List<Customer> findTop5ByOrderByPurchaseValueDesc();



}