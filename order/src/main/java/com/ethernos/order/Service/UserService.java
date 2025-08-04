package com.ethernos.order.Service;

import com.ethernos.order.Entity.User;
import com.ethernos.order.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
  private  final UserRepo userRepo;


  public Optional<User> getById(Long id){
      return userRepo.findById(id);
  }


  public List<User> getAllUsers(){
      return userRepo.findAll();

  }



  public User saveuser(User user){
      return userRepo.save(user);
  }

}
