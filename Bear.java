public class Bear extends Animal implements Moveable{
    public Bear(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Brr");
    }

    public void move() {
        System.out.println("Bear is running");
    }

    public static void main(String[] args) {
        Bear bear = new Bear("Grizzly", 3);
        bear.makeSound();
        bear.move();
    }
}