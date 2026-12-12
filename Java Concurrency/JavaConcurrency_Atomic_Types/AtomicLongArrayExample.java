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
}
