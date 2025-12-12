package co.chapterback.usecase.user;

import co.chapterback.model.user.User;
import co.chapterback.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    public User saveUser(User user) {
        return userRepository.saveUser(user);
    }

    public User getUserById(String id) {
        return userRepository.getUserById(id);
    }

    public User updateUser(User user) {
        return userRepository.updateUser(user);
    }

    public void deleteUserById(String id) {
        userRepository.deleteUserById(id);
    }

}
