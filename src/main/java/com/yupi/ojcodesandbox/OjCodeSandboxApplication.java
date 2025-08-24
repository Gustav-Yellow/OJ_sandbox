package com.yupi.ojcodesandbox;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 代码沙箱需要：接受代码 => 编译代码(javac) => 执行代码(java)
 */
@SpringBootApplication
public class OjCodeSandboxApplication {

    public static void main(String[] args) {
        SpringApplication.run(OjCodeSandboxApplication.class, args);
    }

}
