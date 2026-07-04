package test;

import org.springframework.stereotype.Service;

@Service
public class Target {
    void eat() {
        System.out.println("吃东西");
        drink();
    }

    void drink() {
        System.out.println("喝东西");
    }
}
