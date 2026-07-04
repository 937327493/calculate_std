package test;

import org.springframework.stereotype.Service;

@Service
public class GateWayI {
    public void down() throws Exception {
        throw new Exception("异常");
    }
}
