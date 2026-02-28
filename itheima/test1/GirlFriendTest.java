package bilibiliToHeiMa.itheima.test1;

public class GirlFriendTest {
    public static void main(String[] args) {

        //创建女朋友的对象
        GirlFriend gf1 = new GirlFriend();
        //赋值
        gf1.setName("小试试");
        gf1.setAge(-18);
        gf1.setGender("女");


        System.out.println(gf1.getName());
        System.out.println(gf1.getAge());
        System.out.println(gf1.getGender());

        gf1.eat();
        gf1.sleep();

        System.out.println("========================");
    }
}
/*

1.private关键字是一个权限修饰符
2.可以修饰成员(成员变量和成员方法);
3.被private修饰的成员只能在本类中才能访问
4.针对private修饰的成员变量,如果需要被其他类使用,提供相应操作
5.提供"setXXX(参数)"方法,用于给成员变量赋值,方法用public修饰
6.提供"getXXX()"方法,用于获取成员变量的值,方法用public修饰

 */