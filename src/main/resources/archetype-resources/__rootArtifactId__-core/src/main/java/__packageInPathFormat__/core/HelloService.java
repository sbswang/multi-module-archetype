package ${package}.core;

import ${package}.api.HelloApi;

public class HelloService implements HelloApi {
    @Override
    public String greet(String name) {
        return "Hello, " + (name == null || name.isBlank() ? "World" : name) + "!";
    }
}
