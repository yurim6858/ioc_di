package com.metaverse.ioc_di.object;

public class Consumer {
    public void eat(Food food){
        food.eat();
        // Consumer는 먹는 것만 정의되어 있음
    }
}
