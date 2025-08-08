public class Cat {
    private int energy;

    public void eat(Food f) {
        this.energy += f.getNutrition();
    }

    public int getEnergy() {
        return energy;
    }
}
