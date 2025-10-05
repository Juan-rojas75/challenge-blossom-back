package com.blossom.challenge.infrastructure.persistence;

import com.blossom.challenge.domain.model.User;
import com.blossom.challenge.domain.repository.UserRepository;
import com.blossom.challenge.infrastructure.persistence.entity.UserEntity;
import com.blossom.challenge.infrastructure.persistence.jpa.UserRepositoryJpa;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepository {

    private final UserRepositoryJpa jpa;

    public UserRepositoryAdapter(UserRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public User save(User user) {
        UserEntity e = toEntity(user);
        return toDomain(jpa.save(e));
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpa.findByUsername(username).map(this::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    private UserEntity toEntity(User u) {
        UserEntity e = new UserEntity();
        e.setId(u.getId());
        e.setUsername(u.getUsername());
        e.setPassword(u.getPassword());
        e.setRole(u.getRole());
        return e;
    }

    private User toDomain(UserEntity e) {
        return new User(e.getId(), e.getUsername(), e.getPassword(), e.getRole());
    }
}
