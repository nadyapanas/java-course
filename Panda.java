public class Panda extends Animal implements Moveable{
    public Panda(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Zzz");
    }

    public void move() {
        System.out.println("Panda is moving slowly and cute");
    }

    public static void main(String[] args) {
        Panda panda = new Panda("Dusya", 2);
        panda.makeSound();
        panda.move();
        panda.eat();
    }

}