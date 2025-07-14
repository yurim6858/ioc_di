package com.metaverse.ioc_di.object;

public class Consumer {
    public void eat(){
        Chicken chicken = new Chicken();
        chicken.eat();

        // 음식이 추가된 경우
        Pizza pizza = new Pizza();
        pizza.eat();

        // 계속해서 메뉴가 추가된다면?
        // 계속해서 클래스를 생성해야하고, 호출하는 코드가 추가되어야 한다.
        // 특히 Consumer 클래스가 음식 클래스 인스턴스를 생성하는 코드.
    }
}
