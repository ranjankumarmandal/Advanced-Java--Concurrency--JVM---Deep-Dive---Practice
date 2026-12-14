import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.LockSupport;

public class AtomicLongArrayExample {

    public static void main(String[] args) throws InterruptedException {
        basicOperations();
        System.out.println("\n--- Get and Set ---");
        getAndSet();
        System.out.println("\n--- Compare and Set ---");
        compareAndSet();
        System.out.println("\n--- Increment Decrement ---");
        incrementDecrement();
        System.out.println("\n--- Add Delta ---");
        addDelta();
        System.out.println("\n--- Functional Update ---");
        functionalUpdate();
        System.out.println("\n--- Lazy Set ---");
        lazySet();
        System.out.println("\n--- Per Index Counter ---");
        perIndexCounter();
        System.out.println("\n--- Timestamp Tracking ---");
        timestampTracking();
        System.out.println("\n--- Sequence Numbers ---");
        sequenceNumbers();
        System.out.println("\n--- Large Value Statistics ---");
        largeValueStatistics();
        System.out.println("\n--- Concurrent Access ---");
        concurrentAccess();
        System.out.println("\n--- Backoff Update ---");
        backoffUpdate();
        System.out.println("\n--- Partitioned Large Counter ---");
        partitionedLargeCounter();
    }

    private static void basicOperations() {
        AtomicLongArray array = new AtomicLongArray(5);

        array.set(0, 10L);
        array.set(1, 20L);
        array.set(2, 30L);

        System.out.println("Index 0: " + array.get(0));
        System.out.println("Index 1: " + array.get(1));
        System.out.println("Index 2: " + array.get(2));
        System.out.println("Array length: " + array.length());
    }

    private static void getAndSet() {
        AtomicLongArray array = new AtomicLongArray(5);
        array.set(0, 10L);

        long oldValue = array.getAndSet(0, 20L);
        System.out.println("getAndSet(0, 20) returned: " + oldValue);
        System.out.println("Index 0: " + array.get(0));

        oldValue = array.getAndSet(1, 30L);
        System.out.println("getAndSet(1, 30) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));
    }

    private static void compareAndSet() {
        AtomicLongArray array = new AtomicLongArray(5);
        array.set(0, 10L);

        boolean result = array.compareAndSet(0, 10L, 20L);
        System.out.println("compareAndSet(0, 10, 20): " + result);
        System.out.println("Index 0: " + array.get(0));

        result = array.compareAndSet(0, 10L, 30L);
        System.out.println("compareAndSet(0, 10, 30) again: " + result);
        System.out.println("Index 0: " + array.get(0));

        result = array.compareAndSet(0, 20L, 30L);
        System.out.println("compareAndSet(0, 20, 30): " + result);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void incrementDecrement() {
        AtomicLongArray array = new AtomicLongArray(5);
        array.set(0, 10L);

        long newValue = array.incrementAndGet(0);
        System.out.println("incrementAndGet(0) returned: " + newValue);
        System.out.println("Index 0: " + array.get(0));

        long oldValue = array.getAndIncrement(1);
        System.out.println("getAndIncrement(1) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));

        newValue = array.decrementAndGet(0);
        System.out.println("decrementAndGet(0) returned: " + newValue);
        System.out.println("Index 0: " + array.get(0));

        oldValue = array.getAndDecrement(1);
        System.out.println("getAndDecrement(1) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));
    }

    private static void addDelta() {
        AtomicLongArray array = new AtomicLongArray(5);
        array.set(0, 10L);

        long result = array.addAndGet(0, 5L);
        System.out.println("addAndGet(0, 5) returned: " + result);
        System.out.println("Index 0: " + array.get(0));

        long oldResult = array.getAndAdd(0, 10L);
        System.out.println("getAndAdd(0, 10) returned: " + oldResult);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void functionalUpdate() {
        AtomicLongArray array = new AtomicLongArray(5);
        array.set(0, 10L);

        long result = array.updateAndGet(0, x -> x * 2);
        System.out.println("updateAndGet(0, x*2) returned: " + result);
        System.out.println("Index 0: " + array.get(0));

        long oldResult = array.getAndUpdate(0, x -> x + 5);
        System.out.println("getAndUpdate(0, x+5) returned: " + oldResult);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void lazySet() {
        AtomicLongArray array = new AtomicLongArray(5);
        array.set(0, 10L);

        array.lazySet(0, 20L);
        System.out.println("After lazySet(0, 20): " + array.get(0));

        array.lazySet(1, 30L);
        System.out.println("After lazySet(1, 30): " + array.get(1));
    }

    private static void perIndexCounter() {
        AtomicLongArray counters = new AtomicLongArray(10);

        counters.incrementAndGet(0);
        counters.incrementAndGet(1);
        counters.incrementAndGet(0);

        System.out.println("Counter 0: " + counters.get(0));
        System.out.println("Counter 1: " + counters.get(1));
        System.out.println("Counter 2: " + counters.get(2));
    }

    private static void timestampTracking() {
        AtomicLongArray timestamps = new AtomicLongArray(5);

        timestamps.set(0, System.currentTimeMillis());
        timestamps.set(1, System.currentTimeMillis());
        timestamps.set(2, System.currentTimeMillis());

        System.out.println("Timestamp 0: " + timestamps.get(0));
        System.out.println("Timestamp 1: " + timestamps.get(1));
        System.out.println("Timestamp 2: " + timestamps.get(2));
    }
}
