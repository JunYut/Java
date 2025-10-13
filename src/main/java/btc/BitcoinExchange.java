package btc;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class BitcoinExchange {
	public static void bitcoinExchange(String priceDb, Database exchangeRateDb) {
		File prices = new File(priceDb);
		Map<LocalDate, Float> exchangeRates = exchangeRateDb.getRecords();

		try (Scanner sc = new Scanner(prices)) {
			sc.nextLine();
			while (sc.hasNextLine()) {
				String line = sc.nextLine();
				int pos = line.indexOf('|');
				if (pos == -1) {
					System.err.println("Error: bad input => " + line);
					continue;
				}

				LocalDate date = parseDate(line.substring(0, pos).trim());
				TreeMap<LocalDate, Float> map = new TreeMap<>(exchangeRates);
				if (date == null)
					continue;
				if (date.isBefore(map.firstKey()) || date.isAfter(map.lastKey())) {
					System.err.println("Error: bad input => " + date);
					continue;
				}

				Float price = parsePrice(line.substring(pos + 1));
				if (price == null) {
					System.err.println(line);
					continue;
				}
				if (price == -1f)
					continue;

				Float result = price * getExchangeRate(date, exchangeRates);
				System.out.printf("%s => %.2f = %.2f\n", date, price, result);
			}
		}
		catch (Exception e) {
			System.err.println(e);
		}
	}

	public static Float getExchangeRate(LocalDate date, Map<LocalDate, Float> exchangeRates) {
		TreeMap<LocalDate, Float> map = new TreeMap<>(exchangeRates);
		Map.Entry<LocalDate, Float> entry = map.floorEntry(date);

		if (entry == null)
			return null;

		return entry.getValue();
	}

	public static LocalDate parseDate(String str) {
		LocalDate date = null;
		try {
			date = LocalDate.parse(str);
		}
		catch (Exception e) {
			System.err.println("Error: bad input => " + str) ;
		}
		return date;
	}

	public static Float parsePrice(String str) {
		Float price = null;
		try {
			price = Float.parseFloat(str.trim());
			if (price < 0 ) {
				System.err.println("Error: not a positive number");
				price = -1f;
			}
			if (price > 1000) {
				System.err.println("Error: too large a number");
				price = -1f;
			}
		}
		catch (Exception e) {
			System.err.print("Error: bad input => ");
		}
		return price;
	}
}
