import java.util.concurrent.atomic.AtomicLong;

public class SingletonExample {
    enum Metrics {
        INSTANCE;
        private final AtomicLong events = new AtomicLong();
        void record() { events.incrementAndGet(); }
        long count() { return events.get(); }
    }

    public static void main(String[] args) throws Exception {
        Metrics.INSTANCE.record();
        System.out.println(Metrics.INSTANCE.count());
    }
}
