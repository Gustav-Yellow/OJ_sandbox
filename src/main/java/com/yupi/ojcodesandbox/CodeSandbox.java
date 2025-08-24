package com.yupi.ojcodesandbox;


import com.yupi.ojcodesandbox.model.ExecuteCodeRequest;
import com.yupi.ojcodesandbox.model.ExecuteCodeResponse;

/**
 * judge 库中用来存储所有和判题有关的代码
 * 代码沙箱接口定义，提高通用性，之后我们的代码只调用接口，不调用具体的实现类，这样在更换代码沙箱时，就不需要更改名称了
 */
public interface CodeSandbox {

    /**
     * 执行代码
     *
     * @param executeCodeRequest
     * @return
     */
    ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest);
}