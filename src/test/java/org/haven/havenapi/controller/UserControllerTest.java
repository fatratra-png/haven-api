package org.haven.havenapi.controller;

import org.haven.havenapi.model.User;
import org.haven.havenapi.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    UserService userService;

    @Test
    void rejectsInvalidUserWith400() throws Exception {
        mvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userName\":\"\",\"age\":12}"))
                .andExpect(status().isBadRequest());
        verify(userService, never()).createUser(any());
    }

    @Test
    void rejectsMissingOrUnknownTokenWith401() throws Exception {
        mvc.perform(get("/api/users/H00001")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/users/H00001").header("Authorization", "Bearer nope"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void onlyLetsUsersReadThemselves() throws Exception {
        when(userService.findIdByToken("t1")).thenReturn(Optional.of("H00001"));
        when(userService.getUser("H00001")).thenReturn(new User("H00001", "a", 20, User.Gender.FEMALE));

        mvc.perform(get("/api/users/H00002").header("Authorization", "Bearer t1"))
                .andExpect(status().isForbidden());
        verify(userService, never()).getUser("H00002");

        mvc.perform(get("/api/users/H00001").header("Authorization", "Bearer t1"))
                .andExpect(status().isOk());
    }
}
