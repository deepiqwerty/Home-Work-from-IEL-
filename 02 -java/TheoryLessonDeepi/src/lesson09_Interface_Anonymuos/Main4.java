package lesson09_Interface_Anonymuos;

public class Main4 {
    public static void main(String[] args) {

        // - Anonymous class extending WildAnimal and overriding makeSound() on the fly
        WildAnimal myWolf = new WildAnimal() {
            @Override
            public void makeSound() {
                System.out.println("The wolf says: awooo");
            }
        }; // semicolon required to end the object creation statement

        myWolf.makeSound();
    }
}
