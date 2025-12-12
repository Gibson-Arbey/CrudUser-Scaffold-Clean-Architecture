package co.chapterback.jpa;

import co.chapterback.jpa.helper.AdapterOperations;
import co.chapterback.model.user.User;
import co.chapterback.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<User, UserEntity, String, JPARepository>
implements UserRepository
{

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    public User saveUser(User user) {
        return this.toEntity(this.repository.save(this.toData(user)));
    }

    @Override
    public User getUserById(String id) {
        return this.toEntity(this.repository.findById(id).orElse(new UserEntity()));
    }

    @Override
    public User updateUser(User user) {
        return this.toEntity(this.repository.save(this.toData(user)));
    }

    @Override
    public void deleteUserById(String id) {
        this.repository.deleteById(id);
    }
}
