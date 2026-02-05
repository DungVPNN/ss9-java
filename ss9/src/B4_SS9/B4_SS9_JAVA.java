package B4_SS9;

public class B4_SS9_JAVA {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();
        System.out.println("\nKiểm tra và ép kiểu:");
        if (animal instanceof Dog) {
            Dog myDog = (Dog) animal;
            myDog.playFetch();
        } else {
            System.out.println("Đây không phải là một chú chó.");
        }
    }
}
