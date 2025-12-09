public class Crocodile extends Animal implements Moveable, Swimmable{
    public Crocodile(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("...");
    }

    @Override
    public void eat() {
        System.out.println("Crocodile is eating fish");
    }

    public void move() {
        System.out.println("Crocodile is moving slowly");
    }

    public void swim() {
        System.out.println("Crocodile is swimming in shallow water");
    }

    public static void main(String[] args) {
        Crocodile crocodile = new Crocodile("Croco",4);
        crocodile.makeSound();
        crocodile.eat();
        crocodile.move();
        crocodile.swim();
    }
}