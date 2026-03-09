package io.student.rangiffler.domain;

public record UserInput(
        String firstname,
        String surname,
        String avatar,
        CountryInput location
) {
}
