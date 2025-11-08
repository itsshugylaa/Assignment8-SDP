public class Apple implements Fruit {
    private String type;
    private double price;

    public Apple(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void accept(FruitVisitor visitor) {
        visitor.visit(this);
    }
}