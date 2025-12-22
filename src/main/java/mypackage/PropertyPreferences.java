package mypackage;

/**
 * Represents user preferences for property search
 */
public class PropertyPreferences {
    private double maxPrice;
    private double minLivingSpace;
    private int minRooms;
    private String preferredArea;

    public PropertyPreferences(double maxPrice, double minLivingSpace, int minRooms, String preferredArea) {
        this.maxPrice = maxPrice;
        this.minLivingSpace = minLivingSpace;
        this.minRooms = minRooms;
        this.preferredArea = preferredArea;
    }

    public double getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(double maxPrice) {
        this.maxPrice = maxPrice;
    }

    public double getMinLivingSpace() {
        return minLivingSpace;
    }

    public void setMinLivingSpace(double minLivingSpace) {
        this.minLivingSpace = minLivingSpace;
    }

    public int getMinRooms() {
        return minRooms;
    }

    public void setMinRooms(int minRooms) {
        this.minRooms = minRooms;
    }

    public String getPreferredArea() {
        return preferredArea;
    }

    public void setPreferredArea(String preferredArea) {
        this.preferredArea = preferredArea;
    }

    @Override
    public String toString() {
        return String.format(
            "Preferences:\n" +
            "  Max Price: €%.2f\n" +
            "  Min Living Space: %.2f m²\n" +
            "  Min Rooms: %d\n" +
            "  Preferred Area: %s\n",
            maxPrice, minLivingSpace, minRooms, preferredArea
        );
    }
}
