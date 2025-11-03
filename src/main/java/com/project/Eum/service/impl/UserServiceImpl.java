package com.project.Eum.service.impl;

import com.project.Eum.domain.User;
import com.project.Eum.dto.DefaultDto;
import com.project.Eum.dto.UserDto;
import com.project.Eum.repository.UserRepository;
import com.project.Eum.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    final UserRepository userRepository;

    @Override
    public DefaultDto.CreateResDto login(UserDto.LoginReqDto param) {

        User user = userRepository.findByUsernameAndPassword(param.getUsername(), param.getPassword());
        if(user == null){
            throw new RuntimeException("no matched data");
        }

        return DefaultDto.CreateResDto.builder().id(user.getId()).build();

    }



    @Override
    public DefaultDto.CreateResDto create(UserDto.CreateReqDto param) {
        return userRepository.save(param.toEntity()).toCreateResDto();
    }

    @Override
    public void update(UserDto.UpdateReqDto param) {
        User user = userRepository.findById(param.getId()).orElseThrow(() -> new RuntimeException("no data"));
        user.update(param);
        userRepository.save(user);
    }

    @Override
    public void delete(UserDto.UpdateReqDto param) {
        update(UserDto.UpdateReqDto.builder().id(param.getId()).deleted(true).build());
    }

    public UserDto.DetailResDto get(DefaultDto.DetailReqDto param) {
        User user = userRepository.findById(param.getId()).orElseThrow(() -> new RuntimeException("no data"));
        return UserDto.DetailResDto.builder()
                .id(user.getId())
                .deleted(user.getDeleted())
                .username(user.getUsername())
                .name(user.getName())
                .phone(user.getPhone())
                .gender(user.getGender())
                .build();
    }

    @Override
    public UserDto.DetailResDto detail(DefaultDto.DetailReqDto param) {
        return get(param);
    }

    @Override
    public List<UserDto.DetailResDto> list(UserDto.ListReqDto param) {
        List<UserDto.DetailResDto> list = new ArrayList<>();
        List<User> users = userRepository.findAll();
        for (User user : users) {
            if(param.getDeleted() != null){
                if(user.getDeleted() == param.getDeleted()){
                    list.add(get(DefaultDto.DetailReqDto.builder().id(user.getId()).build()));
                }
            }
        }
        return list;
    }
}
