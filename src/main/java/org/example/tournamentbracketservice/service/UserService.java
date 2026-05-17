package org.example.tournamentbracketservice.service;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.entity.User;
import org.example.tournamentbracketservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void save(User user) {
        userRepository.save(user);
    }
}
