public class Main {
    public static void main(String[] args) {
        ArrayQueue<Customer> queue = new ArrayQueue<>(10);

        queue.offer(new Customer(1, "Ana"));
        queue.offer(new Customer(2, "Luis"));
        queue.offer(new Customer(3, "Maya"));
        queue.offer(new Customer(4, "Carlos"));
        queue.offer(new Customer(5, "Lucía"));

        System.out.println("Antes de invertir:");
        queue.print();
        int antes = queue.size();

        queue.reverse();

        System.out.println("Después de invertir:");
        queue.print();
        int despues = queue.size();

        System.out.println("Elementos antes = " + antes + ", elementos después = " + despues);
    }
}
