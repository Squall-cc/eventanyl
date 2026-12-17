# squall's eventanyl

fast acting simple events, small and potent

## example event
````java
package com.testing.thingy;

public class MyEvent extends Event {
    private final String text;

    // lombok @AllArgsConstructor would lowk do this for u but whatever
    public MyEvent(String text) {
        this.text = text;
    }

    // or lombok yk...
    public String getText() {
        return text;
    }

    @Override
    public boolean isCancellable() {
        return true;
    }
}
````

## using an event
```java
// filter ig
EventBus.INSTANCE.subscribe(MyEvent.class, e -> {
    if (e.getText().contains("bad word")) {
        e.setCancelled(true);
    }
});

ChatEvent event = EventBus.INSTANCE.post(new MyEvent("(bad word)"));

if (!event.isCancelled()) {
    System.out.println(event.getText());
}
```