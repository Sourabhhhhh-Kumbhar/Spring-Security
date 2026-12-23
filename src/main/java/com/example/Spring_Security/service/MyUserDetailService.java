package com.example.Spring_Security.service;

import com.example.Spring_Security.dao.UserRepo;
import com.example.Spring_Security.model.User;
import com.example.Spring_Security.model.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UserDetailsRepositoryReactiveAuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class MyUserDetailService implements UserDetailsService
{
    @Autowired
    private UserRepo repo;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
        User user = repo.findByUsername(username);
        if (user == null)
        {
            System.out.println(username + " not found");
            throw new UsernameNotFoundException(username);
        }
        return new UserPrinciple(user);
    }

}
