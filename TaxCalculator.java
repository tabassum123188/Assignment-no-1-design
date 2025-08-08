public class TaxCalculator {

    public double getTaxRate(String country, String state, Product product) {
        if (country.equalsIgnoreCase("US")) {
            return getUSTax(state);
        } else if (country.equalsIgnoreCase("EU")) {
            return getEUTax(country);
        } else if (country.equalsIgnoreCase("China")) {
            return getChineseTax(product);
        } else {
            return 0.1; // default tax rate
        }
    }

    private double getUSTax(String state) {
        return 0.07; // 7%
    }

    private double getEUTax(String country) {
        return 0.2; // 20%
    }

    private double getChineseTax(Product product) {
        return 0.13; // 13%
    }
}