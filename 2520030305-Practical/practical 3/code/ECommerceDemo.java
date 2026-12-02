public class ECommerceDemo {
    record Product(String name, int price) {}
    interface Payment { void pay(int amount); }
    interface Delivery { void schedule(String address); }
    interface Discount { int apply(int amount); }

    static abstract class ProductCreator {
        abstract Product create();
    }
    static class BookCreator extends ProductCreator {
        Product create() { return new Product("Java Book", 1000); }
    }
    interface ProductFamily {
        Product primary();
        Product accessory();
    }
    static class StudyFamily implements ProductFamily {
        public Product primary() { return new Product("Java Book", 1000); }
        public Product accessory() { return new Product("Notebook", 100); }
    }
    static class ElectronicsFamily implements ProductFamily {
        public Product primary() { return new Product("Laptop", 60000); }
        public Product accessory() { return new Product("Mouse", 800); }
    }

    interface CheckoutFactory {
        Payment payment();
        Delivery delivery();
    }
    static class StandardFactory implements CheckoutFactory {
        public Payment payment() {
            return amount -> System.out.println("UPI paid: Rs. " + amount);
        }
        public Delivery delivery() {
            return address -> System.out.println("Standard delivery: " + address);
        }
    }
    static class ExpressFactory implements CheckoutFactory {
        public Payment payment() {
            return amount -> System.out.println("Card paid: Rs. " + amount);
        }
        public Delivery delivery() {
            return address -> System.out.println("Express delivery: " + address);
        }
    }

    record Order(Product product, int quantity, String address) {
        static class Builder {
            private Product product;
            private int quantity = 1;
            private String address;
            Builder product(Product p) { product = p; return this; }
            Builder quantity(int q) { quantity = q; return this; }
            Builder address(String a) { address = a; return this; }
            Order build() {
                if (product == null || quantity < 1 || address == null)
                    throw new IllegalArgumentException("Invalid order");
                return new Order(product, quantity, address);
            }
        }
    }
    static class Checkout {
        private final Payment payment;
        private final Delivery delivery;
        private final Discount discount;
        Checkout(Payment p, Delivery d, Discount x) {
            payment = p; delivery = d; discount = x;
        }
        void process(Order order) {
            int total = discount.apply(order.product().price() * order.quantity());
            payment.pay(total);
            System.out.println("Invoice: " + order.product().name() + " x "
                               + order.quantity() + " = Rs. " + total);
            delivery.schedule(order.address());
        }
    }
    public static void main(String[] args) {
        Product product = new BookCreator().create();
        ProductFamily family = new ElectronicsFamily();
        System.out.println("Product family: " + family.primary().name()
                           + " + " + family.accessory().name());
        Order order = new Order.Builder().product(product).quantity(2)
                                        .address("Hyderabad").build();
        CheckoutFactory factory = new StandardFactory();
        Discount tenPercent = amount -> amount * 90 / 100;
        new Checkout(factory.payment(), factory.delivery(), tenPercent)
            .process(order);
        CheckoutFactory express = new ExpressFactory();
        new Checkout(express.payment(), express.delivery(), amount -> amount)
            .process(order);
        System.out.println("Payment/delivery combinations: " + (3 * 4));
    }
}
