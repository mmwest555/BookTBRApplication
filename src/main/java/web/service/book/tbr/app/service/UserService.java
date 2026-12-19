package web.service.book.tbr.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import web.service.book.tbr.app.dto.UserResponse;
import web.service.book.tbr.app.jpa.UserRepository;
import web.service.book.tbr.app.model.User;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> retrieveAllUsers() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    public Optional<User> retrieveUser(Integer id) {
        return userRepository.findById(id);
    }
}
