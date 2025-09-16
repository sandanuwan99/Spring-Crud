package com.example.crudapp.service.impl;

import com.example.crudapp.dto.UserDto;
import com.example.crudapp.entity.UserEntity;
import com.example.crudapp.repo.UserRepo;
import com.example.crudapp.service.UserService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Transactional
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDto userDto) {
        try {
            userRepo.save(modelMapper.map(userDto, UserEntity.class));
            return userDto;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public UserDto updateUser(UserDto userDto) {
        try{
            userRepo.save(modelMapper.map(userDto, UserEntity.class));
            return userDto;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserDto getById(Integer id) {
        try {
            Optional<UserEntity> user = userRepo.findById(id);
            if (user.isPresent()) {
                UserEntity userEntity = user.get();

                return modelMapper.map(userEntity, UserDto.class);
            }else{
                return null;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserDto> getAll() {
        try {
            List<UserEntity> users = userRepo.findAll();
            List<UserDto> userDtos = new ArrayList<>();
            for (UserEntity userEntity : users) {
                userDtos.add(modelMapper.map(userEntity, UserDto.class));
            }
            return userDtos;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteUser(Integer id) {
        try {
            userRepo.deleteById(id);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
