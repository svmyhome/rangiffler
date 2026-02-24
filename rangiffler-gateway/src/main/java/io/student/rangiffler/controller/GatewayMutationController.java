package io.student.rangiffler.controller;

import io.student.rangiffler.domain.FriendshipInput;
import io.student.rangiffler.domain.User;
import io.student.rangiffler.domain.UserInput;
import io.student.rangiffler.service.GatewayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class GatewayMutationController {

    private final GatewayService gatewayService;

    @Autowired
    public GatewayMutationController(GatewayService gatewayService) {
        this.gatewayService = gatewayService;
    }

    @MutationMapping
    public User user(@Argument UserInput input) {
        return gatewayService.user();
    }

    @MutationMapping
    public Boolean deletePhoto(@Argument String id) {
        return gatewayService.deletePhoto(id);
    }

//
//    @MutationMapping
//    public User friendship(@Argument FriendshipInput input) {
//        return gatewayService.friendship(input);
//    }
}
