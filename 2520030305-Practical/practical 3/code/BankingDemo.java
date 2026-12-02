import java.util.*;
import java.util.function.*;

public class BankingDemo {
    interface Gateway { boolean transfer(int rupees); }
    static class GatewayA {
        boolean pay(int amount) { return amount > 0; }
    }
    static class GatewayB {
        String send(long paise) { return paise > 0 ? "OK" : "ERROR"; }
    }
    static class AdapterA implements Gateway {
        GatewayA external = new GatewayA();
        public boolean transfer(int rs) { return external.pay(rs); }
    }
    static class AdapterB implements Gateway {
        GatewayB external = new GatewayB();
        public boolean transfer(int rs) {
            return external.send(rs * 100L).equals("OK");
        }
    }
    static class SecurityProxy implements Gateway {
        private final Gateway next;
        SecurityProxy(Gateway next) { this.next = next; }
        public boolean transfer(int rs) {
            if (rs <= 0 || rs > 10000) {
                System.out.println("Security: rejected");
                return false;
            }
            return next.transfer(rs);
        }
    }
    static class LoggingDecorator implements Gateway {
        private final Gateway next;
        LoggingDecorator(Gateway next) { this.next = next; }
        public boolean transfer(int rs) {
            System.out.println("Audit: requested Rs. " + rs);
            boolean ok = next.transfer(rs);
            System.out.println("Audit: " + (ok ? "SUCCESS" : "FAILED"));
            return ok;
        }
    }
    interface Account { int balance(); }
    record BasicAccount(int balance) implements Account {}
    record AccountGroup(List<Account> accounts) implements Account {
        public int balance() {
            return accounts.stream().mapToInt(Account::balance).sum();
        }
    }
    enum State { NEW, VALIDATED, PROCESSING, SUCCESS, FAILED }
    enum Event { VALIDATE, START, COMPLETE, FAIL }
    static State transition(State state, Event event) {
        return switch (state) {
            case NEW -> event == Event.VALIDATE ? State.VALIDATED : state;
            case VALIDATED -> event == Event.START ? State.PROCESSING : state;
            case PROCESSING -> event == Event.COMPLETE ? State.SUCCESS
                              : event == Event.FAIL ? State.FAILED : state;
            default -> state;
        };
    }
    public static void main(String[] args) {
        Gateway stack = new LoggingDecorator(new SecurityProxy(new AdapterB()));
        Predicate<Integer> validate = amount -> amount > 0;
        List<Consumer<String>> observers =
            List.of(s -> System.out.println("Customer notified: " + s));
        int amount = 500;
        State state = State.NEW;
        if (validate.test(amount)) {
            state = transition(state, Event.VALIDATE);
            state = transition(state, Event.START);
            boolean ok = stack.transfer(amount);
            state = transition(state, ok ? Event.COMPLETE : Event.FAIL);
        }
        for (Consumer<String> o : observers) o.accept(state.name());
        stack.transfer(15000);
        System.out.println("Gateway A: " + new AdapterA().transfer(200));
        Account group = new AccountGroup(List.of(new BasicAccount(5000),
                                                  new BasicAccount(3000)));
        System.out.println("Group balance: Rs. " + group.balance());
        System.out.println("Five Boolean flags: " + (1 << 5) + " combinations");
    }
}
