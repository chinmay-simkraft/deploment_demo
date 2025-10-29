package com.example.deploment_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.deploment_demo.model.UserProfile;
import com.example.deploment_demo.model.UserResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class HomeController {

  private final UserProfile userProfile;

  @GetMapping("/user")
  public UserResponse getUserProfile() {
    UserResponse profile = new UserResponse();
    profile.setName(userProfile.getName() + " is my name");
    profile.setAge(userProfile.getAge());
    profile.setGender(userProfile.getGender());
    return profile;
  }

}
