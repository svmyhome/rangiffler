package io.student.rangiffler.domain;

import java.util.Date;

public record FriendshipInput(
        String user,
        FriendshipAction action
) {
}
