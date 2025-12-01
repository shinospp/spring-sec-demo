package com.spp.spring_sec_demo.service;

import com.spp.spring_sec_demo.model.UserPrincipal;
import com.spp.spring_sec_demo.model.Users;
import com.spp.spring_sec_demo.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user = usersRepository.findByUsername(username);


            if (user == null) {
                System.out.println("USER 404: "+username);
                throw new UsernameNotFoundException("USER 404");
            }


        return new UserPrincipal(user);
    }
}
