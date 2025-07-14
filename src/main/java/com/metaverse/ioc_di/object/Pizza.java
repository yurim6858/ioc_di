package com.metaverse.ioc_di.object;

public class Pizza implements Food{
    @Override
    public void eat(){
        System.out.println("피자를 먹어요");
    }
    //세부적인 각 메뉴 클래스는 음식이라는 추상적인 개념을
    //어떻게 먹는지(eat)에 대해서 "구체적"으로 정의해야 한다.
}
