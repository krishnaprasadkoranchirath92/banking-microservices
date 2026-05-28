package com.kp.accounts.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kp.accounts.entities.Customer;

@Repository
public interface AccountRepository extends JpaRepository<Customer, Long>{

}
