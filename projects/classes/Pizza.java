public class Pizza {
    String size;
    int toppingsCount;
    boolean hasStuffedCrust;

    public Pizza() {
        size = "Medium";
        toppingsCount = 1;
        hasStuffedCrust = false;
    }

    public Pizza(String size, int toppingsCount, boolean hasStuffedCrust) {
        this.size = size;
        this.toppingsCount = toppingsCount;
        this.hasStuffedCrust = hasStuffedCrust;
    }
}
