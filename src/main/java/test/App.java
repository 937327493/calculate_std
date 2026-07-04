package test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.util.StopWatch;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

@SpringBootApplication
@EnableAspectJAutoProxy(proxyTargetClass = false)
@EnableRetry
public class App {
    public static void main(String[] args) throws InterruptedException {
        ConfigurableApplicationContext run = SpringApplication.run(App.class, args);
        Target target = (Target) run.getBean("target");
        target.eat();
        target.drink();

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();



        Adapter adapter = (Adapter) run.getBean("adapter");

        StringBuilder stringBuilder = new StringBuilder();

        StringBuilder stringBuilder0 = new StringBuilder(0);

        stringBuilder0.append("126");

        StringBuilder stringBuilder1 = new StringBuilder(5);

        stringBuilder1.append("123asa");

        StringBuilder stringBuilder2 = new StringBuilder("123sa");

        ArrayList<Object> objects = new ArrayList<>();

        List<Object> objects0 = new ArrayList<>(0);

        ArrayList<Object> objects1 = new ArrayList<>(3);

        LinkedHashSet<Object> es = new LinkedHashSet<>(10);

        HashSet<Object> objects2 = new HashSet<>();

        ReentrantLock reentrantLock = new ReentrantLock();
        try {
            reentrantLock.lockInterruptibly();

            Thread.interrupted();


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            adapter.down();
        } catch (Exception e) {
            System.out.println("异常处理");
        }
        stopWatch.stop();

        System.out.println(stopWatch.getTotalTimeMillis());

        System.out.println(System.getenv());

        System.out.println(System.getProperties());

        for (String arg : args) {
            System.out.println(arg);
            System.out.println("---------");
        }
    }
}
