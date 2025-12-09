public class Dolphin extends Animal implements Swimmable{
    public Dolphin(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Kkkk");
    }

    public void swim() {
        System.out.println("Dolphin is swimming very quickly");
    }

    public static void main(String[] args) {
        Dolphin dolphin = new Dolphin("Dolp",1);
        dolphin.makeSound();
        dolphin.swim();
    }
}