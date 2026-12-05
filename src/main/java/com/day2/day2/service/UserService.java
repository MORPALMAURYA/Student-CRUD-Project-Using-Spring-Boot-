package com.day2.day2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserService {

    private final RestClient restClient;

    public UserService(RestClient restClient) {
        this.restClient = restClient;
    }

    public Object getUsers() {

        return restClient.get()
                .uri("https://dummyjson.com/users")
                .retrieve()
                .body(Object.class);
    }
}
