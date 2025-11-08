public class InfoVisitor implements FruitVisitor {

    @Override
    public void visit(Apple apple) {
        System.out.println("Apple (" + apple.getType() + ") is rich in vitamins and very healthy.");
    }

    @Override
    public void visit(Banana banana) {
        System.out.println("Banana contains potassium and gives quick energy.");
    }
}