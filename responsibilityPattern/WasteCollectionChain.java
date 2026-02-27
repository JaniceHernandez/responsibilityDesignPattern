public class WasteCollectionChain {
    private WasteCollector nextCollector;

    public WasteCollectionChain() {
        
        this.nextCollector = new OrganicWasteCollector();
        WasteCollector recycler = new RecyclableWasteCollector();
        WasteCollector hazardous = new HazardousWasteCollector();

        
        nextCollector.setNextCollector(recycler);
        recycler.setNextCollector(hazardous);
    }

    public void collectWaste(WasteContainer container) {
        nextCollector.collect(container);
    }
}