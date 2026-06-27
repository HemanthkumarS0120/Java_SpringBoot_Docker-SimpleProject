package JavaSpringBoot.docker_demo.controller;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class MyStartupRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("App started with args: " + Arrays.toString(args));
// Example: Load test data if "--load-test-data" is passed
        if (args.length > 0 && args[0].equals("--load-test-data")) {
            System.out.println("Loading test data...");
        }
    }
}
