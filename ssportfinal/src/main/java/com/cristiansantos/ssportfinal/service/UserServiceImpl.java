package com.cristiansantos.ssportfinal.service;

import com.cristiansantos.ssportfinal.model.User;
import com.cristiansantos.ssportfinal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User saveUser(User user) {
        // Validación 1: Email no puede ser duplicado
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            // El correo ya existe, no se guarda el usuario.
            return null;
        }
        // Validación 2: Formato del email (opcional, si lo tienes en Validaciones.java)
        // if (!Validaciones.esEmailValido(user)) {
        //     return null;
        // }
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Integer id, User user) {
        User existinUser = userRepository.findById(id).orElse(null);
        if (existinUser != null) {
            // Validación para actualización: verificar si el email ya existe y no pertenece al mismo usuario
            if (userRepository.findByEmail(user.getEmail()).isPresent() && !existinUser.getId().equals(id)) {
                return null;
            }
            existinUser.setFirstname(user.getFirstname());
            existinUser.setLastname(user.getLastname());
            existinUser.setEmail(user.getEmail());
            return userRepository.save(existinUser);
        }
        return null;
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }
}
