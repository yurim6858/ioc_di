# IoC와 의존성 주입 · Java 실습

소비자가 먹을 음식을 바꿀 때 어느 클래스의 코드를 수정해야 할까요?

[Consumer](src/main/java/com/metaverse/ioc_di/object/Consumer.java)는 생성자로 받은 `Food`의 `eat()`을 호출합니다. 구체적인 음식은 [Main](src/main/java/com/metaverse/ioc_di/main/Main.java)에서 선택합니다.

```java
Consumer consumer = new Consumer(new Chicken());
consumer.eat();
```

JDK 17에서 Main을 실행하고 `new Chicken()`을 `new Pizza()`로 교체해 보세요. Consumer의 코드를 유지한 채 다른 구현을 사용할 수 있습니다.

[객체 구성](src/main/java/com/metaverse/ioc_di/object) · [필드, 메서드, 생성자 주입 방식의 변경 기록](https://github.com/yurim6858/ioc_di/commits/master/)
