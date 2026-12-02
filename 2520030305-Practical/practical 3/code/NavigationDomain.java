public class NavigationDomain {
    record Point(String name, double x, double y) {}
    interface PositionPort { Point current(); }
    interface RoutePort { void save(Point from, Point to, double distance); }
    interface NoticePort { void send(String message); }
    interface DistancePolicy { double distance(Point a, Point b); }

    static class NavigationService {
        private final PositionPort gps;
        private final RoutePort routes;
        private final NoticePort notices;
        private final DistancePolicy policy;
        NavigationService(PositionPort gps, RoutePort routes,
                          NoticePort notices, DistancePolicy policy) {
            this.gps = gps;
            this.routes = routes;
            this.notices = notices;
            this.policy = policy;
        }
        double navigate(Point destination) {
            Point start = gps.current();
            double distance = policy.distance(start, destination);
            routes.save(start, destination, distance);
            notices.send("Route to " + destination.name() + " ready");
            return distance;
        }
    }
    public static void main(String[] args) {
        Point depot = new Point("Depot", 0, 0);
        Point customer = new Point("Customer", 3, 4);
        NavigationService service = new NavigationService(
            () -> depot, (from, to, km) -> {}, message -> {},
            (a, b) -> Math.hypot(a.x() - b.x(), a.y() - b.y()));
        if (service.navigate(customer) != 5.0)
            throw new AssertionError("Distance failed");
        System.out.println("Domain-only distance test: PASS");
    }
}
