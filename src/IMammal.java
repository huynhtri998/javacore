public interface IMammal {
    default void move() {
        System.out.println("Animal is running");
    }
}
