package mypackage;

/**
 * Represents a property listing from ImmobilienScout24
 */
public class Property {
    private String title;
    private String address;
    private double price;
    private double livingSpace;
    private int rooms;
    private String url;
    private String description;
    private double score;

    public Property(String title, String address, double price, double livingSpace, int rooms, String url) {
        this.title = title;
        this.address = address;
        this.price = price;
        this.livingSpace = livingSpace;
        this.rooms = rooms;
        this.url = url;
        this.description = "";
        this.score = 0.0;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getLivingSpace() {
        return livingSpace;
    }

    public void setLivingSpace(double livingSpace) {
        this.livingSpace = livingSpace;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return String.format(
            "Property:\n" +
            "  Title: %s\n" +
            "  Address: %s\n" +
            "  Price: €%.2f\n" +
            "  Living Space: %.2f m²\n" +
            "  Rooms: %d\n" +
            "  Score: %.2f\n" +
            "  URL: %s\n",
            title, address, price, livingSpace, rooms, score, url
        );
    }
}
