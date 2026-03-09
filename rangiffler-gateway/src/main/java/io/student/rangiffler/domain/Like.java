package io.student.rangiffler.domain;

import java.util.Date;

public record Like(
        String user,
        String username,
        Date creationDate
) {
}
