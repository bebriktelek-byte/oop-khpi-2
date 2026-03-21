public class Dog extends Pet {
    private String breed;

    public Dog(String id, String name, int age, boolean isHealthy, String breed) {
        super(id, name, age, isHealthy);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }
}