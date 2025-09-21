package mission;

public class SneakerPackage {

    private Sneakers sneakers;

    public SneakerPackage() {
    }

    public void setSneakers(Sneakers sneakers) {
        this.sneakers = sneakers;
    }

    public Sneakers beUnBoxed() {
        return sneakers;
    }
}
