public class AnimalRegistry {
    private final Sheep sheepPrototype;
    private final Cow cowPrototype;
    private final Horse horsePrototype;

    public AnimalRegistry() {
        this.sheepPrototype = new Sheep();
        this.cowPrototype = new Cow();
        this.horsePrototype = new Horse();
    }

    public Animal createSheep(String name) {
        Sheep sheep = (Sheep) sheepPrototype.clone();
        sheep.setName(name);
        return sheep;
    }

    public Animal createCow() {
        return cowPrototype.clone();
    }

    public Animal createHorse() {
        return horsePrototype.clone();
    }
}