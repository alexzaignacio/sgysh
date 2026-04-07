public class Sheep implements Animal, Cloneable {
    private String name = "";

    @Override
    public Animal clone() {
        try {
            return (Animal) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning failed", e);
        }
    }

    @Override
    public void makeSound() {
        System.out.println("Baa");
    }

    @Override
    public String getType() {
        return "Sheep";
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}