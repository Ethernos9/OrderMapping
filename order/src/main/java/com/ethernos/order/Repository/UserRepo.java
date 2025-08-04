package com.ethernos.order.Repository;

import com.ethernos.order.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {


}
