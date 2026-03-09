package io.student.rangiffler.service;

import io.student.rangiffler.domain.Country;
import io.student.rangiffler.domain.Feed;
import io.student.rangiffler.domain.Friendship;
import io.student.rangiffler.domain.FriendshipInput;
import io.student.rangiffler.domain.Photo;
import io.student.rangiffler.domain.User;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;


public interface GatewayService {
    List<Country> countries();

    User user();

    Slice<User> users(Pageable pageable);

    Feed feed(String id);

    User addUser(User user);

    Photo addPhoto(Photo photo);

    Boolean deletePhoto(String id);

    User friendship(FriendshipInput input);
}
