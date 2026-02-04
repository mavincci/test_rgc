package com.example.checkout;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckoutController {
  @GetMapping("/")
  public String home() {
    return "Checkout Service";
  }
}