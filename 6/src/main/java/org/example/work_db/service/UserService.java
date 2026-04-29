package org.example.work_db.service;

import jakarta.annotation.PostConstruct;
import org.example.work_db.model.User;
import org.example.work_db.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void createUser() {
        createUser(new User(null, "admin","admin@mail.ru"));
        createUser(new User(null, "test","test@mail.ru"));
        createUser(new User(null, "test1","test1@mail.ru"));
        createUser(new User(null, "test3","test3@mail.ru"));

    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User updateUser(Long id, String login, String mail) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь с ID " + id + " не найден"));
        user.setLogin(login);
        user.setMail(mail);
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByMail(email);
    }

    public boolean existsByName(String login) {
        return userRepository.existsByLogin(login);
    }

    public List<User> findAllByName(String login) {
        return userRepository.findAllByLogin(login);
    }
}
