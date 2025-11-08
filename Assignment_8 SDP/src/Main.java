public class Main {
    public static void main(String[] args) {
        Fruit apple = new Apple("Red Delicious", 1000);
        Fruit banana = new Banana(true, 1200);

        FruitVisitor infoVisitor = new InfoVisitor();
        FruitVisitor priceVisitor = new PriceVisitor();

        System.out.println("=== FRUIT INFORMATION ===");
        apple.accept(infoVisitor);
        banana.accept(infoVisitor);

        System.out.println("\n=== FRUIT PRICES ===");
        apple.accept(priceVisitor);
        banana.accept(priceVisitor);
    }
}