package web.service.book.tbr.app.controller;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import web.service.book.tbr.app.dto.UserResponse;
import web.service.book.tbr.app.exception.UserNotFoundException;
import web.service.book.tbr.app.model.User;
import web.service.book.tbr.app.service.UserService;

import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(path = "/api/v1/users")
    public List<UserResponse> retrieveAllUsers() {
        return userService.retrieveAllUsers();
    }

    @GetMapping(path = "/api/v1/users/{id}")
    public EntityModel<UserResponse> retrieveUser(@PathVariable Integer id) {
        Optional<User> user =  userService.retrieveUser(id);

        if(user.isEmpty()) {
            throw new UserNotFoundException("id: " + id);
        }

        EntityModel<UserResponse> entityModel = EntityModel.of(UserResponse.from(user.get()));

        WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllUsers());
        entityModel.add(link.withRel("all-users"));

        return entityModel;
    }

}
