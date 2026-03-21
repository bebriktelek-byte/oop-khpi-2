
import java.util.Objects;

public class Pet {
    private final String id;
    private String name;
    private int age;
    private boolean isHealthy;

    public Pet(String id, String name, int age, boolean isHealthy) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.isHealthy = isHealthy;
    }

    public Pet(String id, String name) {
        this(id, name, 0, true);
    }

    public void checkHealth() {
        if (isHealthy) {
            System.out.println("Тварина " + name + " здорова.");
        } else {
            System.out.println("Тварині " + name + " потрібен огляд.");
        }
    }

    @Override
    public String toString() {
        return "Pet{id='" + id + "', name='" + name + "', age=" + age + ", healthy=" + isHealthy + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pet pet)) return false;
        return Objects.equals(id, pet.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
