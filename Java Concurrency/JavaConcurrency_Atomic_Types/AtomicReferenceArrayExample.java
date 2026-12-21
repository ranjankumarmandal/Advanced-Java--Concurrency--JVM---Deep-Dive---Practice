import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.LockSupport;

public class AtomicReferenceArrayExample {

    public static void main(String[] args) throws InterruptedException {
        basicOperations();
        System.out.println("\n--- Get and Set ---");
        getAndSet();
        System.out.println("\n--- Compare and Set ---");
        compareAndSet();
        System.out.println("\n--- Functional Update ---");
        functionalUpdate();
        System.out.println("\n--- Null Values ---");
        nullValues();
        System.out.println("\n--- Custom Objects ---");
        customObjects();
        System.out.println("\n--- Immutable Object Update ---");
        immutableObjectUpdate();
        System.out.println("\n--- Per Index Holder ---");
        perIndexHolder();
        System.out.println("\n--- Object Pool ---");
        objectPool();
        System.out.println("\n--- Cache per Index ---");
        cachePerIndex();
        System.out.println("\n--- Concurrent Access ---");
        concurrentAccess();
        System.out.println("\n--- Backoff Update ---");
        backoffUpdate();
    }

    private static void basicOperations() {
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);

        array.set(0, "Hello");
        array.set(1, "World");
        array.set(2, "Java");

        System.out.println("Index 0: " + array.get(0));
        System.out.println("Index 1: " + array.get(1));
        System.out.println("Index 2: " + array.get(2));
        System.out.println("Array length: " + array.length());
    }

    private static void getAndSet() {
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);
        array.set(0, "Hello");

        String oldValue = array.getAndSet(0, "World");
        System.out.println("getAndSet(0, World) returned: " + oldValue);
        System.out.println("Index 0: " + array.get(0));

        oldValue = array.getAndSet(1, "Java");
        System.out.println("getAndSet(1, Java) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));
    }

    private static void compareAndSet() {
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);
        array.set(0, "Hello");

        boolean result = array.compareAndSet(0, "Hello", "World");
        System.out.println("compareAndSet(0, Hello, World): " + result);
        System.out.println("Index 0: " + array.get(0));

        result = array.compareAndSet(0, "Hello", "Java");
        System.out.println("compareAndSet(0, Hello, Java) again: " + result);
        System.out.println("Index 0: " + array.get(0));

        result = array.compareAndSet(0, "World", "Java");
        System.out.println("compareAndSet(0, World, Java): " + result);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void functionalUpdate() {
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);
        array.set(0, "Hello");

        String result = array.updateAndGet(0, s -> s.toUpperCase());
        System.out.println("updateAndGet(0, toUpperCase) returned: " + result);
        System.out.println("Index 0: " + array.get(0));

        String oldResult = array.getAndUpdate(0, s -> s + " World");
        System.out.println("getAndUpdate(0, concat) returned: " + oldResult);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void nullValues() {
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);

        array.set(0, null);
        System.out.println("Index 0: " + array.get(0));

        array.set(0, "Hello");
        System.out.println("Index 0: " + array.get(0));
    }

    private static void customObjects() {
        class Person {
            private final String name;
            private final int age;

            Person(String name, int age) {
                this.name = name;
                this.age = age;
            }

            String getName() {
                return name;
            }

            int getAge() {
                return age;
            }
        }

        AtomicReferenceArray<Person> array = new AtomicReferenceArray<>(5);
        array.set(0, new Person("Alice", 30));

        Person person = array.get(0);
        System.out.println("Name: " + person.getName() + ", Age: " + person.getAge());
    }

    private static void immutableObjectUpdate() {
        class ImmutableConfig {
            private final String name;
            private final int value;

            ImmutableConfig(String name, int value) {
                this.name = name;
                this.value = value;
            }

            String getName() {
                return name;
            }

            int getValue() {
                return value;
            }

            ImmutableConfig withValue(int newValue) {
                return new ImmutableConfig(name, newValue);
            }
        }

        AtomicReferenceArray<ImmutableConfig> array = new AtomicReferenceArray<>(5);
        array.set(0, new ImmutableConfig("default", 0));

        System.out.println("Initial config: " + array.get(0).getName() + ", " + array.get(0).getValue());

        while (true) {
            ImmutableConfig current = array.get(0);
            ImmutableConfig newConfig = current.withValue(100);
            if (array.compareAndSet(0, current, newConfig)) {
                break;
            }
        }

        System.out.println("Updated config: " + array.get(0).getName() + ", " + array.get(0).getValue());
    }

    private static void perIndexHolder() {
        AtomicReferenceArray<String> holders = new AtomicReferenceArray<>(10);

        holders.set(0, "Value1");
        holders.set(1, "Value2");
        holders.set(0, "Value3");

        System.out.println("Holder 0: " + holders.get(0));
        System.out.println("Holder 1: " + holders.get(1));
    }

    private static void objectPool() {
        class Resource {
            private final String name;

            Resource(String name) {
                this.name = name;
            }

            String getName() {
                return name;
            }
        }

        AtomicReferenceArray<Resource> pool = new AtomicReferenceArray<>(5);

        pool.set(0, new Resource("Resource1"));
        pool.set(1, new Resource("Resource2"));

        Resource resource = pool.getAndSet(0, null);
        System.out.println("Acquired: " + resource.getName());

        pool.set(0, resource);
        System.out.println("Released back to pool");
    }

    private static void cachePerIndex() {
        AtomicReferenceArray<String> cache = new AtomicReferenceArray<>(5);

        String value = cache.get(0);
        if (value == null) {
            value = "Loaded from database";
            cache.compareAndSet(0, null, value);
        }

        System.out.println("Cached value: " + cache.get(0));
    }

    private static void concurrentAccess() throws InterruptedException {
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);
        AtomicInteger successCount = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                if (array.compareAndSet(0, null, "Initialized")) {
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
        AtomicReferenceArray<String> array = new AtomicReferenceArray<>(5);
        AtomicInteger acquiredCount = new AtomicInteger(0);
        AtomicInteger contentionCount = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            executor.submit(() -> {
                int attempts = 0;
                String current = array.get(0);
                while (true) {
                    if (array.compareAndSet(0, current, "Thread-" + threadId)) {
                        acquiredCount.incrementAndGet();
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        } finally {
                            array.set(0, null);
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
}
