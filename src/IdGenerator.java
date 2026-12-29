import java.util.concurrent.ThreadLocalRandom;

public final class IdGenerator {
    private IdGenerator() {
        // Utility class
    }

    public static String generate(String prefix) {
        int year = ThreadLocalRandom.current().nextInt(2022, 2027); // 2022-2026 inclusive
        int number = ThreadLocalRandom.current().nextInt(0, 1_000_000); // 000000-999999
        return prefix + year + String.format("%06d", number);
    }
}
