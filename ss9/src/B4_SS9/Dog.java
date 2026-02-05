package B4_SS9;

public class Dog extends  Animal{
    @Override
    public void makeSound() {
        System.out.println("Gâu Gâu!");
    }

    public void playFetch() {
        System.out.println("Chó đang chạy đi nhặt bóng...");
    }
}
