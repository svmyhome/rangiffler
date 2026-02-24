package io.student.rangiffler.domain;

public record User(
        String id,
        String username,
        String firstname,
        String surname,
        String avatar,
        String friendStatus,
        String friends,
        String incomeInvitations,
        String outcomeInvitations,
        String location
) {
}
