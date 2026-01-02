package LR2;

public class Cats extends Animals {
    private String color;

    public Cats(String name, int age, double weight, String color) {
        super(name, age, weight);
        this.color = color;
    }

    public Cats() {
        this("Борис", 2, 3.0, "Белый");
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void type() {
        System.out.println("Тип животного -> Кот ");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит -> Мяу!");
    }

    @Override
    public String toString() {
        return super.toString() + ", окрас -> " + color;
    }
}