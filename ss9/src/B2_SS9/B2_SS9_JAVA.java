package B2_SS9;

public class B2_SS9_JAVA {
    public static void main(String[] args) {
        Animal myDog = new Dog();
        Animal myCat = new Cat();
        Animal genericAnimal = new Animal();

        System.out.print("Tiếng kêu của chó: ");
        myDog.sound();
        System.out.print("Tiếng kêu của mèo: ");
        myCat.sound();
        System.out.print("Tiếng kêu mặc định: ");
        genericAnimal.sound();
    }
}
