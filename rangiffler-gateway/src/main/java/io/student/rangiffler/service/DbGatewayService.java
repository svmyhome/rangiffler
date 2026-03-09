package io.student.rangiffler.service;

import io.student.rangiffler.data.CountryRepository;
import io.student.rangiffler.data.UserRepository;
import io.student.rangiffler.domain.Country;
import io.student.rangiffler.domain.Feed;
import io.student.rangiffler.domain.FriendshipInput;
import io.student.rangiffler.domain.Photo;
import io.student.rangiffler.domain.User;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Component;

@Component
public class DbGatewayService implements GatewayService {

    private final CountryRepository countryRepository;
    private final UserRepository userRepository;

    @Autowired
    public DbGatewayService(CountryRepository countryRepository, UserRepository userRepository) {
        this.countryRepository = countryRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<Country> countries() {
        return List.of(
                new Country("RU", "RUSSIA", "RU")
        );
    }

    @Override
    public User user() {
        return null;
    }

    @Override
    public Slice<User> users(Pageable pageable) {
        return null;
    }

    @Override
    public Feed feed(String id) {
        return null;
    }

    @Override
    public User addUser(User user) {
        return null;
    }

    @Override
    public Photo addPhoto(Photo photo) {
        return null;
    }

    @Override
    public Boolean deletePhoto(String id) {
        return null;
    }

    @Override
    public User friendship(FriendshipInput friendshipInput) {
        return null;
    }
}
