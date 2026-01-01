package  com.ecommerce.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.user_service.models.Response;
import com.ecommerce.user_service.models.User;
import com.ecommerce.user_service.services.UserService;

@RestController
@RequestMapping("/users/admin")
public class AdminController {
    


    @Autowired
    private UserService userService;



    @PostMapping("/add-user")
    public ResponseEntity<Response> addUser(@RequestBody User user){
        return null;
        
    }




}
