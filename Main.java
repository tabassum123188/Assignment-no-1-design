public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        Food sausage = new Sausage();

        cat.eat(sausage);

        System.out.println("Cat's energy after eating: " + cat.getEnergy());
    }
}
