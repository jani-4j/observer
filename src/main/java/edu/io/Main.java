package edu.io;

import edu.io.logic.DataPack;
import edu.io.logic.HttpDataSource;
import edu.io.logic.PriceFeed;
import edu.io.pubsub.Subscriber;

public class Main {
    public static void main(String[] args) {
        PriceFeed priceFeed = new PriceFeed(new HttpDataSource());
        PriceLog priceLog = new PriceLog();

        Subscriber<DataPack> consoleSub = new Subscriber<>() {
            public void update(DataPack dataPack) {
                if (dataPack.price() > 0) {
                    System.out.println("Aktualna cena platyny: " + dataPack.price() + " USD");
                }
            }
        };

        priceFeed.publisher.subscribe(consoleSub);
        priceFeed.publisher.subscribe(priceLog);

        while (true) {
            priceFeed.refresh();
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println("Przerwano program");
                break;
            }
        }
    }
}
