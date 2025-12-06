package com.dsbigdata.chapter06;

public class UserService {
    // 注册用户方法，可能抛出AgeException
    public void register(String name, int age) throws AgeException {
        // 检查年龄是否合法
        if (age < 0 || age > 150) {
            // 手动抛出自定义异常
            throw new AgeException("年龄必须在0-150之间", age);
        }
        System.out.println("用户" + name + "注册成功，年龄：" + age);
    }

    public static void main(String[] args) {
        UserService service = new UserService();
        try {
            // 调用可能抛出异常的方法
            service.register("张三", -5);
        } catch (AgeException e) {
            // 处理自定义异常
            System.out.println("注册失败：" + e.getMessage());
            System.out.println("无效年龄：" + e.getInvalidAge());
        }
    }
}
