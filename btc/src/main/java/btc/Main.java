package btc;

public class Main {
    public static void main(String[] argv) {
        if (argv.length != 1)
        {
            System.out.println("Usage: java -cp build Main {input-file}");
            return;
        }
        try {
            Database exchangeRates = new Database("src/main/resources/data.csv");
            BitcoinExchange.bitcoinExchange(argv[0], exchangeRates);
        }
        catch (Exception e) {
            System.err.println(e);
        }
    }
}
