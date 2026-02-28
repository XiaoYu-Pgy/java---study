package bilibiliToHeiMa.itheima.test2;

public class Student {
    private String name;
    private int age;


    //如果我们自己没有写任何的构造方法
    //那么虚拟机就会给我们加一个空参构造方法
    public Student() {
        System.out.println("看看我执行了吗");
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

//构造方法的概述
//创造对象的时候,虚拟机会自动调用构造方法,作用是给成员变量进行初始化的
