package com.metaverse.ioc_di.main;

import com.metaverse.ioc_di.object.Chicken;
import com.metaverse.ioc_di.object.Consumer;
import com.metaverse.ioc_di.object.Pizza;

public class Main {
    public static void main(String[] args) {
        Consumer consumer = new Consumer(new Chicken()); // [3] 생성자 주입 방식
//        consumer.food = new Chicken(); // [1] 필드 주입 방식
//        consumer.setfood(new Chicken()); // [2] 메서드 주입 방식
        consumer.eat();
    }
}
