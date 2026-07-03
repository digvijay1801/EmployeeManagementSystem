package com.service;

import com.dto.UserDTO;
import com.entity.Employee;
import com.entity.User;
import com.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository urepo;

    public String register(User u) {
        User existinguser = urepo.findByUsername(u.getUsername());

        if (existinguser == null) {
            User existingemp = urepo.findByEmpid(u.getEmpid());

            if (existingemp == null) {
                urepo.save(u);
                return "Registration successful";
            } else {
                return "You are already registered..Go for login";
            }
        } else {
            return "Username already exists";
        }
    }



    public User login(UserDTO userdto)
    {
        User existinguser=urepo.findByUsername(userdto.getUsername());
        if(existinguser==null)
            return null;
        else{
            if(existinguser.getPassword().equals(userdto.getPassword()))
            {
                return existinguser;
            }
            else
            {
                return null;
            }
        }
    }


//    public String deleteUser(int userid) {
//        if (urepo.existsById(userid)) {
//            urepo.deleteById(userid);
//            return "User deleted successfully";
//        } else {
//            return "User not found";
//        }
//    }
}
