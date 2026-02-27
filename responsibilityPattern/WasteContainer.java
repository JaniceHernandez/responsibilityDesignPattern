public class WasteContainer {
    private String type; // e.g., "Organic", "Recyclable", "Hazardous"
    private int capacity; // current fill level

    public WasteContainer(String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }
}