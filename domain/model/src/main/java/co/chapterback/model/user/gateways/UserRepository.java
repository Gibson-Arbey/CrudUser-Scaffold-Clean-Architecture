package co.chapterback.model.user.gateways;

import co.chapterback.model.user.User;

public interface UserRepository {

    User saveUser(User user);

    User getUserById(String id);

    User updateUser(User user);

    void deleteUserById(String id);

}
