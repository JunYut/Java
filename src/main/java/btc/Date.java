package btc;

public class Date {
    public int year;
    public int month;
    public int day;
    public String raw;
    public boolean valid;

    public Date(String str) {
        raw = str;
        valid = true;

        String[] words = str.split("-");
        if (words.length != 3) {
            valid = false;
            return;
        }
        for (int i = 0; i < words.length; i++) {
            int value = Integer.parseInt(words[i]);
            switch (i) {
                case 0:
                    year = value;
                    break;

                case 1:
                    if (value < 1 || value > 12) {
                        valid = false;
                        return;
                    }
                    month = value;
                    break;

                case 2:
                    if (value < 1 || value > maxDayInMonth(value, i)) {
                        valid = false;
                        return;
                    }
                    day = value;
                    break;

                default:
                    break;
            }
        }
    }

    public boolean equals(Date other) {
        if (year != other.year) return false;
        if (month != other.month) return false;
        return day == other.day;
    }

    public boolean notEquals(Date other) {
        return !this.equals(other);
    }

    public boolean isBefore(Date other) {
        if (year != other.year) return year < other.year;
        if (month != other.month) return month < other.month;
        return day < other.day;
    }

    public boolean isAfter(Date other) {
        if (year != other.year) return year > other.year;
        if (month != other.month) return month > other.month;
        return day > other.day;
    }

    public String toString() {
        return year + "-" + month + "-" + day;
    }

    private int maxDayInMonth(int year, int month) {
        final int days[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        if (month == 2 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)))
            return 29;
        return days[month - 1];
    }
}
