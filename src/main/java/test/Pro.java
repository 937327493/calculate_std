package test;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Service;


@Aspect
@Service
public final class Pro{

    @Pointcut("execution(void test.Target.eat())")
    public void cut() {

    }

    @Pointcut("execution(void test.Target.drink())")
    public void cut1() {

    }

    @Before(value = "cut()")
    private void print(JoinPoint joinPoint) {
        Signature signature = joinPoint.getSignature();
        String name = signature.getName();
        Class<?> aClass = joinPoint.getTarget().getClass();
        System.out.println(aClass.getName());
        System.out.println(name);
        System.out.println("打印日志");
        print1(joinPoint);
    }


    @Before(value = "cut1()")
    public void print1(JoinPoint joinPoint) {
        System.out.println("呀拉索," + joinPoint.getKind());
    }


}
