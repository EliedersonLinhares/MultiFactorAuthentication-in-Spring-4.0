package com.esl.mfa;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

  @GetMapping("/")
  public String home(){
      return "Home page";
  }

    @GetMapping("/admin")
    public String admin(){
        return "Admin Page";
    }

    @GetMapping("/ott/sent")
     String ottSent(){
        return "OneTimeToken sent";
    }
}
