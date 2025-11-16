package model;

public class Place {
    private int placeId;
    private String name;
    private String location;
    private String description;
    private String category;

    public Place() {}

    public Place(int placeId, String name, String location, String description, String category) {
        this.placeId = placeId;
        this.name = name;
        this.location = location;
        this.description = description;
        this.category = category;
    }

    public int getPlaceId() { return placeId; }
    public void setPlaceId(int placeId) { this.placeId = placeId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
