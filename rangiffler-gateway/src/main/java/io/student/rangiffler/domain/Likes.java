package io.student.rangiffler.domain;

import java.util.List;

public record Likes(
        int total,
        List<Like> likes
) {
}
