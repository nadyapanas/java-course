public class Owl extends Animal implements Flyable{
    public Owl(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("");
    }

    public void fly() {
        System.out.println("Dolphin is flying very silently");
    }

    public static void main(String[] args) {
        Owl owl = new Owl("Owl",1);
        owl.makeSound();
        owl.fly();
    }
}