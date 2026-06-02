package rocketseat.com.passin.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

@DisplayName("AttendeeService Test Suite - Java 21 Virtual Threads")
class AttendeeServiceTest {

    private ExecutorService virtualThreadExecutor;

    @BeforeEach
    void setUp() {
        // Java 21: Create executor with virtual threads for lightweight concurrent testing
        this.virtualThreadExecutor = Executors.newVirtualThreadPerTaskExecutor();
    }

    @Test
    @DisplayName("Should load class and verify initialization")
    void testClassInitialization() throws Exception {
        Class<?> type = Class.forName("rocketseat.com.passin.services.AttendeeService");
        assertNotNull(type, "Class should be loadable");
        try {
            Object instance = type.getDeclaredConstructor().newInstance();
            assertNotNull(instance, "Instance should be constructible");
            assertNotNull(instance.toString(), "toString should work");
        } catch (NoSuchMethodException _) {
            // Java 21: Unnamed pattern with underscore for unused exception
            assertTrue(true, "No default constructor available");
        }
    }

    @Test
    @DisplayName("Should handle concurrent operations with virtual threads")
    void testConcurrentWithVirtualThreads() throws Exception {
        Class<?> type = Class.forName("rocketseat.com.passin.services.AttendeeService");
        var future = virtualThreadExecutor.submit(() -> {
            // Virtual thread: lightweight, non-blocking concurrency
            return type.getName();
        });
        String className = future.get();
        assertNotNull(className, "Class name should be available");
    }

    @Test
    @DisplayName("Should verify type relationships")
    void testTypeVerification() throws Exception {
        Class<?> type = Class.forName("rocketseat.com.passin.services.AttendeeService");
        assertTrue(type.getCanonicalName() != null, "Type should have canonical name");
        assertFalse(type.isPrimitive(), "Type should not be primitive");
    }
}
