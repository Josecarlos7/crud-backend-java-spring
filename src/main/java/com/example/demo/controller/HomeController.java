package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HomeController {
  @Autowired
  UserService userService;

  @GetMapping("/saludo")
  public String saludo() {
    return "Hola desde Spring!";
  }

  @PostMapping("/create")
  public UserDto create(@RequestBody UserDto dto) {
    dto = userService.create(dto);
    return dto;
  }

  @PostMapping("/list")
  public List<UserDto> list() {
    List<UserDto> dtos = userService.list();
    return dtos;
  }

  @PostMapping("/update")
  public UserDto update(@RequestBody UserDto dto) {
    dto = userService.update(dto);
    return dto;
  }

  @PostMapping("/delete")
  public void delete(@RequestBody UserDto dto) {
    userService.delete(dto);
  }
}
