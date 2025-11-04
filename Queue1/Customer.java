public class Customer {
    private int id;
    private String nombre;

    public Customer(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", nombre='" + nombre + "'}";
    }
}
