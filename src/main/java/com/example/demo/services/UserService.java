package com.example.demo.services;

import com.example.demo.dto.UserDto;
import com.example.demo.entities.UserEntity;
import com.example.demo.exceptions.CustomException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repositories.UserRepository;
import com.example.demo.utils.Util;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Log
@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public UserDto create(UserDto dto) {
		if (userRepository.existsByCelUsu(Integer.parseInt(dto.getCelUsu()))) {
			throw new CustomException("El número de celular ya está registrado");
		}
		if (userRepository.existsByUsuUsu(dto.getUsuUsu())){
			throw new CustomException("El nombre de usuario ya se encuentra registrado");
		}
		UserEntity entity = UserMapper.mapperToEntity(dto);
		entity.setPassUsu(passwordEncoder.encode(dto.getPassUsu())); //se codifica aqui porque el mapper no tiene @service y al parecer es necesario, sino da error
		entity = userRepository.save(entity);
		dto = UserMapper.mapperToDto(entity);
		return dto;
	}

	public List<UserDto> list() {
		List<UserDto> list = new ArrayList<>();
		List<UserEntity> listEntities = userRepository.findAll();
		list = UserMapper.mapperToListDto(listEntities);
		return list;
	}

	public UserDto update(UserDto dto) {
		UserEntity entity = userRepository.findById(Long.parseLong(dto.getIdUsu())).orElseThrow(() -> new CustomException("El usuario no existe"));
		entity.setNomUsu(dto.getNomUsu());
		entity.setPatUsu(dto.getPatUsu());
		entity.setMatUsu(dto.getMatUsu());
		entity.setCelUsu(Integer.parseInt(dto.getCelUsu()));
		entity.setFecNacUsu(Util.stringToDate(dto.getFecNacUsu()));
		entity.setUsuUsu(dto.getUsuUsu());
		if (dto.getPassUsu() != null) {
			entity.setPassUsu(passwordEncoder.encode(dto.getPassUsu()));
		}
		userRepository.save(entity);
		dto = UserMapper.mapperToDto(entity);
		return dto;
	}

	public void delete(UserDto dto) {
		userRepository.findById(Long.parseLong(dto.getIdUsu())).orElseThrow(() -> new CustomException("El usuario no existe"));
		userRepository.deleteById(Long.parseLong(dto.getIdUsu()));
	}
}
