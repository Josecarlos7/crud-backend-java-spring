package com.example.demo.entities;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "OPE_USERS")
@Data
public class UserEntity implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_USU", nullable = false)
	private Long idUsu;
	@Basic
	@Column(name = "NOM_USU", length = 200)
	private String nomUsu;
	@Basic
	@Column(name = "MAT_USU", length = 200)
	private String matUsu;
	@Basic
	@Column(name = "PAT_USU", length = 200)
	private String patUsu;
	@Basic
	@Column(name = "CEL_USU")
	private Integer celUsu;
	@Basic
	@Column(name = "FEC_NAC_USU")
	private Date fecNacUsu;
	@Basic
	@Column(name = "USU_USU", length = 50)
	private String usuUsu;
	@Basic
	@Column(name = "PASS_USU", length = 250)
	private String passUsu;


	public String getNomUsu() {
		return nomUsu;
	}

	public void setNomUsu(String nomUsu) {
		this.nomUsu = nomUsu;
	}

	public String getMatUsu() {
		return matUsu;
	}

	public void setMatUsu(String matUsu) {
		this.matUsu = matUsu;
	}

	public Integer getCelUsu() {
		return celUsu;
	}

	public void setCelUsu(Integer celUsu) {
		this.celUsu = celUsu;
	}

	public String getPatUsu() {
		return patUsu;
	}

	public void setPatUsu(String patUsu) {
		this.patUsu = patUsu;
	}

	public Long getIdUsu() {
		return idUsu;
	}

	public void setIdUsu(Long idUsu) {
		this.idUsu = idUsu;
	}

	public Date getFecNacUsu() {
		return fecNacUsu;
	}

	public void setFecNacUsu(Date fecNacUsu) {
		this.fecNacUsu = fecNacUsu;
	}

	public String getUsuUsu() {
		return usuUsu;
	}

	public void setUsuUsu(String usuUsu) {
		this.usuUsu = usuUsu;
	}

	public String getPassUsu() {
		return passUsu;
	}

	public void setPassUsu(String passUsu) {
		this.passUsu = passUsu;
	}
}
