package btc;

import java.util.TreeMap;
import java.util.Collections;
import java.util.Map;
import java.time.LocalDate;
import java.util.Scanner;
import java.io.File;

public class Database {
    private Map<LocalDate, Float> records;

    public Database(String path) {
        records = new TreeMap<>();
        File file = new File(path);
        try (Scanner sc = new Scanner(file)) {
            sc.nextLine();
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                int pos = line.indexOf(',');
                LocalDate date = LocalDate.parse(line.substring(0, pos));
                float value = Float.parseFloat(line.substring(pos + 1));
                records.put(date, value);
            }
        }
        catch (Exception e) {
            throw new RuntimeException("File open failed");
        }
    }

    public Map<LocalDate, Float> getRecords () {
        return Collections.unmodifiableMap(records);
    }
}
