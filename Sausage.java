public class Sausage implements Food {

    @Override
    public int getNutrition() {
        return 50;
    }

    public String getColor() {
        return "Brown";
    }

    public String getExpiration() {
        return "2025-12-31";
    }
}
