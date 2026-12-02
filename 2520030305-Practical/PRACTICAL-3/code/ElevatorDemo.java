import java.util.*;
import java.util.function.*;

// Educational state-machine simulation only; not hardware control.
public class ElevatorDemo {
    enum State { IDLE, MOVING, DOOR_OPEN, EMERGENCY, MAINTENANCE }
    enum Event { REQUEST, ARRIVE, CLOSE, STOP, RESET, SERVICE, FINISH }
    record Request(int floor) {}
    static class Elevator {
        private State state = State.IDLE;
        private int floor = 0;
        private int destination;
        private final List<Consumer<String>> listeners = new ArrayList<>();
        void subscribe(Consumer<String> listener) { listeners.add(listener); }
        void publish(String event) { listeners.forEach(l -> l.accept(event)); }
        State state() { return state; }
        void request(Request r) {
            if (state == State.IDLE) destination = r.floor();
            step(Event.REQUEST);
        }
        void step(Event e) {
            State old = state;
            state = switch (state) {
                case IDLE -> switch (e) {
                    case REQUEST -> State.MOVING;
                    case STOP -> State.EMERGENCY;
                    case SERVICE -> State.MAINTENANCE;
                    default -> state;
                };
                case MOVING -> e == Event.ARRIVE ? State.DOOR_OPEN
                            : e == Event.STOP ? State.EMERGENCY : state;
                case DOOR_OPEN -> e == Event.CLOSE ? State.IDLE
                               : e == Event.STOP ? State.EMERGENCY : state;
                case EMERGENCY -> e == Event.RESET ? State.IDLE : state;
                case MAINTENANCE -> e == Event.FINISH ? State.IDLE
                                 : e == Event.STOP ? State.EMERGENCY : state;
            };
            if (old == State.MOVING && e == Event.ARRIVE) floor = destination;
            publish(old + " --" + e + "--> " + state + " (floor " + floor + ")");
        }
    }
    interface Command { void execute(); }
    public static void main(String[] args) {
        Elevator lift = new Elevator();
        lift.subscribe(System.out::println);
        Predicate<Request> valid = r -> r.floor() >= 0 && r.floor() <= 10;
        Predicate<Request> available = r -> lift.state() == State.IDLE;
        Function<Request, Command> command = r -> () -> lift.request(r);
        Consumer<Command> dispatch = Command::execute;
        Supplier<Request> sample = () -> new Request(3);
        List<Request> requests = List.of(sample.get(), new Request(12));
        requests.stream().filter(valid).filter(available)
                .map(command).forEach(dispatch);
        lift.step(Event.ARRIVE);
        lift.step(Event.STOP);
        lift.step(Event.RESET);
        lift.step(Event.SERVICE);
        lift.step(Event.FINISH);
        long validCount = requests.stream().filter(valid).count();
        System.out.println("Valid request count: " + validCount);
        System.out.println("Four Boolean flags: " + (1 << 4) + " combinations");
    }
}
