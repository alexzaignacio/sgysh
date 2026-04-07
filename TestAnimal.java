public class TestAnimal {
    public static void main(String[] args) {
        AnimalRegistry registry = new AnimalRegistry();

        Animal sheep1 = registry.createSheep("Dolly");
        Animal horse1 = registry.createHorse();
        Animal cow1   = registry.createCow();

        ((Horse) horse1).setColor("Black");
        ((Cow) cow1).setSound("Moo!");

        System.out.println(sheep1.getType() + " named " + ((Sheep) sheep1).getName());
        System.out.println(cow1.getType() + " sounds " + ((Cow) cow1).getSound());
        System.out.println(horse1.getType() + " color is " + ((Horse) horse1).getColor());

        Animal sheep2 = registry.createSheep("Molly");
        System.out.println(sheep2.getType() + " named " + ((Sheep) sheep2).getName());

        Animal cow2 = registry.createCow();
        ((Cow) cow2).setSound("Maa!");
        ((Cow) cow2).setFood("Grass");

        System.out.println(cow2.getType() + " sounds " + ((Cow) cow2).getSound());
        System.out.println(cow2.getType() + " eats " + ((Cow) cow2).getFood());

        Animal horse2 = registry.createHorse();
        ((Horse) horse2).setColor("Brown");

        System.out.println(horse2.getType() + " is " + ((Horse) horse2).getColor());
    }
}