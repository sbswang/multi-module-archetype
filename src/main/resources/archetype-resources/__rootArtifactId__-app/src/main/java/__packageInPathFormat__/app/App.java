package ${package}.app;

import ${package}.core.HelloService;

public class App {
    public static void main(String[] args) {
        var svc = new HelloService();
        String name = args.length > 0 ? args[0] : null;
        System.out.println(svc.greet(name));
    }
}
