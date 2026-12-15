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

    private static void sequenceNumbers() {
        AtomicLongArray sequences = new AtomicLongArray(3);

        long seq1 = sequences.incrementAndGet(0);
        long seq2 = sequences.incrementAndGet(1);
        long seq3 = sequences.incrementAndGet(0);

        System.out.println("Sequence 0: " + seq1);
        System.out.println("Sequence 1: " + seq2);
        System.out.println("Sequence 0 again: " + seq3);
    }

    private static void largeValueStatistics() {
        AtomicLongArray stats = new AtomicLongArray(5);

        stats.addAndGet(0, 1_000_000_000L);
        stats.addAndGet(1, 2_000_000_000L);
        stats.addAndGet(0, 500_000_000L);

        System.out.println("Stat 0: " + stats.get(0));
        System.out.println("Stat 1: " + stats.get(1));
    }

    private static void concurrentAccess() throws InterruptedException {
        AtomicLongArray array = new AtomicLongArray(5);
        AtomicInteger successCount = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                if (array.compareAndSet(0, 0L, 1L)) {
                    successCount.incrementAndGet();
                    System.out.println("Thread succeeded in updating index 0");
                } else {
                    System.out.println("Thread failed to update index 0");
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(2, TimeUnit.SECONDS);

        System.out.println("Successful updates: " + successCount.get());
        System.out.println("Index 0 value: " + array.get(0));
    }

    private static void backoffUpdate() throws InterruptedException {
        AtomicLongArray array = new AtomicLongArray(5);
        AtomicInteger acquiredCount = new AtomicInteger(0);
        AtomicInteger contentionCount = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            executor.submit(() -> {
                int attempts = 0;
                long current = array.get(0);
                while (true) {
                    if (array.compareAndSet(0, current, threadId)) {
                        acquiredCount.incrementAndGet();
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        } finally {
                            array.set(0, 0L);
                        }
                        break;
                    }
                    attempts++;
                    current = array.get(0);
                    contentionCount.incrementAndGet();
                    if (attempts < 3) {
                        Thread.yield();
                    } else {
                        LockSupport.parkNanos(1000000);
                    }
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Successful acquisitions: " + acquiredCount.get());
        System.out.println("Contention events: " + contentionCount.get());
    }

    private static void partitionedLargeCounter() throws InterruptedException {
        class PartitionedLargeCounter {
            private final AtomicLongArray partitions;
            private final int numPartitions;

            PartitionedLargeCounter(int numPartitions) {
                this.numPartitions = numPartitions;
                this.partitions = new AtomicLongArray(numPartitions);
            }

            void increment(long amount) {
                int partition = ThreadLocalRandom.current().nextInt(numPartitions);
                partitions.addAndGet(partition, amount);
            }

            long sum() {
                long total = 0;
                for (int i = 0; i < numPartitions; i++) {
                    total += partitions.get(i);
                }
                return total;
            }
        }

        PartitionedLargeCounter counter = new PartitionedLargeCounter(4);
        AtomicInteger totalIncrements = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 100; i++) {
            executor.submit(() -> {
                counter.increment(1_000_000L);
                totalIncrements.incrementAndGet();
            });
        }

        executor.shutdown();
        executor.awaitTermination(2, TimeUnit.SECONDS);

        System.out.println("Total increments: " + totalIncrements.get());
        System.out.println("Partitioned sum: " + counter.sum());
    }
}
