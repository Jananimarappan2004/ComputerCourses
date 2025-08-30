package com.educate.ComputerCourses.service;


import com.educate.ComputerCourses.model.UserPrincipal;
import com.educate.ComputerCourses.model.Users;
import com.educate.ComputerCourses.repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserDetailsRepository userDetailsRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      Users user =  userDetailsRepository.findByUsername(username);
      if(user == null){
          throw new UsernameNotFoundException("User not found");
      }
      return new UserPrincipal(user);
    }
}
