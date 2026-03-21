public class Adopter {
    private String adopterId;
    private String fullName;

    public Adopter(String adopterId, String fullName) {
        this.adopterId = adopterId;
        this.fullName = fullName;
    }

    @Override
    public String toString() {
        return "Adopter{id='" + adopterId + "', name='" + fullName + "'}";
    }
}
