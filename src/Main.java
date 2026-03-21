public class Main {
    public static void main(String[] args) {
        Pet pet1 = new Pet("P-101", "Рекс", 2, true);
        Pet pet2 = new Pet("P-101", "Рекс");
        Dog dog = new Dog("D-202", "Барон", 4, true, "Вівчарка");
        Adopter adopter = new Adopter("A-01", "Тимур");

        System.out.println("Інформація про тварину: " + pet1.toString());
        System.out.println("Інформація про собаку: " + dog.toString());
        System.out.println("Власник: " + adopter.toString());

        pet1.checkHealth();

        System.out.println("Результат equals: " + pet1.equals(pet2));
        System.out.println("HashCode #1: " + pet1.hashCode());
        System.out.println("HashCode #2: " + pet2.hashCode());
    }
}

