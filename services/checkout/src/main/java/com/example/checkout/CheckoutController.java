package com.example.checkout;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckoutController {
  
  @Autowired
  private UserClientService userClientService;
  
  @GetMapping("/")
  public String home() {
    return "Checkout Service";
  }
  
  @GetMapping("/get_user/{userId}")
  public String getUser(@PathVariable String userId) {
    var user = userClientService.getUser(userId);
    return "User: " + user.getName() + " (" + user.getEmail() + ")";
  }
}