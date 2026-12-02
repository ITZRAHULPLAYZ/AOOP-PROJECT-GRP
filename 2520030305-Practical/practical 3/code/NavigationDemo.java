public class NavigationDemo {
    static class MemoryRouteAdapter implements NavigationDomain.RoutePort {
        public void save(NavigationDomain.Point from,
                         NavigationDomain.Point to, double km) {
            System.out.printf("Saved %s -> %s: %.2f km%n",
                              from.name(), to.name(), km);
        }
    }
    static class ConsoleNoticeAdapter implements NavigationDomain.NoticePort {
        public void send(String message) {
            System.out.println("Notification: " + message);
        }
    }
    // Composition root: adapters are replaceable at this boundary.
    public static void main(String[] args) {
        var depot = new NavigationDomain.Point("Depot", 0, 0);
        var customer = new NavigationDomain.Point("Customer", 3, 4);
        NavigationDomain.DistancePolicy euclidean = (a, b) ->
            Math.hypot(a.x() - b.x(), a.y() - b.y());
        var service = new NavigationDomain.NavigationService(
            () -> depot, new MemoryRouteAdapter(),
            new ConsoleNoticeAdapter(), euclidean);
        double result = service.navigate(customer);
        // Core runs with fake ports and no database or GPS hardware.
        if (result != 5.0) throw new AssertionError("Distance failed");
        System.out.println("Navigation integration test: PASS");
        System.out.println("Changing GPS adapter does not change domain.");
    }
}
