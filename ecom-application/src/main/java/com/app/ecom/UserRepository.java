package com.app.ecom;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//public interface UserRepository extends CrudRepository<User, Long> {
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
}
