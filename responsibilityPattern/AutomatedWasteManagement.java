public class AutomatedWasteManagement {
    public static void main(String[] args) {
        WasteCollectionChain chain = new WasteCollectionChain();

        WasteContainer c1 = new WasteContainer("Organic", 50);
        WasteContainer c2 = new WasteContainer("Recyclable", 30);
        WasteContainer c3 = new WasteContainer("Hazardous", 10);
        WasteContainer c4 = new WasteContainer("Electronic", 5); // Unknown type

        chain.collectWaste(c1);
        chain.collectWaste(c2);
        chain.collectWaste(c3);
        chain.collectWaste(c4);
    }
}