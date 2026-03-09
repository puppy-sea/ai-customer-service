package com.aics.backend.service.impl;

import com.aics.backend.dto.AuthLoginResponse;
import com.aics.backend.entity.SysUser;
import com.aics.backend.exception.BizException;
import com.aics.backend.mapper.SysUserMapper;
import com.aics.backend.service.UserService;
import com.aics.backend.util.JwtUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final SysUserMapper sysUserMapper;

    @Override
    public AuthLoginResponse login(String username, String password) {
        SysUser user = sysUserMapper.selectOne(
                Wrappers.<SysUser>lambdaQuery().eq(SysUser::getUsername, username)
        );

        if (user == null || !user.getPassword().equals(password)) {
            throw new BizException(401, "用户名或密码错误");
        }

        String token = JwtUtils.generateToken(user.getId(), user.getUsername());
        return new AuthLoginResponse(user.getId(), user.getUsername(), user.getNickname(), token);
    }
}
