package io.student.rangiffler.domain;

import java.util.Date;

public record Friendship(
        String requestedId,
        String addresseeId,
        Date cretedDate,
        String status
) {

}
