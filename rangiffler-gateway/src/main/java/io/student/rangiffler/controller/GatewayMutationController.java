package io.student.rangiffler.controller;

import io.student.rangiffler.domain.FriendshipInput;
import io.student.rangiffler.domain.Photo;
import io.student.rangiffler.domain.PhotoInput;
import io.student.rangiffler.domain.User;
import io.student.rangiffler.domain.UserInput;
import io.student.rangiffler.service.GatewayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;

@Controller
@PreAuthorize("isAuthenticated()")
public class GatewayMutationController {

    private final GatewayService gatewayService;

    @Autowired
    public GatewayMutationController(GatewayService gatewayService) {
        this.gatewayService = gatewayService;
    }

    @MutationMapping
    public User user(@AuthenticationPrincipal Jwt principal, @Argument UserInput input) {
        return gatewayService.addUser(User.fromUserInput(input));
    }

    @MutationMapping
    public Photo photo(@AuthenticationPrincipal Jwt principal, @Argument PhotoInput input) {
        return gatewayService.addPhoto(Photo.fromPhotoInput(input));
    }

    @MutationMapping
    public Boolean deletePhoto(@AuthenticationPrincipal Jwt principal, @Argument String id) {
        return gatewayService.deletePhoto(id);
    }


    @MutationMapping
    public User friendship(@AuthenticationPrincipal Jwt principal, @Argument FriendshipInput input) {
        return gatewayService.friendship(input);
    }
}
