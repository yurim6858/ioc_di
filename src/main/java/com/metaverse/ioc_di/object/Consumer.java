package com.metaverse.ioc_di.object;

public class Consumer {
    public Food food;
    // Consumer 객체가 eat() 메서드를 실행할 때, 자신이 '소유'하고 있는 Food 객체를 사용하기 위함(필요로 하기 때문)

    public void eat(){
        this.food.eat();
        // Consumer는 먹는 것만 정의되어 있음
    }

    public void setFood(Food food){
        this.food = food;
    }
}
