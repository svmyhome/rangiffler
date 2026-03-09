package io.student.rangiffler.domain;

import org.springframework.data.domain.Slice;

public record User(
        String id,
        String username,
        String firstname,
        String surname,
        String avatar,
        FriendStatus friendStatus,
        Slice<User> friends,
        Slice<User> incomeInvitations,
        Slice<User> outcomeInvitations,
        Country location
) {


    public static User fromUserInput(UserInput userInput) {
        return new User(
                null,
                null,
                userInput.firstname(),
                userInput.surname(),
                userInput.avatar(),
                null,
                null,
                null,
                null,
                userInput.location() != null ?
                        new Country(
                                userInput.location().code(),  // code
                                null,                         // name - будет заполнено позже
                                null                          // flag - будет заполнено позже
                        ) :
                        null
        );
    }
}
