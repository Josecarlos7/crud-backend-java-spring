package com.example.demo.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
public class UserDto implements Serializable {
  private String idUsu;
  private String nomUsu;
  private String patUsu;
  private String matUsu;
  private String celUsu;
  private String fecNacUsu;
  private String usuUsu;
  private String passUsu;


  public String getIdUsu() {
    return idUsu;
  }

  public void setIdUsu(String idUsu) {
    this.idUsu = idUsu;
  }

  public String getNomUsu() {
    return nomUsu;
  }

  public void setNomUsu(String nomUsu) {
    this.nomUsu = nomUsu;
  }

  public String getPatUsu() {
    return patUsu;
  }

  public void setPatUsu(String patUsu) {
    this.patUsu = patUsu;
  }

  public String getMatUsu() {
    return matUsu;
  }

  public void setMatUsu(String matUsu) {
    this.matUsu = matUsu;
  }

  public String getCelUsu() {
    return celUsu;
  }

  public void setCelUsu(String celUsu) {
    this.celUsu = celUsu;
  }

  public String getFecNacUsu() {return fecNacUsu;}

  public void setFecNacUsu(String fecNacUsu) {this.fecNacUsu = fecNacUsu;}

  public String getUsuUsu() {return usuUsu;}

  public void setUsuUsu(String usuUsu) {this.usuUsu = usuUsu;}

  public String getPassUsu() {return passUsu;}

  public void setPassUsu(String passUsu) {this.passUsu = passUsu;}
}
