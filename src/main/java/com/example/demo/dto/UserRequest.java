package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserRequest implements Serializable {

  private String idUsu;
  private String nomUsu;
  private String patUsu;
  private String matUsu;
  private String celUsu;
  private String fecNacUsu;
  private String usuUsu;
  private String passUsu;
}
