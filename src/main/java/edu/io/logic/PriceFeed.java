package edu.io.logic;

import edu.io.pubsub.Publisher;

public class PriceFeed {
    public Publisher<DataPack> publisher = new Publisher<>();
    private final DataSource dataSrc;

    public PriceFeed() {
        this.dataSrc = null;
    }

    public PriceFeed(DataSource dataSrc) {
        this.dataSrc = dataSrc;
    }

    public void refresh() {
        if (dataSrc != null) {
            try {
                DataPack data = dataSrc.getData();
                if (data.price() > 0 && data.timestamp() > 0) {
                    publisher.publish(data);
                }
            } catch (Exception e) {
                System.out.println("Błąd podczas odświeżania danych: " + e.getMessage());
            }
        }
    }
}
