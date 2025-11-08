public class Banana implements Fruit {
    private boolean isRipe;
    private double price;

    public Banana(boolean isRipe, double price) {
        this.isRipe = isRipe;
        this.price = price;
    }

    public boolean isRipe() {
        return isRipe;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void accept(FruitVisitor visitor) {
        visitor.visit(this);
    }
}