package com.example.demo.mapper;

import com.example.demo.dto.UserDto;
import com.example.demo.entities.UserEntity;
import com.example.demo.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

public final class UserMapper {

	@Autowired
	private PasswordEncoder passwordEncoder;

	public static UserEntity mapperToEntity(UserDto dto) {
		UserEntity entity = new UserEntity();
		entity.setCelUsu(Integer.parseInt(dto.getCelUsu()));
		entity.setIdUsu(Long.getLong(dto.getIdUsu()));
		entity.setMatUsu(dto.getMatUsu());
		entity.setPatUsu(dto.getPatUsu());
		entity.setNomUsu(dto.getNomUsu());
		entity.setFecNacUsu(Util.stringToDate(dto.getFecNacUsu()));
		entity.setUsuUsu(dto.getUsuUsu());
		//entity.setPassUsu(passwordEncoder.encode(dto.getPassUsu()));
		return entity;
	}

	public static UserDto mapperToDto(UserEntity entity) {
		UserDto dto = new UserDto();
		dto.setCelUsu(entity.getCelUsu().toString());
		dto.setIdUsu(entity.getIdUsu().toString());
		dto.setMatUsu(entity.getMatUsu());
		dto.setPatUsu(entity.getPatUsu());
		dto.setNomUsu(entity.getNomUsu());
		dto.setFecNacUsu(Util.dateToString(entity.getFecNacUsu()));
		dto.setUsuUsu(entity.getUsuUsu());
		dto.setPassUsu(null);
		return dto;
	}

	public static List<UserDto> mapperToListDto(List<UserEntity> entitys) {
		List<UserDto> dtos = new ArrayList<>();
		for (UserEntity entity : entitys) {
			dtos.add(mapperToDto(entity));
		}
		return dtos;
	}
}
