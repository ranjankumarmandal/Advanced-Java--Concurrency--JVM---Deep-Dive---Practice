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
}
