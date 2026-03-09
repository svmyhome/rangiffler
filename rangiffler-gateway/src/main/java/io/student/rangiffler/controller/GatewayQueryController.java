package io.student.rangiffler.controller;

import io.student.rangiffler.domain.Country;
import io.student.rangiffler.domain.Feed;
import io.student.rangiffler.domain.User;
import io.student.rangiffler.service.GatewayService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;

@Controller
@PreAuthorize("isAuthenticated()")
public class GatewayQueryController {

    private final GatewayService gatewayService;

    @Autowired
    public GatewayQueryController(GatewayService gatewayService) {
        this.gatewayService = gatewayService;
    }

    @QueryMapping
    public List<Country> countries(@AuthenticationPrincipal Jwt principal) {
        return gatewayService.countries();
    }

    @QueryMapping
    public User user(@AuthenticationPrincipal Jwt principal) {
        return gatewayService.user();
    }


    @QueryMapping
    public Slice<User> users(@AuthenticationPrincipal Jwt principal, @Argument int page, @Argument int size) {
        return gatewayService.users(
                PageRequest.of(page, size)
        );
    }

    @QueryMapping
    public Feed feed(@AuthenticationPrincipal Jwt principal, String id) {
        return gatewayService.feed(id);
    }
}
