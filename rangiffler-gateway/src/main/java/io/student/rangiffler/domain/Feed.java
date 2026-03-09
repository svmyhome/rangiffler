package io.student.rangiffler.domain;

import java.util.List;
import org.springframework.data.domain.Slice;

public record Feed(
        String username,
        boolean withFriends,
        Slice<Photo> photos,
        List<Stat> stat
) {
}
