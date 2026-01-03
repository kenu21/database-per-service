package com.keniu;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class UserClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public UserDto getUser(Long userId) {
        return restTemplate.getForObject(
                "http://localhost:8080/users/" + userId,
                UserDto.class
        );
    }
}
