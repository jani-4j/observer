package edu.io;

import edu.io.logic.DataPack;
import edu.io.pubsub.Subscriber;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class PriceLog implements Subscriber<DataPack> {

    public void update(DataPack dataPack) {
        if (dataPack == null || dataPack.price() <= 0 || dataPack.timestamp() <= 0) return;

        try (FileWriter writer = new FileWriter("price.log", true)) {
            String timeStr = Instant.ofEpochSecond(dataPack.timestamp())
                    .atZone(ZoneId.systemDefault())
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            writer.write(timeStr + " - Cena: " + dataPack.price() + " USD\n");
        } catch (IOException e) {
            System.out.println("Błąd zapisu do logu: " + e.getMessage());
        }
    }
}
