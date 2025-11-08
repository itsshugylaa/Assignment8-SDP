public class PriceVisitor implements FruitVisitor {

    @Override
    public void visit(Apple apple) {
        System.out.println("Apple (" + apple.getType() + ") price: " + apple.getPrice() + " ₸");
    }

    @Override
    public void visit(Banana banana) {
        System.out.println("Banana (" + (banana.isRipe() ? "ripe" : "unripe") + ") price: " + banana.getPrice() + " ₸");
    }
}