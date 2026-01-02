package LR2;

public class Parrot extends Animals {
    private String species;

    public Parrot(String name, int age, double weight, String species) {
        super(name, age, weight);
        this.species = species;
    }

    public Parrot() {
        this("Кеша", 2, 2.5, "Радужный");
    }

    public String getspecies() {
        return species;
    }
    public void setspecies(String species) {
        this.species = species;
    }

    @Override
    public void type() {
        System.out.println("Тип животного -> Попугай ");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит -> Кар-кар!");
    }

    @Override
    public String toString() {
        return super.toString() + ", вид -> " + species;
    }
}