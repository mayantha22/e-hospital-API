package com.eHospital.services.Implementation;

import com.eHospital.entitie.User;
import com.eHospital.repository.UserRepo;
import lombok.Getter;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Getter
@Service
public class UserService implements UserDetailsService {

    private final UserRepo userRepo;


    //ypu can add @Requiredargs to make this constructor coz this is a final variable.
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user = userRepo.findByUsername(username);
       if(user != null){
           return user;
       }else{
           throw new UsernameNotFoundException("username not found!");
       }

    }


}
