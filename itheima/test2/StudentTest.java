package bilibiliToHeiMa.itheima.test2;

public class StudentTest {
    public static void main(String[] args) {
        //创建对象
        //调用的空参构造
        //Student s = new Student();

        Student s = new Student("zhangsan", 23);

        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}

/*
构造方法的定义
一:构造方法的定义
1.如果没有定义构造方法,系统将给出一个默认的无参构造方法
2.如果定义了构造方法,系统将不再提r供默认的构造方法

 二:构造方法的重载
1.带参构造方法,和无参构造方法,两者方法名相同,但是参数不同,这叫做构造方法的重载

三:推荐的使用方法
1.无论是否使用,都手动书写无参构造方法,和带全部参数的构造方法

 */
rrrre