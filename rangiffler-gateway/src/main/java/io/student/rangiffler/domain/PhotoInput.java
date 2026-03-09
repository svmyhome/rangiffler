package io.student.rangiffler.domain;

public record PhotoInput(
        String id,
        String src,
        CountryInput country,
        String description,
        LikeInput likes
) {
}
