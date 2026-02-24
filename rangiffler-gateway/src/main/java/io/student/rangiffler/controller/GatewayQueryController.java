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
import org.springframework.stereotype.Controller;

@Controller
public class GatewayQueryController {

    private final GatewayService gatewayService;

    @Autowired
    public GatewayQueryController(GatewayService gatewayService) {
        this.gatewayService = gatewayService;
    }

    @QueryMapping
    public List<Country> countries() {
        return gatewayService.countries();
    }

    @QueryMapping
    public User user() {
        return gatewayService.user();
    }


    @QueryMapping
    public Slice<User> users(@Argument int page, @Argument int size) {
        return gatewayService.users(
                PageRequest.of(page, size)
        );
    }

    @QueryMapping
    public Feed feed(String id) {
        return gatewayService.feed(id);
    }
}
