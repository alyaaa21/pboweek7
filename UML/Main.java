public class Main {
    public static void main(String[] args) {
        Animal kucing = new Animal("citi",3);
        kucing.setAge(3);
        kucing.setName("citi");
        Dog anjing = new Dog("drago", 10, "persia");
        anjing.setBreed("persia");
        anjing.makeSound();
        kucing.makeSound();
        anjing.info();
        kucing.info();
    }
}
