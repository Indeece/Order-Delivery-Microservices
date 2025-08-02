package ru.indeece.routingservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.indeece.routingservice.dto.RouteInfoDto;
import ru.indeece.routingservice.model.Properties;
import ru.indeece.routingservice.service.GraphhopperService;

import java.io.IOException;

@RestController
@RequestMapping("/api/route")
@RequiredArgsConstructor
public class RouteController {

    private final GraphhopperService service;

    @PostMapping
    public RouteInfoDto getRoute(@RequestBody Properties properties) throws IOException {
        return service.getRoute(properties);
    }
}
