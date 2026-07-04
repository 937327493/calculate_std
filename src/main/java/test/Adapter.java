package test;

import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class Adapter {

    @Resource
    private GateWayI gateWayI;

    @Retryable(value = Exception.class, maxAttempts = 2)
    public void down() throws Exception {
        System.out.println("异常");
        gateWayI.down();
    }
}
