public class Horse implements Animal, Cloneable {
    private String color = "";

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
        System.out.println("Neigh");
    }

    @Override
    public String getType() {
        return "Horse";
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}