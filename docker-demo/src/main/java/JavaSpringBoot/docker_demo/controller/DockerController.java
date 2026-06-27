package JavaSpringBoot.docker_demo.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerController {

    @GetMapping("/api/docker")
    public String dockerDemo(){
        return "Dockerized Spring Boot Application";

    }
}
