package com.twilightchime.blog.service;

import com.twilightchime.blog.convert.request.UserLoginConvert;
import com.twilightchime.blog.convert.request.UserRegisterConvert;
import com.twilightchime.blog.convert.request.UserUpdateConvert;
import com.twilightchime.blog.convert.vo.UserDetailConvert;
import com.twilightchime.blog.convert.vo.UserVoConvert;
import com.twilightchime.blog.dao.UserRepository;
import com.twilightchime.blog.entity.User;
import com.twilightchime.blog.exception.BusinessException;
import com.twilightchime.blog.model.dto.user.request.UserLoginRequest;
import com.twilightchime.blog.model.vo.UserTokenVO;
import com.twilightchime.blog.model.vo.UserVO;
import com.twilightchime.blog.utils.JwtUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private UserDetailConvert userDetailConvert;
    @Mock
    private EmailService emailService;
    @Mock
    private JwtUtils jwtUtils;
    @Mock
    private UserRegisterConvert userRegisterConvert;
    @Mock
    private UserVoConvert userVoConvert;
    @Mock
    private UserLoginConvert userLoginConvert;
    @Mock
    private UserUpdateConvert userUpdateConvert;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void loginUpdatesUserAndReturnsToken() {
        UserLoginRequest request = new UserLoginRequest();
        request.setUsername("alice");
        request.setPassword("secret");
        User user = User.builder().id(7L).username("alice").password("secret").type("0").build();
        UserVO userVO = new UserVO();
        userVO.setId(7L);
        userVO.setUsername("alice");
        userVO.setType("0");
        when(userRepository.findByUsername("alice")).thenReturn(Optional.of(user));
        when(userRepository.save(user)).thenReturn(user);
        when(userVoConvert.toUserVO(user)).thenReturn(userVO);
        when(jwtUtils.generateToken("alice", 7L, java.util.List.of("0"))).thenReturn("signed-token");

        UserTokenVO result = userService.login(request);

        assertSame(userVO, result.getUser());
        assertEquals("signed-token", result.getToken());
        verify(userLoginConvert).mergeToEntity(request, user);
        verify(userRepository).save(user);
    }

    @Test
    void loginRejectsIncorrectPasswordWithoutSaving() {
        UserLoginRequest request = new UserLoginRequest();
        request.setUsername("alice");
        request.setPassword("wrong");
        User user = User.builder().username("alice").password("secret").build();
        when(userRepository.findByUsername("alice")).thenReturn(Optional.of(user));

        BusinessException exception = assertThrows(BusinessException.class, () -> userService.login(request));

        assertEquals("密码错误", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(userLoginConvert, userVoConvert, jwtUtils);
    }

    @Test
    void findOrThrowByUsernameRejectsUnknownUser() {
        when(userRepository.findByUsername("missing")).thenReturn(Optional.empty());

        BusinessException exception = assertThrows(BusinessException.class,
                () -> userService.findOrThrowByUsername("missing"));

        assertEquals("用户名不存在", exception.getMessage());
    }
}
