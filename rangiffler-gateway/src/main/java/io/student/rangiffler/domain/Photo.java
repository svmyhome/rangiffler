package io.student.rangiffler.domain;

import java.util.Date;

public record Photo(
        String id,
        String src,
        Country country,
        String description,
        Date creationDate,
        Likes likes,
        boolean isOwner
) {

    public static Photo fromPhotoInput(PhotoInput photoInput) {
        return new Photo(
                photoInput.id(),
                photoInput.src(),
                new Country(photoInput.country().code(), null, null),
//                photoInput.country(), TODO нужно думать что сделать
                photoInput.description(),
                new Date(),
                null,
//                photoInput.likes(), TODO нужно думать что сделать
                true
        );
    }
}
