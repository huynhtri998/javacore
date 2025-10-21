public interface IBird {
    default void move() {
        System.out.println("Animal is flying");
    }
}
