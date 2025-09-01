package com.example.demo.mapper;

import com.example.demo.dto.UserDto;
import com.example.demo.entities.UserEntity;
import com.example.demo.utils.Util;

import java.util.ArrayList;
import java.util.List;

public final class UserMapper {

  public static UserEntity mapperToEntity(UserDto dto) {
    UserEntity entity = new UserEntity();
    entity.setCelUsu(Integer.parseInt(dto.getCelUsu()));
    entity.setIdUsu(Long.getLong(dto.getIdUsu()));
    entity.setMatUsu(dto.getMatUsu());
    entity.setPatUsu(dto.getPatUsu());
    entity.setNomUsu(dto.getNomUsu());
    entity.setFecNacUsu(Util.stringToDate(dto.getFecNacUsu()));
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
