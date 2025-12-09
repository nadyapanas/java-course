public class Flamingo extends Animal implements Flyable, Swimmable{
    public Flamingo(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("...");
    }

    @Override
    public void eat() {
        System.out.println("Flamingo is eating mollusks and shrimps");
    }

    public void fly() {
        System.out.println("Flamingo can fly long distances");
    }

    public void swim() {
        System.out.println("Flamingo can swim");
    }

    public static void main(String[] args) {
        Flamingo flamingo = new Flamingo("Pinky",1);
        flamingo.makeSound();
        flamingo.eat();
        flamingo.fly();
        flamingo.swim();
    }
}