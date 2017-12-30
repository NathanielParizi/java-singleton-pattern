public class PatternTest extends SingletonExample {
    public static void main(String[] args) throws Exception {
        Metrics first = Metrics.INSTANCE;
        long before = first.count();
        Metrics.valueOf("INSTANCE").record();
        assert first == Metrics.INSTANCE && first.count() == before + 1;
        System.out.println("Tests passed");
    }
}
