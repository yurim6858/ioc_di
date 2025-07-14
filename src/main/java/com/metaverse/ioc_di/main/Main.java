package com.metaverse.ioc_di.main;

import com.metaverse.ioc_di.object.Chicken;
import com.metaverse.ioc_di.object.Consumer;
import com.metaverse.ioc_di.object.Pizza;

public class Main {
    public static void main(String[] args) {
        Consumer consumer = new Consumer();
        consumer.eat(new Chicken());
        consumer.eat(new Pizza());
        // 이와 같은 음식과 실제 음식의 관계를 인터페이스와 다형성을 통해서 재정리함으로써
        // 각 클래스는, 본실적인 본의의 역할과 책임을 정의하는 코드만 작성됨 (응집도가 높아짐) = High Cohesion
        // 결과, Consumer 클래스 안에 불필요하게 직접 음식 객체를 생성할 필요없어짐
        // = Conseumer, Chicken, Pizza 클래스간 결합도가 낮아짐 = 클래스간 의존성이 낮아졌다.
        // => 약한 결합(Loose Coupling)
        //  : 소프트웨어 서비스 간의 의존성을 최소화하여, 서로 큰 영향을 미치지 않게 함으로써 유연성을 높이는데 중점을 둔 소프트웨어 설계 원칙
    }
}
