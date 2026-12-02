import java.lang.annotation.*;
import java.util.*;

public class HospitalDemo {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface DomainService {}

    interface Facility { int capacity(); }
    record Room(int capacity) implements Facility {}
    record Ward(List<Facility> facilities) implements Facility {
        public int capacity() {
            return facilities.stream().mapToInt(Facility::capacity).sum();
        }
    }
    interface Gateway { void send(String message); }
    static class ExternalNotifier {
        void post(String text) { System.out.println("External: " + text); }
    }
    static class NotifierAdapter implements Gateway {
        private final ExternalNotifier external = new ExternalNotifier();
        public void send(String message) { external.post(message); }
    }
    record AuditDecorator(Gateway next) implements Gateway {
        public void send(String message) {
            System.out.println("Audit: " + message);
            next.send(message);
        }
    }
    record AccessProxy(Gateway next, boolean authorized) implements Gateway {
        public void send(String message) {
            if (!authorized) throw new SecurityException("Access denied");
            next.send(message);
        }
    }

    record Equipment(String name, boolean needsService) {
        String maintenanceStatus() {
            return needsService ? "Service required" : "Operational";
        }
    }
    @DomainService
    static class MaintenanceService {
        private final Gateway gateway;
        MaintenanceService(Gateway gateway) { this.gateway = gateway; }
        public String inspect(Equipment equipment) {
            String status = equipment.maintenanceStatus();
            if (equipment.needsService()) gateway.send(equipment.name() + ": " + status);
            return status;
        }
    }
    static void assertEqual(Object expected, Object actual) {
        if (!Objects.equals(expected, actual))
            throw new AssertionError("Expected " + expected + ", got " + actual);
    }
    static void validate(Class<?> type) {
        if (!type.isAnnotationPresent(DomainService.class))
            throw new AssertionError("Missing @DomainService");
        for (var field : type.getDeclaredFields())
            if (field.getType() == ExternalNotifier.class)
                throw new AssertionError("Concrete infrastructure dependency");
    }
    @DomainService
    static class BadService {
        private final ExternalNotifier external = new ExternalNotifier();
    }
    public static void main(String[] args) {
        Facility ward = new Ward(List.of(new Room(4), new Room(6)));
        assertEqual(10, ward.capacity());
        System.out.println("Ward capacity: " + ward.capacity());
        Gateway gateway = new AccessProxy(new AuditDecorator(new NotifierAdapter()), true);
        MaintenanceService service = new MaintenanceService(gateway);
        assertEqual("Service required", service.inspect(new Equipment("Monitor", true)));
        assertEqual("Operational", service.inspect(new Equipment("Pump", false)));
        System.out.println("Characterization tests: PASS");
        validate(MaintenanceService.class);
        System.out.println("Reflection design rule: PASS");
        try {
            validate(BadService.class);
            throw new IllegalStateException("Expected design violation");
        } catch (AssertionError expected) {
            System.out.println("Violation detected: " + expected.getMessage());
        }
    }
}
