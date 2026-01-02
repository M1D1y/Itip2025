package LR2;

public class Fish extends Animals {
    private String waterType;

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish() {
        this("Немо", 2, 2.5, "Пресноводная");
    }

    public String getwaterType() {
        return waterType;
    }
    public void setwaterType(String waterType) {
        this.waterType = waterType;
    }

    @Override
    public void type() {
        System.out.println("Тип животного -> Рыбка ");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит -> молчит (рыбы не особо разговорчивые)!");
    }

    @Override
    public String toString() {
        return super.toString() + ", вид -> " + waterType;
    }
}